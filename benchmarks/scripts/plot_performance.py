from __future__ import annotations

from pathlib import Path

import matplotlib.pyplot as plt
import pandas as pd


ROOT = Path(__file__).resolve().parents[2]
RESULTS = ROOT / "benchmarks" / "results" / "performance.csv"
FIGURES = ROOT / "benchmarks" / "figures"


def load_results() -> pd.DataFrame:
    df = pd.read_csv(RESULTS, comment="#")
    df["throughput_mops"] = df["ops_per_second"] / 1_000_000.0
    df["latency_us"] = df["mean_ns_per_op"] / 1000.0
    category_order = {
        "encode": 0,
        "decode": 1,
    }
    library_order = {
        "Fast MAVLink": 0,
        "Dronefleet protocol": 1,
        "Dronefleet high-level": 2,
    }
    df["category_order"] = df["category"].map(category_order).fillna(99)
    df["library_order"] = df["library"].map(library_order).fillna(99)
    return df.sort_values(["category_order", "library_order"]).drop(columns=["category_order", "library_order"])


def style_axes(ax):
    ax.grid(axis="y", color="#d9d9d9", linewidth=0.8)
    ax.set_axisbelow(True)
    ax.spines["top"].set_visible(False)
    ax.spines["right"].set_visible(False)
    ax.spines["left"].set_color("#444444")
    ax.spines["bottom"].set_color("#444444")


def plot_throughput(df: pd.DataFrame) -> None:
    colors = {
        "Fast MAVLink": "#1b9e77",
        "Dronefleet protocol": "#7570b3",
        "Dronefleet high-level": "#d95f02",
    }
    fig, axes = plt.subplots(1, 2, figsize=(10.5, 4.2), sharey=True)

    for ax, category in zip(axes, ["encode", "decode"]):
        subset = df[df["category"] == category]
        bars = ax.bar(
            subset["library"],
            subset["throughput_mops"],
            color=[colors[x] for x in subset["library"]],
            edgecolor="#222222",
            linewidth=0.6,
        )
        ax.set_title(category.capitalize(), fontsize=12, fontweight="bold")
        ax.set_yscale("log")
        ax.set_xlabel("")
        ax.tick_params(axis="x", labelrotation=25)
        style_axes(ax)
        for bar, value in zip(bars, subset["throughput_mops"]):
            ax.text(
                bar.get_x() + bar.get_width() / 2,
                value * 1.10,
                f"{value:.2f}",
                ha="center",
                va="bottom",
                fontsize=8,
            )

    axes[0].set_ylabel("Throughput (million ops/s, log scale)")
    fig.suptitle("MAVLink Heartbeat Microbenchmark Throughput", fontsize=14, fontweight="bold")
    fig.text(
        0.5,
        0.01,
        "Java 21, single thread, MAVLink 2 HEARTBEAT; bars use measured mean throughput.",
        ha="center",
        fontsize=9,
        color="#444444",
    )
    fig.tight_layout(rect=[0, 0.04, 1, 0.94])
    fig.savefig(FIGURES / "mavlink_throughput.png", dpi=300)
    fig.savefig(FIGURES / "mavlink_throughput.pdf")


def plot_speedup(df: pd.DataFrame) -> None:
    rows = []
    for category in ["encode", "decode"]:
        subset = df[df["category"] == category].set_index("library")
        baseline = subset.loc["Dronefleet high-level", "mean_ns_per_op"]
        for library in ["Fast MAVLink", "Dronefleet protocol"]:
            if library not in subset.index:
                continue
            rows.append(
                {
                    "category": category.capitalize(),
                    "library": library,
                    "speedup": baseline / subset.loc[library, "mean_ns_per_op"],
                }
            )
    speedups = pd.DataFrame(rows)

    fig, ax = plt.subplots(figsize=(7.2, 4.2))
    categories = ["Encode", "Decode"]
    x = range(len(categories))
    width = 0.34
    palette = {"Fast MAVLink": "#1b9e77", "Dronefleet protocol": "#7570b3"}

    for idx, library in enumerate(["Fast MAVLink", "Dronefleet protocol"]):
        subset = speedups[speedups["library"] == library]
        if subset.empty:
            continue
        offsets = [pos + (idx - 0.5) * width for pos in x]
        bars = ax.bar(
            offsets,
            subset["speedup"],
            width=width,
            label=library,
            color=palette[library],
            edgecolor="#222222",
            linewidth=0.6,
        )
        for bar, value in zip(bars, subset["speedup"]):
            ax.text(
                bar.get_x() + bar.get_width() / 2,
                value * 1.03,
                f"{value:.1f}x",
                ha="center",
                va="bottom",
                fontsize=9,
            )

    ax.set_xticks(list(x), categories)
    ax.set_yscale("log")
    ax.set_ylabel("Speedup vs Dronefleet high-level API (log scale)")
    ax.set_title("Relative Performance Against Dronefleet High-Level API", fontsize=13, fontweight="bold")
    ax.legend(frameon=False, loc="upper left")
    style_axes(ax)
    fig.tight_layout()
    fig.savefig(FIGURES / "mavlink_speedup.png", dpi=300)
    fig.savefig(FIGURES / "mavlink_speedup.pdf")


def write_summary(df: pd.DataFrame) -> None:
    lines = [
        "# MAVLink Java Performance Comparison",
        "",
        "Source CSV: `benchmarks/results/performance.csv`",
        "",
        "| Category | Library | Mean ns/op | Throughput Mops/s | Benchmark |",
        "|---|---:|---:|---:|---|",
    ]
    for _, row in df.iterrows():
        lines.append(
            f"| {row['category']} | {row['library']} | {row['mean_ns_per_op']:.3f} | "
            f"{row['throughput_mops']:.3f} | {row['benchmark']} |"
        )

    for category in ["encode", "decode"]:
        subset = df[df["category"] == category].set_index("library")
        base = subset.loc["Dronefleet high-level", "mean_ns_per_op"]
        fast = base / subset.loc["Fast MAVLink", "mean_ns_per_op"]
        if "Dronefleet protocol" in subset.index:
            protocol = base / subset.loc["Dronefleet protocol", "mean_ns_per_op"]
            line = (
                f"- {category}: Fast MAVLink is {fast:.1f}x faster than Dronefleet high-level; "
                f"Dronefleet protocol is {protocol:.1f}x faster than Dronefleet high-level."
            )
        else:
            line = f"- {category}: Fast MAVLink is {fast:.1f}x faster than Dronefleet high-level."
        lines.extend(["", line])

    (ROOT / "benchmarks" / "results" / "performance_summary.md").write_text("\n".join(lines) + "\n")


def main() -> None:
    FIGURES.mkdir(parents=True, exist_ok=True)
    df = load_results()
    plot_throughput(df)
    plot_speedup(df)
    write_summary(df)


if __name__ == "__main__":
    main()
