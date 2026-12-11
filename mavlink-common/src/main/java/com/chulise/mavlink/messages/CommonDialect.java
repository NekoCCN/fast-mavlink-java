package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkDialect;
import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;

/**
 * Generated Dialect Registry for: common
 */
public final class CommonDialect implements MavlinkDialect {
    private static final ThreadLocal<ViewPool> VIEW_POOL = ThreadLocal.withInitial(ViewPool::new);

    @Override
    public MavlinkView resolve(int messageId) {
        switch (messageId) {
            case 0: return new HeartbeatView();
            case 33: return new GlobalPositionIntView();
            case 148: return new AutopilotVersionView();
            case 1: return new SysStatusView();
            case 2: return new SystemTimeView();
            case 4: return new PingView();
            case 5: return new ChangeOperatorControlView();
            case 6: return new ChangeOperatorControlAckView();
            case 7: return new AuthKeyView();
            case 8: return new LinkNodeStatusView();
            case 11: return new SetModeView();
            case 20: return new ParamRequestReadView();
            case 21: return new ParamRequestListView();
            case 22: return new ParamValueView();
            case 23: return new ParamSetView();
            case 24: return new GpsRawIntView();
            case 25: return new GpsStatusView();
            case 26: return new ScaledImuView();
            case 27: return new RawImuView();
            case 28: return new RawPressureView();
            case 29: return new ScaledPressureView();
            case 30: return new AttitudeView();
            case 31: return new AttitudeQuaternionView();
            case 32: return new LocalPositionNedView();
            case 34: return new RcChannelsScaledView();
            case 35: return new RcChannelsRawView();
            case 36: return new ServoOutputRawView();
            case 37: return new MissionRequestPartialListView();
            case 38: return new MissionWritePartialListView();
            case 39: return new MissionItemView();
            case 40: return new MissionRequestView();
            case 41: return new MissionSetCurrentView();
            case 42: return new MissionCurrentView();
            case 43: return new MissionRequestListView();
            case 44: return new MissionCountView();
            case 45: return new MissionClearAllView();
            case 46: return new MissionItemReachedView();
            case 47: return new MissionAckView();
            case 48: return new SetGpsGlobalOriginView();
            case 49: return new GpsGlobalOriginView();
            case 50: return new ParamMapRcView();
            case 51: return new MissionRequestIntView();
            case 54: return new SafetySetAllowedAreaView();
            case 55: return new SafetyAllowedAreaView();
            case 61: return new AttitudeQuaternionCovView();
            case 62: return new NavControllerOutputView();
            case 63: return new GlobalPositionIntCovView();
            case 64: return new LocalPositionNedCovView();
            case 65: return new RcChannelsView();
            case 66: return new RequestDataStreamView();
            case 67: return new DataStreamView();
            case 69: return new ManualControlView();
            case 70: return new RcChannelsOverrideView();
            case 73: return new MissionItemIntView();
            case 74: return new VfrHudView();
            case 75: return new CommandIntView();
            case 76: return new CommandLongView();
            case 77: return new CommandAckView();
            case 80: return new CommandCancelView();
            case 81: return new ManualSetpointView();
            case 82: return new SetAttitudeTargetView();
            case 83: return new AttitudeTargetView();
            case 84: return new SetPositionTargetLocalNedView();
            case 85: return new PositionTargetLocalNedView();
            case 86: return new SetPositionTargetGlobalIntView();
            case 87: return new PositionTargetGlobalIntView();
            case 89: return new LocalPositionNedSystemGlobalOffsetView();
            case 90: return new HilStateView();
            case 91: return new HilControlsView();
            case 92: return new HilRcInputsRawView();
            case 93: return new HilActuatorControlsView();
            case 100: return new OpticalFlowView();
            case 101: return new GlobalVisionPositionEstimateView();
            case 102: return new VisionPositionEstimateView();
            case 103: return new VisionSpeedEstimateView();
            case 104: return new ViconPositionEstimateView();
            case 105: return new HighresImuView();
            case 106: return new OpticalFlowRadView();
            case 107: return new HilSensorView();
            case 108: return new SimStateView();
            case 109: return new RadioStatusView();
            case 110: return new FileTransferProtocolView();
            case 111: return new TimesyncView();
            case 112: return new CameraTriggerView();
            case 113: return new HilGpsView();
            case 114: return new HilOpticalFlowView();
            case 115: return new HilStateQuaternionView();
            case 116: return new ScaledImu2View();
            case 117: return new LogRequestListView();
            case 118: return new LogEntryView();
            case 119: return new LogRequestDataView();
            case 120: return new LogDataView();
            case 121: return new LogEraseView();
            case 122: return new LogRequestEndView();
            case 123: return new GpsInjectDataView();
            case 124: return new Gps2RawView();
            case 125: return new PowerStatusView();
            case 126: return new SerialControlView();
            case 127: return new GpsRtkView();
            case 128: return new Gps2RtkView();
            case 129: return new ScaledImu3View();
            case 130: return new DataTransmissionHandshakeView();
            case 131: return new EncapsulatedDataView();
            case 132: return new DistanceSensorView();
            case 133: return new TerrainRequestView();
            case 134: return new TerrainDataView();
            case 135: return new TerrainCheckView();
            case 136: return new TerrainReportView();
            case 137: return new ScaledPressure2View();
            case 138: return new AttPosMocapView();
            case 139: return new SetActuatorControlTargetView();
            case 140: return new ActuatorControlTargetView();
            case 141: return new AltitudeView();
            case 142: return new ResourceRequestView();
            case 143: return new ScaledPressure3View();
            case 144: return new FollowTargetView();
            case 146: return new ControlSystemStateView();
            case 147: return new BatteryStatusView();
            case 149: return new LandingTargetView();
            case 162: return new FenceStatusView();
            case 192: return new MagCalReportView();
            case 225: return new EfiStatusView();
            case 230: return new EstimatorStatusView();
            case 231: return new WindCovView();
            case 232: return new GpsInputView();
            case 233: return new GpsRtcmDataView();
            case 234: return new HighLatencyView();
            case 235: return new HighLatency2View();
            case 241: return new VibrationView();
            case 242: return new HomePositionView();
            case 243: return new SetHomePositionView();
            case 244: return new MessageIntervalView();
            case 245: return new ExtendedSysStateView();
            case 246: return new AdsbVehicleView();
            case 247: return new CollisionView();
            case 248: return new V2ExtensionView();
            case 249: return new MemoryVectView();
            case 250: return new DebugVectView();
            case 251: return new NamedValueFloatView();
            case 252: return new NamedValueIntView();
            case 253: return new StatustextView();
            case 254: return new DebugView();
            case 256: return new SetupSigningView();
            case 257: return new ButtonChangeView();
            case 258: return new PlayTuneView();
            case 259: return new CameraInformationView();
            case 260: return new CameraSettingsView();
            case 261: return new StorageInformationView();
            case 262: return new CameraCaptureStatusView();
            case 263: return new CameraImageCapturedView();
            case 264: return new FlightInformationView();
            case 265: return new MountOrientationView();
            case 266: return new LoggingDataView();
            case 267: return new LoggingDataAckedView();
            case 268: return new LoggingAckView();
            case 269: return new VideoStreamInformationView();
            case 270: return new VideoStreamStatusView();
            case 271: return new CameraFovStatusView();
            case 275: return new CameraTrackingImageStatusView();
            case 276: return new CameraTrackingGeoStatusView();
            case 277: return new CameraThermalRangeView();
            case 280: return new GimbalManagerInformationView();
            case 281: return new GimbalManagerStatusView();
            case 282: return new GimbalManagerSetAttitudeView();
            case 283: return new GimbalDeviceInformationView();
            case 284: return new GimbalDeviceSetAttitudeView();
            case 285: return new GimbalDeviceAttitudeStatusView();
            case 286: return new AutopilotStateForGimbalDeviceView();
            case 287: return new GimbalManagerSetPitchyawView();
            case 288: return new GimbalManagerSetManualControlView();
            case 290: return new EscInfoView();
            case 291: return new EscStatusView();
            case 295: return new AirspeedView();
            case 299: return new WifiConfigApView();
            case 300: return new ProtocolVersionView();
            case 301: return new AisVesselView();
            case 310: return new UavcanNodeStatusView();
            case 311: return new UavcanNodeInfoView();
            case 320: return new ParamExtRequestReadView();
            case 321: return new ParamExtRequestListView();
            case 322: return new ParamExtValueView();
            case 323: return new ParamExtSetView();
            case 324: return new ParamExtAckView();
            case 330: return new ObstacleDistanceView();
            case 331: return new OdometryView();
            case 332: return new TrajectoryRepresentationWaypointsView();
            case 333: return new TrajectoryRepresentationBezierView();
            case 334: return new CellularStatusView();
            case 335: return new IsbdLinkStatusView();
            case 336: return new CellularConfigView();
            case 339: return new RawRpmView();
            case 340: return new UtmGlobalPositionView();
            case 345: return new ParamErrorView();
            case 350: return new DebugFloatArrayView();
            case 360: return new OrbitExecutionStatusView();
            case 370: return new SmartBatteryInfoView();
            case 361: return new FigureEightExecutionStatusView();
            case 371: return new FuelStatusView();
            case 372: return new BatteryInfoView();
            case 373: return new GeneratorStatusView();
            case 375: return new ActuatorOutputStatusView();
            case 376: return new RelayStatusView();
            case 380: return new TimeEstimateToTargetView();
            case 385: return new TunnelView();
            case 386: return new CanFrameView();
            case 390: return new OnboardComputerStatusView();
            case 395: return new ComponentInformationView();
            case 396: return new ComponentInformationBasicView();
            case 397: return new ComponentMetadataView();
            case 400: return new PlayTuneV2View();
            case 401: return new SupportedTunesView();
            case 410: return new EventView();
            case 411: return new CurrentEventSequenceView();
            case 412: return new RequestEventView();
            case 413: return new ResponseEventErrorView();
            case 435: return new AvailableModesView();
            case 436: return new CurrentModeView();
            case 437: return new AvailableModesMonitorView();
            case 440: return new IlluminatorStatusView();
            case 387: return new CanfdFrameView();
            case 388: return new CanFilterModifyView();
            case 9000: return new WheelDistanceView();
            case 9005: return new WinchStatusView();
            case 12900: return new OpenDroneIdBasicIdView();
            case 12901: return new OpenDroneIdLocationView();
            case 12902: return new OpenDroneIdAuthenticationView();
            case 12903: return new OpenDroneIdSelfIdView();
            case 12904: return new OpenDroneIdSystemView();
            case 12905: return new OpenDroneIdOperatorIdView();
            case 12915: return new OpenDroneIdMessagePackView();
            case 12918: return new OpenDroneIdArmStatusView();
            case 12919: return new OpenDroneIdSystemUpdateView();
            case 12920: return new HygrometerSensorView();
            default: return null;
        }
    }

