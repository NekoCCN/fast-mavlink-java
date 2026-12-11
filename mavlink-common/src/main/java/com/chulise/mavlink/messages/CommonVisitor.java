package com.chulise.mavlink.messages;

public interface CommonVisitor {
    default void visit(HeartbeatView msg) {
        // no-op
    }

    default void visit(GlobalPositionIntView msg) {
        // no-op
    }

    default void visit(AutopilotVersionView msg) {
        // no-op
    }

    default void visit(SysStatusView msg) {
        // no-op
    }

    default void visit(SystemTimeView msg) {
        // no-op
    }

    default void visit(PingView msg) {
        // no-op
    }

    default void visit(ChangeOperatorControlView msg) {
        // no-op
    }

    default void visit(ChangeOperatorControlAckView msg) {
        // no-op
    }

    default void visit(AuthKeyView msg) {
        // no-op
    }

    default void visit(LinkNodeStatusView msg) {
        // no-op
    }

    default void visit(SetModeView msg) {
        // no-op
    }

    default void visit(ParamRequestReadView msg) {
        // no-op
    }

    default void visit(ParamRequestListView msg) {
        // no-op
    }

    default void visit(ParamValueView msg) {
        // no-op
    }

    default void visit(ParamSetView msg) {
        // no-op
    }

    default void visit(GpsRawIntView msg) {
        // no-op
    }

    default void visit(GpsStatusView msg) {
        // no-op
    }

    default void visit(ScaledImuView msg) {
        // no-op
    }

    default void visit(RawImuView msg) {
        // no-op
    }

    default void visit(RawPressureView msg) {
        // no-op
    }

    default void visit(ScaledPressureView msg) {
        // no-op
    }

    default void visit(AttitudeView msg) {
        // no-op
    }

    default void visit(AttitudeQuaternionView msg) {
        // no-op
    }

    default void visit(LocalPositionNedView msg) {
        // no-op
    }

    default void visit(RcChannelsScaledView msg) {
        // no-op
    }

    default void visit(RcChannelsRawView msg) {
        // no-op
    }

    default void visit(ServoOutputRawView msg) {
        // no-op
    }

    default void visit(MissionRequestPartialListView msg) {
        // no-op
    }

    default void visit(MissionWritePartialListView msg) {
        // no-op
    }

    default void visit(MissionItemView msg) {
        // no-op
    }

    default void visit(MissionRequestView msg) {
        // no-op
    }

    default void visit(MissionSetCurrentView msg) {
        // no-op
    }

    default void visit(MissionCurrentView msg) {
        // no-op
    }

    default void visit(MissionRequestListView msg) {
        // no-op
    }

    default void visit(MissionCountView msg) {
        // no-op
    }

    default void visit(MissionClearAllView msg) {
        // no-op
    }

    default void visit(MissionItemReachedView msg) {
        // no-op
    }

    default void visit(MissionAckView msg) {
        // no-op
    }

    default void visit(SetGpsGlobalOriginView msg) {
        // no-op
    }

    default void visit(GpsGlobalOriginView msg) {
        // no-op
    }

    default void visit(ParamMapRcView msg) {
        // no-op
    }

    default void visit(MissionRequestIntView msg) {
        // no-op
    }

    default void visit(SafetySetAllowedAreaView msg) {
        // no-op
    }

    default void visit(SafetyAllowedAreaView msg) {
        // no-op
    }

    default void visit(AttitudeQuaternionCovView msg) {
        // no-op
    }

    default void visit(NavControllerOutputView msg) {
        // no-op
    }

    default void visit(GlobalPositionIntCovView msg) {
        // no-op
    }

    default void visit(LocalPositionNedCovView msg) {
        // no-op
    }

    default void visit(RcChannelsView msg) {
        // no-op
    }

    default void visit(RequestDataStreamView msg) {
        // no-op
    }

    default void visit(DataStreamView msg) {
        // no-op
    }

    default void visit(ManualControlView msg) {
        // no-op
    }

    default void visit(RcChannelsOverrideView msg) {
        // no-op
    }

    default void visit(MissionItemIntView msg) {
        // no-op
    }

    default void visit(VfrHudView msg) {
        // no-op
    }

    default void visit(CommandIntView msg) {
        // no-op
    }

    default void visit(CommandLongView msg) {
        // no-op
    }

    default void visit(CommandAckView msg) {
        // no-op
    }

    default void visit(CommandCancelView msg) {
        // no-op
    }

    default void visit(ManualSetpointView msg) {
        // no-op
    }

    default void visit(SetAttitudeTargetView msg) {
        // no-op
    }

    default void visit(AttitudeTargetView msg) {
        // no-op
    }

    default void visit(SetPositionTargetLocalNedView msg) {
        // no-op
    }

    default void visit(PositionTargetLocalNedView msg) {
        // no-op
    }

    default void visit(SetPositionTargetGlobalIntView msg) {
        // no-op
    }

    default void visit(PositionTargetGlobalIntView msg) {
        // no-op
    }

    default void visit(LocalPositionNedSystemGlobalOffsetView msg) {
        // no-op
    }

    default void visit(HilStateView msg) {
        // no-op
    }

    default void visit(HilControlsView msg) {
        // no-op
    }

    default void visit(HilRcInputsRawView msg) {
        // no-op
    }

    default void visit(HilActuatorControlsView msg) {
        // no-op
    }

    default void visit(OpticalFlowView msg) {
        // no-op
    }

    default void visit(GlobalVisionPositionEstimateView msg) {
        // no-op
    }

    default void visit(VisionPositionEstimateView msg) {
        // no-op
    }

    default void visit(VisionSpeedEstimateView msg) {
        // no-op
    }

    default void visit(ViconPositionEstimateView msg) {
        // no-op
    }

    default void visit(HighresImuView msg) {
        // no-op
    }

    default void visit(OpticalFlowRadView msg) {
        // no-op
    }

    default void visit(HilSensorView msg) {
        // no-op
    }

    default void visit(SimStateView msg) {
        // no-op
    }

    default void visit(RadioStatusView msg) {
        // no-op
    }

    default void visit(FileTransferProtocolView msg) {
        // no-op
    }

    default void visit(TimesyncView msg) {
        // no-op
    }

    default void visit(CameraTriggerView msg) {
        // no-op
    }

    default void visit(HilGpsView msg) {
        // no-op
    }

    default void visit(HilOpticalFlowView msg) {
        // no-op
    }

    default void visit(HilStateQuaternionView msg) {
        // no-op
    }

    default void visit(ScaledImu2View msg) {
        // no-op
    }

    default void visit(LogRequestListView msg) {
        // no-op
    }

    default void visit(LogEntryView msg) {
        // no-op
    }

    default void visit(LogRequestDataView msg) {
        // no-op
    }

    default void visit(LogDataView msg) {
        // no-op
    }

    default void visit(LogEraseView msg) {
        // no-op
    }

    default void visit(LogRequestEndView msg) {
        // no-op
    }

    default void visit(GpsInjectDataView msg) {
        // no-op
    }

    default void visit(Gps2RawView msg) {
        // no-op
    }

    default void visit(PowerStatusView msg) {
        // no-op
    }

    default void visit(SerialControlView msg) {
        // no-op
    }

    default void visit(GpsRtkView msg) {
        // no-op
    }

    default void visit(Gps2RtkView msg) {
        // no-op
    }

    default void visit(ScaledImu3View msg) {
        // no-op
    }

    default void visit(DataTransmissionHandshakeView msg) {
        // no-op
    }

    default void visit(EncapsulatedDataView msg) {
        // no-op
    }

    default void visit(DistanceSensorView msg) {
        // no-op
    }

    default void visit(TerrainRequestView msg) {
        // no-op
    }

    default void visit(TerrainDataView msg) {
        // no-op
    }

    default void visit(TerrainCheckView msg) {
        // no-op
    }

    default void visit(TerrainReportView msg) {
        // no-op
    }

    default void visit(ScaledPressure2View msg) {
        // no-op
    }

    default void visit(AttPosMocapView msg) {
        // no-op
    }

    default void visit(SetActuatorControlTargetView msg) {
        // no-op
    }

    default void visit(ActuatorControlTargetView msg) {
        // no-op
    }

    default void visit(AltitudeView msg) {
        // no-op
    }

    default void visit(ResourceRequestView msg) {
        // no-op
    }

    default void visit(ScaledPressure3View msg) {
        // no-op
    }

    default void visit(FollowTargetView msg) {
        // no-op
    }