    public void accept(MavlinkPacketView packet, CommonVisitor visitor) {
        acceptNew(packet, visitor);
    }

    /**
     * Allocates a new view instance per call.
     */
    public void acceptNew(MavlinkPacketView packet, CommonVisitor visitor) {
        int messageId = packet.getMessageId();
        switch (messageId) {
            case 0: {
                HeartbeatView v = new HeartbeatView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 33: {
                GlobalPositionIntView v = new GlobalPositionIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 148: {
                AutopilotVersionView v = new AutopilotVersionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 1: {
                SysStatusView v = new SysStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 2: {
                SystemTimeView v = new SystemTimeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 4: {
                PingView v = new PingView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 5: {
                ChangeOperatorControlView v = new ChangeOperatorControlView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 6: {
                ChangeOperatorControlAckView v = new ChangeOperatorControlAckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 7: {
                AuthKeyView v = new AuthKeyView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 8: {
                LinkNodeStatusView v = new LinkNodeStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 11: {
                SetModeView v = new SetModeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 20: {
                ParamRequestReadView v = new ParamRequestReadView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 21: {
                ParamRequestListView v = new ParamRequestListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 22: {
                ParamValueView v = new ParamValueView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 23: {
                ParamSetView v = new ParamSetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 24: {
                GpsRawIntView v = new GpsRawIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 25: {
                GpsStatusView v = new GpsStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 26: {
                ScaledImuView v = new ScaledImuView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 27: {
                RawImuView v = new RawImuView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 28: {
                RawPressureView v = new RawPressureView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 29: {
                ScaledPressureView v = new ScaledPressureView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 30: {
                AttitudeView v = new AttitudeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 31: {
                AttitudeQuaternionView v = new AttitudeQuaternionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 32: {
                LocalPositionNedView v = new LocalPositionNedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 34: {
                RcChannelsScaledView v = new RcChannelsScaledView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 35: {
                RcChannelsRawView v = new RcChannelsRawView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 36: {
                ServoOutputRawView v = new ServoOutputRawView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 37: {
                MissionRequestPartialListView v = new MissionRequestPartialListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 38: {
                MissionWritePartialListView v = new MissionWritePartialListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 39: {
                MissionItemView v = new MissionItemView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 40: {
                MissionRequestView v = new MissionRequestView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 41: {
                MissionSetCurrentView v = new MissionSetCurrentView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 42: {
                MissionCurrentView v = new MissionCurrentView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 43: {
                MissionRequestListView v = new MissionRequestListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 44: {
                MissionCountView v = new MissionCountView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 45: {
                MissionClearAllView v = new MissionClearAllView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 46: {
                MissionItemReachedView v = new MissionItemReachedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 47: {
                MissionAckView v = new MissionAckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 48: {
                SetGpsGlobalOriginView v = new SetGpsGlobalOriginView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 49: {
                GpsGlobalOriginView v = new GpsGlobalOriginView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 50: {
                ParamMapRcView v = new ParamMapRcView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 51: {
                MissionRequestIntView v = new MissionRequestIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 54: {
                SafetySetAllowedAreaView v = new SafetySetAllowedAreaView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 55: {
                SafetyAllowedAreaView v = new SafetyAllowedAreaView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 61: {
                AttitudeQuaternionCovView v = new AttitudeQuaternionCovView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 62: {
                NavControllerOutputView v = new NavControllerOutputView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 63: {
                GlobalPositionIntCovView v = new GlobalPositionIntCovView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 64: {
                LocalPositionNedCovView v = new LocalPositionNedCovView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 65: {
                RcChannelsView v = new RcChannelsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 66: {
                RequestDataStreamView v = new RequestDataStreamView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 67: {
                DataStreamView v = new DataStreamView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 69: {
                ManualControlView v = new ManualControlView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 70: {
                RcChannelsOverrideView v = new RcChannelsOverrideView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 73: {
                MissionItemIntView v = new MissionItemIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 74: {
                VfrHudView v = new VfrHudView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 75: {
                CommandIntView v = new CommandIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 76: {
                CommandLongView v = new CommandLongView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 77: {
                CommandAckView v = new CommandAckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 80: {
                CommandCancelView v = new CommandCancelView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 81: {
                ManualSetpointView v = new ManualSetpointView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 82: {
                SetAttitudeTargetView v = new SetAttitudeTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 83: {
                AttitudeTargetView v = new AttitudeTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 84: {
                SetPositionTargetLocalNedView v = new SetPositionTargetLocalNedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 85: {
                PositionTargetLocalNedView v = new PositionTargetLocalNedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 86: {
                SetPositionTargetGlobalIntView v = new SetPositionTargetGlobalIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 87: {
                PositionTargetGlobalIntView v = new PositionTargetGlobalIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 89: {
                LocalPositionNedSystemGlobalOffsetView v = new LocalPositionNedSystemGlobalOffsetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 90: {
                HilStateView v = new HilStateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 91: {
                HilControlsView v = new HilControlsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 92: {
                HilRcInputsRawView v = new HilRcInputsRawView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 93: {
                HilActuatorControlsView v = new HilActuatorControlsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 100: {
                OpticalFlowView v = new OpticalFlowView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 101: {
                GlobalVisionPositionEstimateView v = new GlobalVisionPositionEstimateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 102: {
                VisionPositionEstimateView v = new VisionPositionEstimateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 103: {
                VisionSpeedEstimateView v = new VisionSpeedEstimateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 104: {
                ViconPositionEstimateView v = new ViconPositionEstimateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 105: {
                HighresImuView v = new HighresImuView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 106: {
                OpticalFlowRadView v = new OpticalFlowRadView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 107: {
                HilSensorView v = new HilSensorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 108: {
                SimStateView v = new SimStateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 109: {
                RadioStatusView v = new RadioStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 110: {
                FileTransferProtocolView v = new FileTransferProtocolView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 111: {
                TimesyncView v = new TimesyncView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 112: {
                CameraTriggerView v = new CameraTriggerView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 113: {
                HilGpsView v = new HilGpsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 114: {
                HilOpticalFlowView v = new HilOpticalFlowView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 115: {
                HilStateQuaternionView v = new HilStateQuaternionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 116: {
                ScaledImu2View v = new ScaledImu2View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 117: {
                LogRequestListView v = new LogRequestListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 118: {
                LogEntryView v = new LogEntryView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 119: {
                LogRequestDataView v = new LogRequestDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 120: {
                LogDataView v = new LogDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 121: {
                LogEraseView v = new LogEraseView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 122: {
                LogRequestEndView v = new LogRequestEndView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 123: {
                GpsInjectDataView v = new GpsInjectDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 124: {
                Gps2RawView v = new Gps2RawView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 125: {
                PowerStatusView v = new PowerStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 126: {
                SerialControlView v = new SerialControlView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 127: {
                GpsRtkView v = new GpsRtkView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 128: {
                Gps2RtkView v = new Gps2RtkView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 129: {
                ScaledImu3View v = new ScaledImu3View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 130: {
                DataTransmissionHandshakeView v = new DataTransmissionHandshakeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 131: {
                EncapsulatedDataView v = new EncapsulatedDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 132: {
                DistanceSensorView v = new DistanceSensorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 133: {
                TerrainRequestView v = new TerrainRequestView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 134: {
                TerrainDataView v = new TerrainDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 135: {
                TerrainCheckView v = new TerrainCheckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 136: {
                TerrainReportView v = new TerrainReportView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 137: {
                ScaledPressure2View v = new ScaledPressure2View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 138: {
                AttPosMocapView v = new AttPosMocapView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 139: {
                SetActuatorControlTargetView v = new SetActuatorControlTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 140: {
                ActuatorControlTargetView v = new ActuatorControlTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 141: {
                AltitudeView v = new AltitudeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 142: {
                ResourceRequestView v = new ResourceRequestView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 143: {
                ScaledPressure3View v = new ScaledPressure3View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 144: {
                FollowTargetView v = new FollowTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 146: {
                ControlSystemStateView v = new ControlSystemStateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 147: {
                BatteryStatusView v = new BatteryStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 149: {
                LandingTargetView v = new LandingTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 162: {
                FenceStatusView v = new FenceStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 192: {
                MagCalReportView v = new MagCalReportView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 225: {
                EfiStatusView v = new EfiStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 230: {
                EstimatorStatusView v = new EstimatorStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 231: {
                WindCovView v = new WindCovView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 232: {
                GpsInputView v = new GpsInputView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 233: {
                GpsRtcmDataView v = new GpsRtcmDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 234: {
                HighLatencyView v = new HighLatencyView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 235: {
                HighLatency2View v = new HighLatency2View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 241: {
                VibrationView v = new VibrationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 242: {
                HomePositionView v = new HomePositionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 243: {
                SetHomePositionView v = new SetHomePositionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 244: {
                MessageIntervalView v = new MessageIntervalView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 245: {
                ExtendedSysStateView v = new ExtendedSysStateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 246: {
                AdsbVehicleView v = new AdsbVehicleView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 247: {
                CollisionView v = new CollisionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 248: {
                V2ExtensionView v = new V2ExtensionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 249: {
                MemoryVectView v = new MemoryVectView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 250: {
                DebugVectView v = new DebugVectView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 251: {
                NamedValueFloatView v = new NamedValueFloatView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 252: {
                NamedValueIntView v = new NamedValueIntView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 253: {
                StatustextView v = new StatustextView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 254: {
                DebugView v = new DebugView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 256: {
                SetupSigningView v = new SetupSigningView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 257: {
                ButtonChangeView v = new ButtonChangeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 258: {
                PlayTuneView v = new PlayTuneView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 259: {
                CameraInformationView v = new CameraInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 260: {
                CameraSettingsView v = new CameraSettingsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 261: {
                StorageInformationView v = new StorageInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 262: {
                CameraCaptureStatusView v = new CameraCaptureStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 263: {
                CameraImageCapturedView v = new CameraImageCapturedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 264: {
                FlightInformationView v = new FlightInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 265: {
                MountOrientationView v = new MountOrientationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 266: {
                LoggingDataView v = new LoggingDataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 267: {
                LoggingDataAckedView v = new LoggingDataAckedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 268: {
                LoggingAckView v = new LoggingAckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 269: {
                VideoStreamInformationView v = new VideoStreamInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 270: {
                VideoStreamStatusView v = new VideoStreamStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 271: {
                CameraFovStatusView v = new CameraFovStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 275: {
                CameraTrackingImageStatusView v = new CameraTrackingImageStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 276: {
                CameraTrackingGeoStatusView v = new CameraTrackingGeoStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 277: {
                CameraThermalRangeView v = new CameraThermalRangeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 280: {
                GimbalManagerInformationView v = new GimbalManagerInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 281: {
                GimbalManagerStatusView v = new GimbalManagerStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 282: {
                GimbalManagerSetAttitudeView v = new GimbalManagerSetAttitudeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 283: {
                GimbalDeviceInformationView v = new GimbalDeviceInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 284: {
                GimbalDeviceSetAttitudeView v = new GimbalDeviceSetAttitudeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 285: {
                GimbalDeviceAttitudeStatusView v = new GimbalDeviceAttitudeStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 286: {
                AutopilotStateForGimbalDeviceView v = new AutopilotStateForGimbalDeviceView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 287: {
                GimbalManagerSetPitchyawView v = new GimbalManagerSetPitchyawView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 288: {
                GimbalManagerSetManualControlView v = new GimbalManagerSetManualControlView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 290: {
                EscInfoView v = new EscInfoView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 291: {
                EscStatusView v = new EscStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 295: {
                AirspeedView v = new AirspeedView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 299: {
                WifiConfigApView v = new WifiConfigApView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 300: {
                ProtocolVersionView v = new ProtocolVersionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 301: {
                AisVesselView v = new AisVesselView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 310: {
                UavcanNodeStatusView v = new UavcanNodeStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 311: {
                UavcanNodeInfoView v = new UavcanNodeInfoView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 320: {
                ParamExtRequestReadView v = new ParamExtRequestReadView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 321: {
                ParamExtRequestListView v = new ParamExtRequestListView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 322: {
                ParamExtValueView v = new ParamExtValueView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 323: {
                ParamExtSetView v = new ParamExtSetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 324: {
                ParamExtAckView v = new ParamExtAckView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 330: {
                ObstacleDistanceView v = new ObstacleDistanceView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 331: {
                OdometryView v = new OdometryView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 332: {
                TrajectoryRepresentationWaypointsView v = new TrajectoryRepresentationWaypointsView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 333: {
                TrajectoryRepresentationBezierView v = new TrajectoryRepresentationBezierView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 334: {
                CellularStatusView v = new CellularStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 335: {
                IsbdLinkStatusView v = new IsbdLinkStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 336: {
                CellularConfigView v = new CellularConfigView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 339: {
                RawRpmView v = new RawRpmView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 340: {
                UtmGlobalPositionView v = new UtmGlobalPositionView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 345: {
                ParamErrorView v = new ParamErrorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 350: {
                DebugFloatArrayView v = new DebugFloatArrayView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 360: {
                OrbitExecutionStatusView v = new OrbitExecutionStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 370: {
                SmartBatteryInfoView v = new SmartBatteryInfoView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 361: {
                FigureEightExecutionStatusView v = new FigureEightExecutionStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 371: {
                FuelStatusView v = new FuelStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 372: {
                BatteryInfoView v = new BatteryInfoView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 373: {
                GeneratorStatusView v = new GeneratorStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 375: {
                ActuatorOutputStatusView v = new ActuatorOutputStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 376: {
                RelayStatusView v = new RelayStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 380: {
                TimeEstimateToTargetView v = new TimeEstimateToTargetView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 385: {
                TunnelView v = new TunnelView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 386: {
                CanFrameView v = new CanFrameView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 390: {
                OnboardComputerStatusView v = new OnboardComputerStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 395: {
                ComponentInformationView v = new ComponentInformationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 396: {
                ComponentInformationBasicView v = new ComponentInformationBasicView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 397: {
                ComponentMetadataView v = new ComponentMetadataView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 400: {
                PlayTuneV2View v = new PlayTuneV2View();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 401: {
                SupportedTunesView v = new SupportedTunesView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 410: {
                EventView v = new EventView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 411: {
                CurrentEventSequenceView v = new CurrentEventSequenceView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 412: {
                RequestEventView v = new RequestEventView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 413: {
                ResponseEventErrorView v = new ResponseEventErrorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 435: {
                AvailableModesView v = new AvailableModesView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 436: {
                CurrentModeView v = new CurrentModeView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 437: {
                AvailableModesMonitorView v = new AvailableModesMonitorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 440: {
                IlluminatorStatusView v = new IlluminatorStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 387: {
                CanfdFrameView v = new CanfdFrameView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 388: {
                CanFilterModifyView v = new CanFilterModifyView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 9000: {
                WheelDistanceView v = new WheelDistanceView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 9005: {
                WinchStatusView v = new WinchStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12900: {
                OpenDroneIdBasicIdView v = new OpenDroneIdBasicIdView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12901: {
                OpenDroneIdLocationView v = new OpenDroneIdLocationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12902: {
                OpenDroneIdAuthenticationView v = new OpenDroneIdAuthenticationView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12903: {
                OpenDroneIdSelfIdView v = new OpenDroneIdSelfIdView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12904: {
                OpenDroneIdSystemView v = new OpenDroneIdSystemView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12905: {
                OpenDroneIdOperatorIdView v = new OpenDroneIdOperatorIdView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12915: {
                OpenDroneIdMessagePackView v = new OpenDroneIdMessagePackView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12918: {
                OpenDroneIdArmStatusView v = new OpenDroneIdArmStatusView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12919: {
                OpenDroneIdSystemUpdateView v = new OpenDroneIdSystemUpdateView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12920: {
                HygrometerSensorView v = new HygrometerSensorView();
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            default: break;
        }
    }

    /**
     * Fast path: reuses per-thread view instances. Do not retain view references beyond this call.
     * Thread-confined; do not share across threads or cache.
     */
    public void acceptFast(MavlinkPacketView packet, CommonVisitor visitor) {
        ViewPool pool = VIEW_POOL.get();
        int messageId = packet.getMessageId();
        switch (messageId) {
            case 0: {
                HeartbeatView v = pool.v0;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 33: {
                GlobalPositionIntView v = pool.v33;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 148: {
                AutopilotVersionView v = pool.v148;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 1: {
                SysStatusView v = pool.v1;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 2: {
                SystemTimeView v = pool.v2;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 4: {
                PingView v = pool.v4;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 5: {
                ChangeOperatorControlView v = pool.v5;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 6: {
                ChangeOperatorControlAckView v = pool.v6;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 7: {
                AuthKeyView v = pool.v7;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 8: {
                LinkNodeStatusView v = pool.v8;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 11: {
                SetModeView v = pool.v11;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 20: {
                ParamRequestReadView v = pool.v20;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 21: {
                ParamRequestListView v = pool.v21;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 22: {
                ParamValueView v = pool.v22;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 23: {
                ParamSetView v = pool.v23;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 24: {
                GpsRawIntView v = pool.v24;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 25: {
                GpsStatusView v = pool.v25;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 26: {
                ScaledImuView v = pool.v26;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 27: {
                RawImuView v = pool.v27;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 28: {
                RawPressureView v = pool.v28;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 29: {
                ScaledPressureView v = pool.v29;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 30: {
                AttitudeView v = pool.v30;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 31: {
                AttitudeQuaternionView v = pool.v31;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 32: {
                LocalPositionNedView v = pool.v32;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 34: {
                RcChannelsScaledView v = pool.v34;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 35: {
                RcChannelsRawView v = pool.v35;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 36: {
                ServoOutputRawView v = pool.v36;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 37: {
                MissionRequestPartialListView v = pool.v37;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 38: {
                MissionWritePartialListView v = pool.v38;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 39: {
                MissionItemView v = pool.v39;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 40: {
                MissionRequestView v = pool.v40;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 41: {
                MissionSetCurrentView v = pool.v41;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 42: {
                MissionCurrentView v = pool.v42;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 43: {
                MissionRequestListView v = pool.v43;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 44: {
                MissionCountView v = pool.v44;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 45: {
                MissionClearAllView v = pool.v45;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 46: {
                MissionItemReachedView v = pool.v46;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 47: {
                MissionAckView v = pool.v47;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 48: {
                SetGpsGlobalOriginView v = pool.v48;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 49: {
                GpsGlobalOriginView v = pool.v49;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 50: {
                ParamMapRcView v = pool.v50;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 51: {
                MissionRequestIntView v = pool.v51;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 54: {
                SafetySetAllowedAreaView v = pool.v54;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 55: {
                SafetyAllowedAreaView v = pool.v55;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 61: {
                AttitudeQuaternionCovView v = pool.v61;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 62: {
                NavControllerOutputView v = pool.v62;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 63: {
                GlobalPositionIntCovView v = pool.v63;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 64: {
                LocalPositionNedCovView v = pool.v64;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 65: {
                RcChannelsView v = pool.v65;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 66: {
                RequestDataStreamView v = pool.v66;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 67: {
                DataStreamView v = pool.v67;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 69: {
                ManualControlView v = pool.v69;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 70: {
                RcChannelsOverrideView v = pool.v70;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 73: {
                MissionItemIntView v = pool.v73;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 74: {
                VfrHudView v = pool.v74;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 75: {
                CommandIntView v = pool.v75;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 76: {
                CommandLongView v = pool.v76;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 77: {
                CommandAckView v = pool.v77;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 80: {
                CommandCancelView v = pool.v80;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 81: {
                ManualSetpointView v = pool.v81;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 82: {
                SetAttitudeTargetView v = pool.v82;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 83: {
                AttitudeTargetView v = pool.v83;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 84: {
                SetPositionTargetLocalNedView v = pool.v84;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 85: {
                PositionTargetLocalNedView v = pool.v85;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 86: {
                SetPositionTargetGlobalIntView v = pool.v86;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 87: {
                PositionTargetGlobalIntView v = pool.v87;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 89: {
                LocalPositionNedSystemGlobalOffsetView v = pool.v89;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 90: {
                HilStateView v = pool.v90;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 91: {
                HilControlsView v = pool.v91;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 92: {
                HilRcInputsRawView v = pool.v92;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 93: {
                HilActuatorControlsView v = pool.v93;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 100: {
                OpticalFlowView v = pool.v100;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 101: {
                GlobalVisionPositionEstimateView v = pool.v101;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 102: {
                VisionPositionEstimateView v = pool.v102;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 103: {
                VisionSpeedEstimateView v = pool.v103;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 104: {
                ViconPositionEstimateView v = pool.v104;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 105: {
                HighresImuView v = pool.v105;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 106: {
                OpticalFlowRadView v = pool.v106;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 107: {
                HilSensorView v = pool.v107;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 108: {
                SimStateView v = pool.v108;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 109: {
                RadioStatusView v = pool.v109;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 110: {
                FileTransferProtocolView v = pool.v110;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 111: {
                TimesyncView v = pool.v111;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 112: {
                CameraTriggerView v = pool.v112;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 113: {
                HilGpsView v = pool.v113;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 114: {
                HilOpticalFlowView v = pool.v114;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 115: {
                HilStateQuaternionView v = pool.v115;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 116: {
                ScaledImu2View v = pool.v116;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 117: {
                LogRequestListView v = pool.v117;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 118: {
                LogEntryView v = pool.v118;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 119: {
                LogRequestDataView v = pool.v119;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 120: {
                LogDataView v = pool.v120;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 121: {
                LogEraseView v = pool.v121;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 122: {
                LogRequestEndView v = pool.v122;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 123: {
                GpsInjectDataView v = pool.v123;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 124: {
                Gps2RawView v = pool.v124;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 125: {
                PowerStatusView v = pool.v125;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 126: {
                SerialControlView v = pool.v126;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 127: {
                GpsRtkView v = pool.v127;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 128: {
                Gps2RtkView v = pool.v128;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 129: {
                ScaledImu3View v = pool.v129;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 130: {
                DataTransmissionHandshakeView v = pool.v130;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 131: {
                EncapsulatedDataView v = pool.v131;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 132: {
                DistanceSensorView v = pool.v132;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 133: {
                TerrainRequestView v = pool.v133;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 134: {
                TerrainDataView v = pool.v134;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 135: {
                TerrainCheckView v = pool.v135;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 136: {
                TerrainReportView v = pool.v136;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 137: {
                ScaledPressure2View v = pool.v137;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 138: {
                AttPosMocapView v = pool.v138;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 139: {
                SetActuatorControlTargetView v = pool.v139;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 140: {
                ActuatorControlTargetView v = pool.v140;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 141: {
                AltitudeView v = pool.v141;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 142: {
                ResourceRequestView v = pool.v142;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 143: {
                ScaledPressure3View v = pool.v143;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 144: {
                FollowTargetView v = pool.v144;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 146: {
                ControlSystemStateView v = pool.v146;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 147: {
                BatteryStatusView v = pool.v147;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 149: {
                LandingTargetView v = pool.v149;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 162: {
                FenceStatusView v = pool.v162;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 192: {
                MagCalReportView v = pool.v192;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 225: {
                EfiStatusView v = pool.v225;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 230: {
                EstimatorStatusView v = pool.v230;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 231: {
                WindCovView v = pool.v231;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 232: {
                GpsInputView v = pool.v232;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 233: {
                GpsRtcmDataView v = pool.v233;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 234: {
                HighLatencyView v = pool.v234;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 235: {
                HighLatency2View v = pool.v235;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 241: {
                VibrationView v = pool.v241;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 242: {
                HomePositionView v = pool.v242;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 243: {
                SetHomePositionView v = pool.v243;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 244: {
                MessageIntervalView v = pool.v244;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 245: {
                ExtendedSysStateView v = pool.v245;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 246: {
                AdsbVehicleView v = pool.v246;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 247: {
                CollisionView v = pool.v247;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 248: {
                V2ExtensionView v = pool.v248;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 249: {
                MemoryVectView v = pool.v249;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 250: {
                DebugVectView v = pool.v250;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 251: {
                NamedValueFloatView v = pool.v251;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 252: {
                NamedValueIntView v = pool.v252;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 253: {
                StatustextView v = pool.v253;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 254: {
                DebugView v = pool.v254;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 256: {
                SetupSigningView v = pool.v256;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 257: {
                ButtonChangeView v = pool.v257;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 258: {
                PlayTuneView v = pool.v258;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 259: {
                CameraInformationView v = pool.v259;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 260: {
                CameraSettingsView v = pool.v260;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 261: {
                StorageInformationView v = pool.v261;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 262: {
                CameraCaptureStatusView v = pool.v262;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 263: {
                CameraImageCapturedView v = pool.v263;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 264: {
                FlightInformationView v = pool.v264;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 265: {
                MountOrientationView v = pool.v265;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 266: {
                LoggingDataView v = pool.v266;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 267: {
                LoggingDataAckedView v = pool.v267;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 268: {
                LoggingAckView v = pool.v268;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 269: {
                VideoStreamInformationView v = pool.v269;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 270: {
                VideoStreamStatusView v = pool.v270;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 271: {
                CameraFovStatusView v = pool.v271;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 275: {
                CameraTrackingImageStatusView v = pool.v275;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 276: {
                CameraTrackingGeoStatusView v = pool.v276;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 277: {
                CameraThermalRangeView v = pool.v277;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 280: {
                GimbalManagerInformationView v = pool.v280;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 281: {
                GimbalManagerStatusView v = pool.v281;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 282: {
                GimbalManagerSetAttitudeView v = pool.v282;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 283: {
                GimbalDeviceInformationView v = pool.v283;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 284: {
                GimbalDeviceSetAttitudeView v = pool.v284;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 285: {
                GimbalDeviceAttitudeStatusView v = pool.v285;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 286: {
                AutopilotStateForGimbalDeviceView v = pool.v286;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 287: {
                GimbalManagerSetPitchyawView v = pool.v287;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 288: {
                GimbalManagerSetManualControlView v = pool.v288;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 290: {
                EscInfoView v = pool.v290;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 291: {
                EscStatusView v = pool.v291;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 295: {
                AirspeedView v = pool.v295;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 299: {
                WifiConfigApView v = pool.v299;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 300: {
                ProtocolVersionView v = pool.v300;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 301: {
                AisVesselView v = pool.v301;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 310: {
                UavcanNodeStatusView v = pool.v310;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 311: {
                UavcanNodeInfoView v = pool.v311;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 320: {
                ParamExtRequestReadView v = pool.v320;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 321: {
                ParamExtRequestListView v = pool.v321;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 322: {
                ParamExtValueView v = pool.v322;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 323: {
                ParamExtSetView v = pool.v323;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 324: {
                ParamExtAckView v = pool.v324;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 330: {
                ObstacleDistanceView v = pool.v330;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 331: {
                OdometryView v = pool.v331;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 332: {
                TrajectoryRepresentationWaypointsView v = pool.v332;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 333: {
                TrajectoryRepresentationBezierView v = pool.v333;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 334: {
                CellularStatusView v = pool.v334;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 335: {
                IsbdLinkStatusView v = pool.v335;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 336: {
                CellularConfigView v = pool.v336;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 339: {
                RawRpmView v = pool.v339;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 340: {
                UtmGlobalPositionView v = pool.v340;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 345: {
                ParamErrorView v = pool.v345;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 350: {
                DebugFloatArrayView v = pool.v350;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 360: {
                OrbitExecutionStatusView v = pool.v360;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 370: {
                SmartBatteryInfoView v = pool.v370;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 361: {
                FigureEightExecutionStatusView v = pool.v361;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 371: {
                FuelStatusView v = pool.v371;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 372: {
                BatteryInfoView v = pool.v372;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 373: {
                GeneratorStatusView v = pool.v373;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 375: {
                ActuatorOutputStatusView v = pool.v375;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 376: {
                RelayStatusView v = pool.v376;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 380: {
                TimeEstimateToTargetView v = pool.v380;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 385: {
                TunnelView v = pool.v385;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 386: {
                CanFrameView v = pool.v386;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 390: {
                OnboardComputerStatusView v = pool.v390;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 395: {
                ComponentInformationView v = pool.v395;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 396: {
                ComponentInformationBasicView v = pool.v396;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 397: {
                ComponentMetadataView v = pool.v397;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 400: {
                PlayTuneV2View v = pool.v400;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 401: {
                SupportedTunesView v = pool.v401;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 410: {
                EventView v = pool.v410;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 411: {
                CurrentEventSequenceView v = pool.v411;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 412: {
                RequestEventView v = pool.v412;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 413: {
                ResponseEventErrorView v = pool.v413;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 435: {
                AvailableModesView v = pool.v435;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 436: {
                CurrentModeView v = pool.v436;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 437: {
                AvailableModesMonitorView v = pool.v437;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 440: {
                IlluminatorStatusView v = pool.v440;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 387: {
                CanfdFrameView v = pool.v387;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 388: {
                CanFilterModifyView v = pool.v388;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 9000: {
                WheelDistanceView v = pool.v9000;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 9005: {
                WinchStatusView v = pool.v9005;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12900: {
                OpenDroneIdBasicIdView v = pool.v12900;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12901: {
                OpenDroneIdLocationView v = pool.v12901;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12902: {
                OpenDroneIdAuthenticationView v = pool.v12902;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12903: {
                OpenDroneIdSelfIdView v = pool.v12903;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12904: {
                OpenDroneIdSystemView v = pool.v12904;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12905: {
                OpenDroneIdOperatorIdView v = pool.v12905;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12915: {
                OpenDroneIdMessagePackView v = pool.v12915;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12918: {
                OpenDroneIdArmStatusView v = pool.v12918;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12919: {
                OpenDroneIdSystemUpdateView v = pool.v12919;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            case 12920: {
                HygrometerSensorView v = pool.v12920;
                v.wrap(packet);
                visitor.visit(v);
                break;
            }
            default: break;
        }
    }

    @Override
    public boolean supports(int messageId) {
        return resolve(messageId) != null;
    }

    private static final class ViewPool {
        private final HeartbeatView v0 = new HeartbeatView();

        private final GlobalPositionIntView v33 = new GlobalPositionIntView();

        private final AutopilotVersionView v148 = new AutopilotVersionView();

        private final SysStatusView v1 = new SysStatusView();

        private final SystemTimeView v2 = new SystemTimeView();

        private final PingView v4 = new PingView();

        private final ChangeOperatorControlView v5 = new ChangeOperatorControlView();

        private final ChangeOperatorControlAckView v6 = new ChangeOperatorControlAckView();

        private final AuthKeyView v7 = new AuthKeyView();

        private final LinkNodeStatusView v8 = new LinkNodeStatusView();

        private final SetModeView v11 = new SetModeView();

        private final ParamRequestReadView v20 = new ParamRequestReadView();

        private final ParamRequestListView v21 = new ParamRequestListView();

        private final ParamValueView v22 = new ParamValueView();

        private final ParamSetView v23 = new ParamSetView();

        private final GpsRawIntView v24 = new GpsRawIntView();

        private final GpsStatusView v25 = new GpsStatusView();

        private final ScaledImuView v26 = new ScaledImuView();

        private final RawImuView v27 = new RawImuView();

        private final RawPressureView v28 = new RawPressureView();

        private final ScaledPressureView v29 = new ScaledPressureView();

        private final AttitudeView v30 = new AttitudeView();

        private final AttitudeQuaternionView v31 = new AttitudeQuaternionView();

        private final LocalPositionNedView v32 = new LocalPositionNedView();

        private final RcChannelsScaledView v34 = new RcChannelsScaledView();

        private final RcChannelsRawView v35 = new RcChannelsRawView();

        private final ServoOutputRawView v36 = new ServoOutputRawView();

        private final MissionRequestPartialListView v37 = new MissionRequestPartialListView();

        private final MissionWritePartialListView v38 = new MissionWritePartialListView();

        private final MissionItemView v39 = new MissionItemView();

        private final MissionRequestView v40 = new MissionRequestView();

        private final MissionSetCurrentView v41 = new MissionSetCurrentView();

        private final MissionCurrentView v42 = new MissionCurrentView();

        private final MissionRequestListView v43 = new MissionRequestListView();

        private final MissionCountView v44 = new MissionCountView();

        private final MissionClearAllView v45 = new MissionClearAllView();

        private final MissionItemReachedView v46 = new MissionItemReachedView();

        private final MissionAckView v47 = new MissionAckView();

        private final SetGpsGlobalOriginView v48 = new SetGpsGlobalOriginView();

        private final GpsGlobalOriginView v49 = new GpsGlobalOriginView();

        private final ParamMapRcView v50 = new ParamMapRcView();

        private final MissionRequestIntView v51 = new MissionRequestIntView();

        private final SafetySetAllowedAreaView v54 = new SafetySetAllowedAreaView();

        private final SafetyAllowedAreaView v55 = new SafetyAllowedAreaView();

        private final AttitudeQuaternionCovView v61 = new AttitudeQuaternionCovView();

        private final NavControllerOutputView v62 = new NavControllerOutputView();

        private final GlobalPositionIntCovView v63 = new GlobalPositionIntCovView();

        private final LocalPositionNedCovView v64 = new LocalPositionNedCovView();

        private final RcChannelsView v65 = new RcChannelsView();

        private final RequestDataStreamView v66 = new RequestDataStreamView();

        private final DataStreamView v67 = new DataStreamView();

        private final ManualControlView v69 = new ManualControlView();

        private final RcChannelsOverrideView v70 = new RcChannelsOverrideView();

        private final MissionItemIntView v73 = new MissionItemIntView();

        private final VfrHudView v74 = new VfrHudView();

        private final CommandIntView v75 = new CommandIntView();

        private final CommandLongView v76 = new CommandLongView();

        private final CommandAckView v77 = new CommandAckView();

        private final CommandCancelView v80 = new CommandCancelView();

        private final ManualSetpointView v81 = new ManualSetpointView();

        private final SetAttitudeTargetView v82 = new SetAttitudeTargetView();

        private final AttitudeTargetView v83 = new AttitudeTargetView();

        private final SetPositionTargetLocalNedView v84 = new SetPositionTargetLocalNedView();

        private final PositionTargetLocalNedView v85 = new PositionTargetLocalNedView();

        private final SetPositionTargetGlobalIntView v86 = new SetPositionTargetGlobalIntView();

        private final PositionTargetGlobalIntView v87 = new PositionTargetGlobalIntView();

        private final LocalPositionNedSystemGlobalOffsetView v89 = new LocalPositionNedSystemGlobalOffsetView();

        private final HilStateView v90 = new HilStateView();

        private final HilControlsView v91 = new HilControlsView();

        private final HilRcInputsRawView v92 = new HilRcInputsRawView();

        private final HilActuatorControlsView v93 = new HilActuatorControlsView();

        private final OpticalFlowView v100 = new OpticalFlowView();

        private final GlobalVisionPositionEstimateView v101 = new GlobalVisionPositionEstimateView();

        private final VisionPositionEstimateView v102 = new VisionPositionEstimateView();

        private final VisionSpeedEstimateView v103 = new VisionSpeedEstimateView();

        private final ViconPositionEstimateView v104 = new ViconPositionEstimateView();

        private final HighresImuView v105 = new HighresImuView();

        private final OpticalFlowRadView v106 = new OpticalFlowRadView();

        private final HilSensorView v107 = new HilSensorView();

        private final SimStateView v108 = new SimStateView();

        private final RadioStatusView v109 = new RadioStatusView();

        private final FileTransferProtocolView v110 = new FileTransferProtocolView();

        private final TimesyncView v111 = new TimesyncView();

        private final CameraTriggerView v112 = new CameraTriggerView();

        private final HilGpsView v113 = new HilGpsView();

        private final HilOpticalFlowView v114 = new HilOpticalFlowView();

        private final HilStateQuaternionView v115 = new HilStateQuaternionView();

        private final ScaledImu2View v116 = new ScaledImu2View();

        private final LogRequestListView v117 = new LogRequestListView();

        private final LogEntryView v118 = new LogEntryView();

        private final LogRequestDataView v119 = new LogRequestDataView();

        private final LogDataView v120 = new LogDataView();

        private final LogEraseView v121 = new LogEraseView();

        private final LogRequestEndView v122 = new LogRequestEndView();

        private final GpsInjectDataView v123 = new GpsInjectDataView();

        private final Gps2RawView v124 = new Gps2RawView();

        private final PowerStatusView v125 = new PowerStatusView();

        private final SerialControlView v126 = new SerialControlView();

        private final GpsRtkView v127 = new GpsRtkView();

        private final Gps2RtkView v128 = new Gps2RtkView();

        private final ScaledImu3View v129 = new ScaledImu3View();

        private final DataTransmissionHandshakeView v130 = new DataTransmissionHandshakeView();

        private final EncapsulatedDataView v131 = new EncapsulatedDataView();

        private final DistanceSensorView v132 = new DistanceSensorView();

        private final TerrainRequestView v133 = new TerrainRequestView();

        private final TerrainDataView v134 = new TerrainDataView();

        private final TerrainCheckView v135 = new TerrainCheckView();

        private final TerrainReportView v136 = new TerrainReportView();

        private final ScaledPressure2View v137 = new ScaledPressure2View();

        private final AttPosMocapView v138 = new AttPosMocapView();

        private final SetActuatorControlTargetView v139 = new SetActuatorControlTargetView();

        private final ActuatorControlTargetView v140 = new ActuatorControlTargetView();

        private final AltitudeView v141 = new AltitudeView();

        private final ResourceRequestView v142 = new ResourceRequestView();

        private final ScaledPressure3View v143 = new ScaledPressure3View();

        private final FollowTargetView v144 = new FollowTargetView();

        private final ControlSystemStateView v146 = new ControlSystemStateView();

        private final BatteryStatusView v147 = new BatteryStatusView();

        private final LandingTargetView v149 = new LandingTargetView();

        private final FenceStatusView v162 = new FenceStatusView();

        private final MagCalReportView v192 = new MagCalReportView();

        private final EfiStatusView v225 = new EfiStatusView();

        private final EstimatorStatusView v230 = new EstimatorStatusView();

        private final WindCovView v231 = new WindCovView();

        private final GpsInputView v232 = new GpsInputView();

        private final GpsRtcmDataView v233 = new GpsRtcmDataView();

        private final HighLatencyView v234 = new HighLatencyView();

        private final HighLatency2View v235 = new HighLatency2View();

        private final VibrationView v241 = new VibrationView();

        private final HomePositionView v242 = new HomePositionView();

        private final SetHomePositionView v243 = new SetHomePositionView();

        private final MessageIntervalView v244 = new MessageIntervalView();

        private final ExtendedSysStateView v245 = new ExtendedSysStateView();

        private final AdsbVehicleView v246 = new AdsbVehicleView();

        private final CollisionView v247 = new CollisionView();

        private final V2ExtensionView v248 = new V2ExtensionView();

        private final MemoryVectView v249 = new MemoryVectView();

        private final DebugVectView v250 = new DebugVectView();

        private final NamedValueFloatView v251 = new NamedValueFloatView();

        private final NamedValueIntView v252 = new NamedValueIntView();

        private final StatustextView v253 = new StatustextView();

        private final DebugView v254 = new DebugView();

        private final SetupSigningView v256 = new SetupSigningView();

        private final ButtonChangeView v257 = new ButtonChangeView();

        private final PlayTuneView v258 = new PlayTuneView();

        private final CameraInformationView v259 = new CameraInformationView();

        private final CameraSettingsView v260 = new CameraSettingsView();

        private final StorageInformationView v261 = new StorageInformationView();

        private final CameraCaptureStatusView v262 = new CameraCaptureStatusView();

        private final CameraImageCapturedView v263 = new CameraImageCapturedView();

        private final FlightInformationView v264 = new FlightInformationView();

        private final MountOrientationView v265 = new MountOrientationView();

        private final LoggingDataView v266 = new LoggingDataView();

        private final LoggingDataAckedView v267 = new LoggingDataAckedView();

        private final LoggingAckView v268 = new LoggingAckView();

        private final VideoStreamInformationView v269 = new VideoStreamInformationView();

        private final VideoStreamStatusView v270 = new VideoStreamStatusView();

        private final CameraFovStatusView v271 = new CameraFovStatusView();

        private final CameraTrackingImageStatusView v275 = new CameraTrackingImageStatusView();

        private final CameraTrackingGeoStatusView v276 = new CameraTrackingGeoStatusView();

        private final CameraThermalRangeView v277 = new CameraThermalRangeView();

        private final GimbalManagerInformationView v280 = new GimbalManagerInformationView();

        private final GimbalManagerStatusView v281 = new GimbalManagerStatusView();

        private final GimbalManagerSetAttitudeView v282 = new GimbalManagerSetAttitudeView();

        private final GimbalDeviceInformationView v283 = new GimbalDeviceInformationView();

        private final GimbalDeviceSetAttitudeView v284 = new GimbalDeviceSetAttitudeView();

        private final GimbalDeviceAttitudeStatusView v285 = new GimbalDeviceAttitudeStatusView();

        private final AutopilotStateForGimbalDeviceView v286 = new AutopilotStateForGimbalDeviceView();

        private final GimbalManagerSetPitchyawView v287 = new GimbalManagerSetPitchyawView();

        private final GimbalManagerSetManualControlView v288 = new GimbalManagerSetManualControlView();

        private final EscInfoView v290 = new EscInfoView();

        private final EscStatusView v291 = new EscStatusView();

        private final AirspeedView v295 = new AirspeedView();

        private final WifiConfigApView v299 = new WifiConfigApView();

        private final ProtocolVersionView v300 = new ProtocolVersionView();

        private final AisVesselView v301 = new AisVesselView();

        private final UavcanNodeStatusView v310 = new UavcanNodeStatusView();

        private final UavcanNodeInfoView v311 = new UavcanNodeInfoView();

        private final ParamExtRequestReadView v320 = new ParamExtRequestReadView();

        private final ParamExtRequestListView v321 = new ParamExtRequestListView();

        private final ParamExtValueView v322 = new ParamExtValueView();

        private final ParamExtSetView v323 = new ParamExtSetView();

        private final ParamExtAckView v324 = new ParamExtAckView();

        private final ObstacleDistanceView v330 = new ObstacleDistanceView();

        private final OdometryView v331 = new OdometryView();

        private final TrajectoryRepresentationWaypointsView v332 = new TrajectoryRepresentationWaypointsView();

        private final TrajectoryRepresentationBezierView v333 = new TrajectoryRepresentationBezierView();

        private final CellularStatusView v334 = new CellularStatusView();

        private final IsbdLinkStatusView v335 = new IsbdLinkStatusView();

        private final CellularConfigView v336 = new CellularConfigView();

        private final RawRpmView v339 = new RawRpmView();

        private final UtmGlobalPositionView v340 = new UtmGlobalPositionView();

        private final ParamErrorView v345 = new ParamErrorView();

        private final DebugFloatArrayView v350 = new DebugFloatArrayView();

        private final OrbitExecutionStatusView v360 = new OrbitExecutionStatusView();

        private final SmartBatteryInfoView v370 = new SmartBatteryInfoView();

        private final FigureEightExecutionStatusView v361 = new FigureEightExecutionStatusView();

        private final FuelStatusView v371 = new FuelStatusView();

        private final BatteryInfoView v372 = new BatteryInfoView();

        private final GeneratorStatusView v373 = new GeneratorStatusView();

        private final ActuatorOutputStatusView v375 = new ActuatorOutputStatusView();

        private final RelayStatusView v376 = new RelayStatusView();

        private final TimeEstimateToTargetView v380 = new TimeEstimateToTargetView();

        private final TunnelView v385 = new TunnelView();

        private final CanFrameView v386 = new CanFrameView();

        private final OnboardComputerStatusView v390 = new OnboardComputerStatusView();

        private final ComponentInformationView v395 = new ComponentInformationView();

        private final ComponentInformationBasicView v396 = new ComponentInformationBasicView();

        private final ComponentMetadataView v397 = new ComponentMetadataView();

        private final PlayTuneV2View v400 = new PlayTuneV2View();

        private final SupportedTunesView v401 = new SupportedTunesView();

        private final EventView v410 = new EventView();

        private final CurrentEventSequenceView v411 = new CurrentEventSequenceView();

        private final RequestEventView v412 = new RequestEventView();

        private final ResponseEventErrorView v413 = new ResponseEventErrorView();

        private final AvailableModesView v435 = new AvailableModesView();

        private final CurrentModeView v436 = new CurrentModeView();

        private final AvailableModesMonitorView v437 = new AvailableModesMonitorView();

        private final IlluminatorStatusView v440 = new IlluminatorStatusView();

        private final CanfdFrameView v387 = new CanfdFrameView();

        private final CanFilterModifyView v388 = new CanFilterModifyView();

        private final WheelDistanceView v9000 = new WheelDistanceView();

        private final WinchStatusView v9005 = new WinchStatusView();

        private final OpenDroneIdBasicIdView v12900 = new OpenDroneIdBasicIdView();

        private final OpenDroneIdLocationView v12901 = new OpenDroneIdLocationView();

        private final OpenDroneIdAuthenticationView v12902 = new OpenDroneIdAuthenticationView();

        private final OpenDroneIdSelfIdView v12903 = new OpenDroneIdSelfIdView();

        private final OpenDroneIdSystemView v12904 = new OpenDroneIdSystemView();

        private final OpenDroneIdOperatorIdView v12905 = new OpenDroneIdOperatorIdView();

        private final OpenDroneIdMessagePackView v12915 = new OpenDroneIdMessagePackView();

        private final OpenDroneIdArmStatusView v12918 = new OpenDroneIdArmStatusView();

        private final OpenDroneIdSystemUpdateView v12919 = new OpenDroneIdSystemUpdateView();

        private final HygrometerSensorView v12920 = new HygrometerSensorView();
    }
}