    default void visit(ControlSystemStateView msg) {
        // no-op
    }

    default void visit(BatteryStatusView msg) {
        // no-op
    }

    default void visit(LandingTargetView msg) {
        // no-op
    }

    default void visit(FenceStatusView msg) {
        // no-op
    }

    default void visit(MagCalReportView msg) {
        // no-op
    }

    default void visit(EfiStatusView msg) {
        // no-op
    }

    default void visit(EstimatorStatusView msg) {
        // no-op
    }

    default void visit(WindCovView msg) {
        // no-op
    }

    default void visit(GpsInputView msg) {
        // no-op
    }

    default void visit(GpsRtcmDataView msg) {
        // no-op
    }

    default void visit(HighLatencyView msg) {
        // no-op
    }

    default void visit(HighLatency2View msg) {
        // no-op
    }

    default void visit(VibrationView msg) {
        // no-op
    }

    default void visit(HomePositionView msg) {
        // no-op
    }

    default void visit(SetHomePositionView msg) {
        // no-op
    }

    default void visit(MessageIntervalView msg) {
        // no-op
    }

    default void visit(ExtendedSysStateView msg) {
        // no-op
    }

    default void visit(AdsbVehicleView msg) {
        // no-op
    }

    default void visit(CollisionView msg) {
        // no-op
    }

    default void visit(V2ExtensionView msg) {
        // no-op
    }

    default void visit(MemoryVectView msg) {
        // no-op
    }

    default void visit(DebugVectView msg) {
        // no-op
    }

    default void visit(NamedValueFloatView msg) {
        // no-op
    }

    default void visit(NamedValueIntView msg) {
        // no-op
    }

    default void visit(StatustextView msg) {
        // no-op
    }

    default void visit(DebugView msg) {
        // no-op
    }

    default void visit(SetupSigningView msg) {
        // no-op
    }

    default void visit(ButtonChangeView msg) {
        // no-op
    }

    default void visit(PlayTuneView msg) {
        // no-op
    }

    default void visit(CameraInformationView msg) {
        // no-op
    }

    default void visit(CameraSettingsView msg) {
        // no-op
    }

    default void visit(StorageInformationView msg) {
        // no-op
    }

    default void visit(CameraCaptureStatusView msg) {
        // no-op
    }

    default void visit(CameraImageCapturedView msg) {
        // no-op
    }

    default void visit(FlightInformationView msg) {
        // no-op
    }

    default void visit(MountOrientationView msg) {
        // no-op
    }

    default void visit(LoggingDataView msg) {
        // no-op
    }

    default void visit(LoggingDataAckedView msg) {
        // no-op
    }

    default void visit(LoggingAckView msg) {
        // no-op
    }

    default void visit(VideoStreamInformationView msg) {
        // no-op
    }

    default void visit(VideoStreamStatusView msg) {
        // no-op
    }

    default void visit(CameraFovStatusView msg) {
        // no-op
    }

    default void visit(CameraTrackingImageStatusView msg) {
        // no-op
    }

    default void visit(CameraTrackingGeoStatusView msg) {
        // no-op
    }

    default void visit(CameraThermalRangeView msg) {
        // no-op
    }

    default void visit(GimbalManagerInformationView msg) {
        // no-op
    }

    default void visit(GimbalManagerStatusView msg) {
        // no-op
    }

    default void visit(GimbalManagerSetAttitudeView msg) {
        // no-op
    }

    default void visit(GimbalDeviceInformationView msg) {
        // no-op
    }

    default void visit(GimbalDeviceSetAttitudeView msg) {
        // no-op
    }

    default void visit(GimbalDeviceAttitudeStatusView msg) {
        // no-op
    }

    default void visit(AutopilotStateForGimbalDeviceView msg) {
        // no-op
    }

    default void visit(GimbalManagerSetPitchyawView msg) {
        // no-op
    }

    default void visit(GimbalManagerSetManualControlView msg) {
        // no-op
    }

    default void visit(EscInfoView msg) {
        // no-op
    }

    default void visit(EscStatusView msg) {
        // no-op
    }

    default void visit(AirspeedView msg) {
        // no-op
    }

    default void visit(WifiConfigApView msg) {
        // no-op
    }

    default void visit(ProtocolVersionView msg) {
        // no-op
    }

    default void visit(AisVesselView msg) {
        // no-op
    }

    default void visit(UavcanNodeStatusView msg) {
        // no-op
    }

    default void visit(UavcanNodeInfoView msg) {
        // no-op
    }

    default void visit(ParamExtRequestReadView msg) {
        // no-op
    }

    default void visit(ParamExtRequestListView msg) {
        // no-op
    }

    default void visit(ParamExtValueView msg) {
        // no-op
    }

    default void visit(ParamExtSetView msg) {
        // no-op
    }

    default void visit(ParamExtAckView msg) {
        // no-op
    }

    default void visit(ObstacleDistanceView msg) {
        // no-op
    }

    default void visit(OdometryView msg) {
        // no-op
    }

    default void visit(TrajectoryRepresentationWaypointsView msg) {
        // no-op
    }

    default void visit(TrajectoryRepresentationBezierView msg) {
        // no-op
    }

    default void visit(CellularStatusView msg) {
        // no-op
    }

    default void visit(IsbdLinkStatusView msg) {
        // no-op
    }

    default void visit(CellularConfigView msg) {
        // no-op
    }

    default void visit(RawRpmView msg) {
        // no-op
    }

    default void visit(UtmGlobalPositionView msg) {
        // no-op
    }

    default void visit(ParamErrorView msg) {
        // no-op
    }

    default void visit(DebugFloatArrayView msg) {
        // no-op
    }

    default void visit(OrbitExecutionStatusView msg) {
        // no-op
    }

    default void visit(SmartBatteryInfoView msg) {
        // no-op
    }

    default void visit(FigureEightExecutionStatusView msg) {
        // no-op
    }

    default void visit(FuelStatusView msg) {
        // no-op
    }

    default void visit(BatteryInfoView msg) {
        // no-op
    }

    default void visit(GeneratorStatusView msg) {
        // no-op
    }

    default void visit(ActuatorOutputStatusView msg) {
        // no-op
    }

    default void visit(RelayStatusView msg) {
        // no-op
    }

    default void visit(TimeEstimateToTargetView msg) {
        // no-op
    }

    default void visit(TunnelView msg) {
        // no-op
    }

    default void visit(CanFrameView msg) {
        // no-op
    }

    default void visit(OnboardComputerStatusView msg) {
        // no-op
    }

    default void visit(ComponentInformationView msg) {
        // no-op
    }

    default void visit(ComponentInformationBasicView msg) {
        // no-op
    }

    default void visit(ComponentMetadataView msg) {
        // no-op
    }

    default void visit(PlayTuneV2View msg) {
        // no-op
    }

    default void visit(SupportedTunesView msg) {
        // no-op
    }

    default void visit(EventView msg) {
        // no-op
    }

    default void visit(CurrentEventSequenceView msg) {
        // no-op
    }

    default void visit(RequestEventView msg) {
        // no-op
    }

    default void visit(ResponseEventErrorView msg) {
        // no-op
    }

    default void visit(AvailableModesView msg) {
        // no-op
    }

    default void visit(CurrentModeView msg) {
        // no-op
    }

    default void visit(AvailableModesMonitorView msg) {
        // no-op
    }

    default void visit(IlluminatorStatusView msg) {
        // no-op
    }

    default void visit(CanfdFrameView msg) {
        // no-op
    }

    default void visit(CanFilterModifyView msg) {
        // no-op
    }

    default void visit(WheelDistanceView msg) {
        // no-op
    }

    default void visit(WinchStatusView msg) {
        // no-op
    }

    default void visit(OpenDroneIdBasicIdView msg) {
        // no-op
    }

    default void visit(OpenDroneIdLocationView msg) {
        // no-op
    }

    default void visit(OpenDroneIdAuthenticationView msg) {
        // no-op
    }

    default void visit(OpenDroneIdSelfIdView msg) {
        // no-op
    }

    default void visit(OpenDroneIdSystemView msg) {
        // no-op
    }

    default void visit(OpenDroneIdOperatorIdView msg) {
        // no-op
    }

    default void visit(OpenDroneIdMessagePackView msg) {
        // no-op
    }

    default void visit(OpenDroneIdArmStatusView msg) {
        // no-op
    }

    default void visit(OpenDroneIdSystemUpdateView msg) {
        // no-op
    }

    default void visit(HygrometerSensorView msg) {
        // no-op
    }
}
