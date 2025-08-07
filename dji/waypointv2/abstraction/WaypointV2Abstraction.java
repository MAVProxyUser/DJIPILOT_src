package dji.waypointv2.abstraction;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.Action.ActionState;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionActuatorType;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionIntervalType;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionTriggerType;
import dji.common.mission.waypointv2.Action.ActionTypes.AircraftControlType;
import dji.common.mission.waypointv2.Action.ActionTypes.AssociatedTimingType;
import dji.common.mission.waypointv2.Action.ActionTypes.CameraCustomNameType;
import dji.common.mission.waypointv2.Action.ActionTypes.CameraOperationType;
import dji.common.mission.waypointv2.Action.ActionTypes.GimbalOperationType;
import dji.common.mission.waypointv2.Action.ActionTypes.NavigationType;
import dji.common.mission.waypointv2.Action.InterruptRecoverActionType;
import dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam;
import dji.common.mission.waypointv2.Action.WaypointActuator;
import dji.common.mission.waypointv2.Action.WaypointAircraftControlParam;
import dji.common.mission.waypointv2.Action.WaypointAircraftControlRotateYawParam;
import dji.common.mission.waypointv2.Action.WaypointAircraftControlStartStopFlyParam;
import dji.common.mission.waypointv2.Action.WaypointCameraActuatorParam;
import dji.common.mission.waypointv2.Action.WaypointCameraCustomNameParam;
import dji.common.mission.waypointv2.Action.WaypointCameraFocusParam;
import dji.common.mission.waypointv2.Action.WaypointCameraZoomParam;
import dji.common.mission.waypointv2.Action.WaypointComplexReachPointTriggerParam;
import dji.common.mission.waypointv2.Action.WaypointGimbalActuatorParam;
import dji.common.mission.waypointv2.Action.WaypointIntervalTriggerParam;
import dji.common.mission.waypointv2.Action.WaypointNavigationActionParam;
import dji.common.mission.waypointv2.Action.WaypointPayloadOperationActuatorParam;
import dji.common.mission.waypointv2.Action.WaypointPayloadOperationParam;
import dji.common.mission.waypointv2.Action.WaypointReachPointTriggerParam;
import dji.common.mission.waypointv2.Action.WaypointTrajectoryTriggerParam;
import dji.common.mission.waypointv2.Action.WaypointTrigger;
import dji.common.mission.waypointv2.Action.WaypointV2Action;
import dji.common.mission.waypointv2.Action.WaypointV2AssociateTriggerParam;
import dji.common.mission.waypointv2.WaypointV2;
import dji.common.mission.waypointv2.WaypointV2Mission.Builder;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionExecuteState;
import dji.common.mission.waypointv2.WaypointV2MissionState;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionFinishedAction;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionGotoWaypointMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2HeadingMode;
import dji.common.mission.waypointv2.WaypointV2SuspendType;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayEvent;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayOperationData;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayState;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayTeachMode;
import dji.common.model.LocationCoordinate2D;
import dji.log.DJILog;
import dji.sdk.mission.waypoint.WaypointV2ActionListener;
import dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener;
import dji.sdk.mission.waypoint.WaypointV2TrajectoryReplayStateListener;
import dji.sdksharedlib.extension.CacheHelper;
import dji.waypointv2.common.waypointv2.AbstractionEvent;
import dji.waypointv2.common.waypointv2.AbstractionState;
import dji.waypointv2.common.waypointv2.ActionStateChangeInformation;
import dji.waypointv2.common.waypointv2.ActuatorAircraftControlRotateYawParam;
import dji.waypointv2.common.waypointv2.ActuatorAircraftControlStartStopFlyParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraCustomNameParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraFocusParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraShootPhotoParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraStartRecordVideoParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraStopRecordVideoParam;
import dji.waypointv2.common.waypointv2.ActuatorCameraZoomLengthParam;
import dji.waypointv2.common.waypointv2.ActuatorNavigationAccurateShootPhotoOperatingParam;
import dji.waypointv2.common.waypointv2.ActuatorPayloadControlOperatingParam;
import dji.waypointv2.common.waypointv2.AircraftControlActionType;
import dji.waypointv2.common.waypointv2.AssociateType;
import dji.waypointv2.common.waypointv2.CameraActionType;
import dji.waypointv2.common.waypointv2.CameraCustomNameCmdType;
import dji.waypointv2.common.waypointv2.ExecuteState;
import dji.waypointv2.common.waypointv2.GimbalActionType;
import dji.waypointv2.common.waypointv2.IntervalType;
import dji.waypointv2.common.waypointv2.LocationCoordinate;
import dji.waypointv2.common.waypointv2.WaypointActionActuator;
import dji.waypointv2.common.waypointv2.WaypointActionActuatorType;
import dji.waypointv2.common.waypointv2.WaypointActionAssociateTriggerParam;
import dji.waypointv2.common.waypointv2.WaypointActionConfig;
import dji.waypointv2.common.waypointv2.WaypointActionOperatorAircraftControl;
import dji.waypointv2.common.waypointv2.WaypointActionOperatorCamera;
import dji.waypointv2.common.waypointv2.WaypointActionOperatorGimbal;
import dji.waypointv2.common.waypointv2.WaypointActionOperatorNavigation;
import dji.waypointv2.common.waypointv2.WaypointActionOperatorPayload;
import dji.waypointv2.common.waypointv2.WaypointActionReachPointsTriggerParam;
import dji.waypointv2.common.waypointv2.WaypointActionSimpleIntervalParam;
import dji.waypointv2.common.waypointv2.WaypointActionSimpleReachPointParam;
import dji.waypointv2.common.waypointv2.WaypointActionTrajectoryTriggerParam;
import dji.waypointv2.common.waypointv2.WaypointActionTrigger;
import dji.waypointv2.common.waypointv2.WaypointActionTriggerType;
import dji.waypointv2.common.waypointv2.WaypointExecuteData;
import dji.waypointv2.common.waypointv2.WaypointItem;
import dji.waypointv2.common.waypointv2.WaypointMission;
import dji.waypointv2.common.waypointv2.WaypointMissionFinishedAction;
import dji.waypointv2.common.waypointv2.WaypointMissionGotoWaypointMode;
import dji.waypointv2.common.waypointv2.WaypointMissionRCLostConnection;
import dji.waypointv2.common.waypointv2.WaypointStateChangeInformation;
import dji.waypointv2.common.waypointv2.WaypointType;
import dji.waypointv2.common.waypointv2.WaypointYawMode;
import dji.waypointv2.natives.WaypointV2Core;
import dji.waypointv2.natives.data.DataProvider;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallback;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWith;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWithTwoParam;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

public class WaypointV2Abstraction extends WaypointBaseAbstraction {
    static class internalWaypointMissionBuilder extends Builder {
        public internalWaypointMissionBuilder Wc(int v) {
        }
    }

    private static String TAG;
    private static List mActionStateListeners;
    private static List mTrajectoryReplayStateListeners;
    private static List missionStateListeners;
    private WaypointV2SuspendType suspendType;

    static {
    }

    static List access$000() {
    }

    static WaypointV2Mission access$100(WaypointMission waypointMission0) {
        return WaypointV2Abstraction.convertFromJNIV2WaypointMission(waypointMission0);
    }

    static List access$200(WaypointV2Abstraction waypointV2Abstraction0, Byte[][] arr2_byte) throws IOException {
    }

    static WaypointV2SuspendType access$302(WaypointV2Abstraction waypointV2Abstraction0, WaypointV2SuspendType waypointV2SuspendType0) {
    }

    static String access$400() {
    }

    public void addActionListener(WaypointV2ActionListener waypointV2ActionListener0) {
        if(!WaypointV2Abstraction.mActionStateListeners.contains(waypointV2ActionListener0)) {
            WaypointV2Abstraction.mActionStateListeners.add(waypointV2ActionListener0);
        }
    }

    public void addNewActionUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode trajectoryReplayTeachMode0, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void addNewWaypointUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode trajectoryReplayTeachMode0, CommonCallback nativeCallbackUtils$CommonCallback0) {
        int v = trajectoryReplayTeachMode0.getCameraIndex();
        int v1 = trajectoryReplayTeachMode0.getSubCameraIndex();
        int v2 = trajectoryReplayTeachMode0.getType().getValue();
        WaypointV2Core.addNewWaypointUnderTrajectoryReplayTeachMode(DataProvider.sCurDeviceId, v, v1, v2, nativeCallbackUtils$CommonCallback0);
    }

    public void addTrajectoryReplayStateListener(WaypointV2TrajectoryReplayStateListener waypointV2TrajectoryReplayStateListener0) {
    }

    public void addWaypointListener(WaypointV2MissionOperatorListener waypointV2MissionOperatorListener0) {
    }

    public void cancelTrajectoryReplayTeachMode(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void cancelUploadingMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void cancelV2UploadAction(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    private static WaypointV2MissionState convertFromAbstractionState(AbstractionState abstractionState0) {
    }

    private static WaypointActionActuator convertFromActionActuator(WaypointActuator waypointActuator0) {
    }

    private static WaypointActionTrigger convertFromActionTrigger(WaypointTrigger waypointTrigger0) {
    }

    private static WaypointActionActuatorType convertFromActuatorType(ActionActuatorType actionTypes$ActionActuatorType0) {
    }

    private static ActuatorAircraftControlStartStopFlyParam convertFromAircraftControl(WaypointAircraftControlStartStopFlyParam waypointAircraftControlStartStopFlyParam0) {
        return waypointAircraftControlStartStopFlyParam0 == null ? null : new dji.waypointv2.common.waypointv2.ActuatorAircraftControlStartStopFlyParam.Builder().ez(Boolean.valueOf(waypointAircraftControlStartStopFlyParam0.isStartFly())).egG();
    }

    private static WaypointActionOperatorAircraftControl convertFromAircraftControl(WaypointAircraftControlParam waypointAircraftControlParam0) {
    }

    private static AircraftControlActionType convertFromAircraftControlType(AircraftControlType actionTypes$AircraftControlType0) {
    }

    private static WaypointActionAssociateTriggerParam convertFromAssociateTrigger(WaypointV2AssociateTriggerParam waypointV2AssociateTriggerParam0) {
    }

    private static AssociateType convertFromAssociateType(AssociatedTimingType actionTypes$AssociatedTimingType0) {
    }

    private static WaypointActionOperatorCamera convertFromCameraActuator(WaypointCameraActuatorParam waypointCameraActuatorParam0) {
        if(waypointCameraActuatorParam0 == null) {
            return null;
        }
        dji.waypointv2.common.waypointv2.WaypointActionOperatorCamera.Builder waypointActionOperatorCamera$Builder0 = new dji.waypointv2.common.waypointv2.WaypointActionOperatorCamera.Builder();
        waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Abstraction.convertFromCameraOperationType(waypointCameraActuatorParam0.getCameraOperationType()));
        switch(dji.waypointv2.abstraction.WaypointV2Abstraction.6.fVi[waypointCameraActuatorParam0.getCameraOperationType().ordinal()]) {
            case 1: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ActuatorCameraShootPhotoParam(waypointCameraActuatorParam0.getRetryTimes()));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            case 2: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ActuatorCameraStartRecordVideoParam(waypointCameraActuatorParam0.getRetryTimes()));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            case 3: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ActuatorCameraStopRecordVideoParam(waypointCameraActuatorParam0.getRetryTimes()));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            case 4: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Abstraction.convertFromCameraFocusParam(waypointCameraActuatorParam0));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            case 5: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Abstraction.convertFromCameraZoom(waypointCameraActuatorParam0));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            case 6: {
                waypointActionOperatorCamera$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Abstraction.convertFromCameraCustomName(waypointCameraActuatorParam0));
                return waypointActionOperatorCamera$Builder0.eha();
            }
            default: {
                return waypointActionOperatorCamera$Builder0.eha();
            }
        }
    }

    private static ActuatorCameraCustomNameParam convertFromCameraCustomName(WaypointCameraActuatorParam waypointCameraActuatorParam0) {
    }

    private static CameraCustomNameCmdType convertFromCameraCustomNameType(CameraCustomNameType actionTypes$CameraCustomNameType0) {
    }

    private static ActuatorCameraFocusParam convertFromCameraFocusParam(WaypointCameraActuatorParam waypointCameraActuatorParam0) {
    }

    private static CameraActionType convertFromCameraOperationType(CameraOperationType actionTypes$CameraOperationType0) {
    }

    private static ActuatorCameraZoomLengthParam convertFromCameraZoom(WaypointCameraActuatorParam waypointCameraActuatorParam0) {
    }

    private static WaypointActionOperatorGimbal convertFromGimbalActuator(WaypointGimbalActuatorParam waypointGimbalActuatorParam0) {
    }

    private static GimbalActionType convertFromGimbalOperationType(GimbalOperationType actionTypes$GimbalOperationType0) {
    }

    private static WaypointMissionGotoWaypointMode convertFromGotoWaypointMode(MissionGotoWaypointMode waypointV2MissionTypes$MissionGotoWaypointMode0) {
    }

    private static IntervalType convertFromIntervalType(ActionIntervalType actionTypes$ActionIntervalType0) {
    }

    private static WaypointActuator convertFromJNIActionActuator(WaypointActionActuator waypointActionActuator0) {
        if(waypointActionActuator0 == null) {
            return null;
        }
        int v = 0;
        dji.common.mission.waypointv2.Action.WaypointActuator.Builder waypointActuator$Builder0 = new dji.common.mission.waypointv2.Action.WaypointActuator.Builder().setActuatorType(WaypointV2Abstraction.convertFromJNIActuatorType(waypointActionActuator0.actuator_type)).setAircraftControlActuatorParam(WaypointV2Abstraction.convertFromJNIAircraftControl(waypointActionActuator0.aircraft_control_operator)).setCameraActuatorParam(WaypointV2Abstraction.convertFromJNICameraActuator(waypointActionActuator0.camera_operator)).setGimbalActuatorParam(WaypointV2Abstraction.convertFromJNIGimbalActuator(waypointActionActuator0.gimbal_operator)).setPayloadActuatorParam(WaypointV2Abstraction.convertFromJNIPayload(waypointActionActuator0.payload_control_operator)).setActuatorIndex((waypointActionActuator0.actuator_index == null ? 0 : ((int)waypointActionActuator0.actuator_index))).setNavigationActionParam(WaypointV2Abstraction.convertFromJNINavigationActuator(waypointActionActuator0.navigation_operator));
        if(waypointActionActuator0.sub_actuator_index != null) {
            v = (int)waypointActionActuator0.sub_actuator_index;
        }
        return waypointActuator$Builder0.setSubActuatorIndex(v).build();
    }

    private static ActionState convertFromJNIActionState(dji.waypointv2.common.waypointv2.ActionState actionState0) {
    }

    private static WaypointTrigger convertFromJNIActionTrigger(WaypointActionTrigger waypointActionTrigger0) {
    }

    private static ActionActuatorType convertFromJNIActuatorType(WaypointActionActuatorType waypointActionActuatorType0) {
        return waypointActionActuatorType0 == null ? ActionActuatorType.UNKNOWN : ActionActuatorType.find(waypointActionActuatorType0.getValue());
    }

    private static WaypointAircraftControlParam convertFromJNIAircraftControl(WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0) {
    }

    private static WaypointAircraftControlStartStopFlyParam convertFromJNIAircraftControl(ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) {
    }

    private static AircraftControlType convertFromJNIAircraftControlType(AircraftControlActionType aircraftControlActionType0) {
    }

    private static WaypointV2AssociateTriggerParam convertFromJNIAssociateTrigger(WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0) {
    }

    private static AssociatedTimingType convertFromJNIAssociateType(AssociateType associateType0) {
    }

    private static WaypointCameraActuatorParam convertFromJNICameraActuator(WaypointActionOperatorCamera waypointActionOperatorCamera0) {
        if(waypointActionOperatorCamera0 == null) {
            return null;
        }
        dji.common.mission.waypointv2.Action.WaypointCameraActuatorParam.Builder waypointCameraActuatorParam$Builder0 = new dji.common.mission.waypointv2.Action.WaypointCameraActuatorParam.Builder();
        waypointCameraActuatorParam$Builder0.setCameraOperationType(WaypointV2Abstraction.convertFromJNICameraOperationType(waypointActionOperatorCamera0.action_type)).setFocusParam(WaypointV2Abstraction.convertFromJNICameraFocusParam(waypointActionOperatorCamera0.focus_param)).setZoomParam(WaypointV2Abstraction.convertFromJNICameraZoom(waypointActionOperatorCamera0.zoom_length_param)).setCustomNameParam(WaypointV2Abstraction.convertFromJNICameraCustomName(waypointActionOperatorCamera0.custom_name_param));
        if(waypointActionOperatorCamera0.action_type != null) {
            int v = 0;
            switch(dji.waypointv2.abstraction.WaypointV2Abstraction.6.nhc[waypointActionOperatorCamera0.action_type.ordinal()]) {
                case 1: {
                    if(waypointActionOperatorCamera0.shootphoto_param != null) {
                        v = CacheHelper.toInt(waypointActionOperatorCamera0.shootphoto_param.retry_times);
                    }
                    break;
                }
                case 2: {
                    if(waypointActionOperatorCamera0.start_record_video_param != null) {
                        v = CacheHelper.toInt(waypointActionOperatorCamera0.start_record_video_param.retry_times);
                    }
                    break;
                }
                case 3: {
                    if(waypointActionOperatorCamera0.stop_record_video_param != null) {
                        v = CacheHelper.toInt(waypointActionOperatorCamera0.stop_record_video_param.retry_times);
                    }
                    break;
                }
                case 4: {
                    if(waypointActionOperatorCamera0.focus_param != null) {
                        v = CacheHelper.toInt(waypointActionOperatorCamera0.focus_param.retry_times);
                    }
                    break;
                }
                case 5: {
                    if(waypointActionOperatorCamera0.zoom_length_param != null) {
                        v = CacheHelper.toInt(waypointActionOperatorCamera0.zoom_length_param.retry_times);
                    }
                }
            }
            waypointCameraActuatorParam$Builder0.setRetryTime(v);
        }
        return waypointCameraActuatorParam$Builder0.build();
    }

    private static WaypointCameraCustomNameParam convertFromJNICameraCustomName(ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) {
        return actuatorCameraCustomNameParam0 == null ? null : new dji.common.mission.waypointv2.Action.WaypointCameraCustomNameParam.Builder().type(WaypointV2Abstraction.convertFromJNICameraCustomNameType(actuatorCameraCustomNameParam0.cmd_type)).customName(actuatorCameraCustomNameParam0.name).build();
    }

    private static CameraCustomNameType convertFromJNICameraCustomNameType(CameraCustomNameCmdType cameraCustomNameCmdType0) {
        return cameraCustomNameCmdType0 == null ? null : CameraCustomNameType.find(cameraCustomNameCmdType0.getValue());
    }

    private static WaypointCameraFocusParam convertFromJNICameraFocusParam(ActuatorCameraFocusParam actuatorCameraFocusParam0) {
    }

    private static CameraOperationType convertFromJNICameraOperationType(CameraActionType cameraActionType0) {
    }

    private static WaypointCameraZoomParam convertFromJNICameraZoom(ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0) {
        return actuatorCameraZoomLengthParam0 == null ? null : new dji.common.mission.waypointv2.Action.WaypointCameraZoomParam.Builder().setFocalLength(CacheHelper.toInt(Integer.valueOf(CacheHelper.toInt(actuatorCameraZoomLengthParam0.focal_distance)))).build();
    }

    private static WaypointV2MissionExecuteState convertFromJNIExecuteState(ExecuteState executeState0) {
    }

    private static MissionFinishedAction convertFromJNIFinishedAction(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    private static LocationCoordinate2D convertFromJNIGPoiLocation(LocationCoordinate locationCoordinate0) {
    }

    private static WaypointGimbalActuatorParam convertFromJNIGimbalActuator(WaypointActionOperatorGimbal waypointActionOperatorGimbal0) {
    }

    private static GimbalOperationType convertFromJNIGimbalOperationType(GimbalActionType gimbalActionType0) {
    }

    private static MissionGotoWaypointMode convertFromJNIGotoWaypointMode(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
        return waypointMissionGotoWaypointMode0 == null ? MissionGotoWaypointMode.SAFELY : MissionGotoWaypointMode.find(waypointMissionGotoWaypointMode0.getValue());
    }

    private static ActionIntervalType convertFromJNIIntervalType(IntervalType intervalType0) {
        return intervalType0 == null ? ActionIntervalType.UNKNOWN : ActionIntervalType.find(intervalType0.getValue());
    }

    private static WaypointNavigationActionParam convertFromJNINavigationActuator(WaypointActionOperatorNavigation waypointActionOperatorNavigation0) {
        NavigationAccurateShootPhotoOperationParam navigationAccurateShootPhotoOperationParam0 = null;
        if(waypointActionOperatorNavigation0 == null) {
            return null;
        }
        ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0 = waypointActionOperatorNavigation0.accurate_shootphoto_param;
        NavigationType actionTypes$NavigationType0 = waypointActionOperatorNavigation0.action_type == null ? NavigationType.UNKNOWN : NavigationType.find(waypointActionOperatorNavigation0.action_type.getValue());
        if(actuatorNavigationAccurateShootPhotoOperatingParam0 != null) {
            dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0 = new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder().actionID(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.action_id)).retryTimes(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.retry_times));
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.camera_infos != null) {
                navigationAccurateShootPhotoOperationParam$Builder0.cameraStateInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoCameraStateInfo.Builder().AFPosition(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.camera_infos.AF_position)).focalDistance(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.camera_infos.focal_distance)).build());
            }
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.device_infos != null) {
                navigationAccurateShootPhotoOperationParam$Builder0.deviceInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder().cameraType(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.device_infos.camera_type)).gimbalPort(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.device_infos.gimbal_port)).build());
            }
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.file_infos != null) {
                navigationAccurateShootPhotoOperationParam$Builder0.fileInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder().fileName(actuatorNavigationAccurateShootPhotoOperatingParam0.file_infos.file_name).fileNameLength(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.file_infos.file_name_length)).fileSize(CacheHelper.toInt(actuatorNavigationAccurateShootPhotoOperatingParam0.file_infos.file_size)).fileMd5(actuatorNavigationAccurateShootPhotoOperatingParam0.file_infos.file_md5).build());
            }
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.gimbal_infos != null) {
                navigationAccurateShootPhotoOperationParam$Builder0.gimbalStateInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder().pitch(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.gimbal_infos.pitch)).roll(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.gimbal_infos.roll)).yaw(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.gimbal_infos.yaw)).build());
            }
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect != null) {
                dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0 = new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder();
                if(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.position != null) {
                    navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0.positionX(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.position.x)).positionY(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.position.y));
                }
                if(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.size != null) {
                    navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0.width(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.size.width)).height(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.size.height)).angle((actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.angle == null ? 0.0f : ((float)actuatorNavigationAccurateShootPhotoOperatingParam0.target_rect.angle)));
                }
                navigationAccurateShootPhotoOperationParam$Builder0.targetRect(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0.build());
            }
            if(actuatorNavigationAccurateShootPhotoOperatingParam0.image_size != null) {
                navigationAccurateShootPhotoOperationParam$Builder0.imageHeight(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.image_size.height));
                navigationAccurateShootPhotoOperationParam$Builder0.imageWidth(CacheHelper.toFloat(actuatorNavigationAccurateShootPhotoOperatingParam0.image_size.width));
            }
            navigationAccurateShootPhotoOperationParam0 = navigationAccurateShootPhotoOperationParam$Builder0.build();
        }
        return new dji.common.mission.waypointv2.Action.WaypointNavigationActionParam.Builder().param(navigationAccurateShootPhotoOperationParam0).type(actionTypes$NavigationType0).build();
    }

    private static WaypointPayloadOperationParam convertFromJNIOperationParam(ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) {
    }

    private static WaypointPayloadOperationActuatorParam convertFromJNIPayload(WaypointActionOperatorPayload waypointActionOperatorPayload0) {
        if(waypointActionOperatorPayload0 == null) {
            return null;
        }
        dji.common.mission.waypointv2.Action.WaypointPayloadOperationActuatorParam.Builder waypointPayloadOperationActuatorParam$Builder0 = new dji.common.mission.waypointv2.Action.WaypointPayloadOperationActuatorParam.Builder();
        WaypointPayloadOperationParam waypointPayloadOperationParam0 = WaypointV2Abstraction.convertFromJNIOperationParam(waypointActionOperatorPayload0.operating_param);
        waypointPayloadOperationActuatorParam$Builder0.setOperationType(CacheHelper.toInt(Integer.valueOf((waypointActionOperatorPayload0.action_type == null ? 0 : waypointActionOperatorPayload0.action_type.getValue())))).setOperationParam(waypointPayloadOperationParam0);
        return waypointPayloadOperationActuatorParam$Builder0.build();
    }

    private static WaypointComplexReachPointTriggerParam convertFromJNIReachPoint(WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0) {
        if(waypointActionReachPointsTriggerParam0 == null) {
            return null;
        }
        dji.common.mission.waypointv2.Action.WaypointComplexReachPointTriggerParam.Builder waypointComplexReachPointTriggerParam$Builder0 = new dji.common.mission.waypointv2.Action.WaypointComplexReachPointTriggerParam.Builder();
        waypointComplexReachPointTriggerParam$Builder0.setAutoTerminateCount(CacheHelper.toInt(waypointActionReachPointsTriggerParam0.auto_exit_count)).setStartIndex(CacheHelper.toInt(waypointActionReachPointsTriggerParam0.start_index)).setEndIndex(CacheHelper.toInt(waypointActionReachPointsTriggerParam0.end_index)).setIntervalCount(CacheHelper.toInt(waypointActionReachPointsTriggerParam0.interval_count));
        return waypointComplexReachPointTriggerParam$Builder0.build();
    }

    private static WaypointAircraftControlRotateYawParam convertFromJNIRotateAircraftYaw(ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0) {
    }

    private static WaypointIntervalTriggerParam convertFromJNISimpleInterval(WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0) {
    }

    private static WaypointReachPointTriggerParam convertFromJNISimpleReachPoint(WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) {
    }

    private static TrajectoryReplayOperationData convertFromJNITrajectoryOperationData(dji.waypointv2.common.waypointv2.TrajectoryReplayOperationData trajectoryReplayOperationData0) {
    }

    private static WaypointTrajectoryTriggerParam convertFromJNITrajectoryTrigger(WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0) {
    }

    private static ActionTriggerType convertFromJNITriggerType(WaypointActionTriggerType waypointActionTriggerType0) {
    }

    private static TrajectoryReplayStateChangeInformation convertFromJNIV2TrajectoryReplayStateChangeInfo(dji.waypointv2.common.waypointv2.TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) {
        TrajectoryReplayOperationData trajectoryReplayOperationData0 = null;
        if(trajectoryReplayStateChangeInformation0 == null) {
            return null;
        }
        dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation.Builder trajectoryReplayStateChangeInformation$Builder0 = new dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation.Builder();
        try {
            if(trajectoryReplayStateChangeInformation0.data != null) {
                trajectoryReplayOperationData0 = WaypointV2Abstraction.convertFromJNITrajectoryOperationData(((dji.waypointv2.common.waypointv2.TrajectoryReplayOperationData)dji.waypointv2.common.waypointv2.TrajectoryReplayOperationData.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(trajectoryReplayStateChangeInformation0.data)));
            }
            trajectoryReplayStateChangeInformation$Builder0.data(trajectoryReplayOperationData0);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
        if(trajectoryReplayStateChangeInformation0.cur_state != null) {
            trajectoryReplayStateChangeInformation$Builder0.curState(TrajectoryReplayState.fromValue(trajectoryReplayStateChangeInformation0.cur_state.getValue()));
        }
        if(trajectoryReplayStateChangeInformation0.pre_state != null) {
            trajectoryReplayStateChangeInformation$Builder0.preState(TrajectoryReplayState.fromValue(trajectoryReplayStateChangeInformation0.pre_state.getValue()));
        }
        if(trajectoryReplayStateChangeInformation0.event != null) {
            trajectoryReplayStateChangeInformation$Builder0.event(TrajectoryReplayEvent.fromValue(trajectoryReplayStateChangeInformation0.event.getValue()));
        }
        return trajectoryReplayStateChangeInformation$Builder0.build();
    }

    private static WaypointV2Mission convertFromJNIV2WaypointMission(WaypointMission waypointMission0) {
    }

    private static WaypointV2Action convertFromJNIWaypointActionConfig(WaypointActionConfig waypointActionConfig0) {
    }

    private static WaypointV2FlightPathMode convertFromJNIWaypointType(WaypointType waypointType0) {
        return waypointType0 == null ? WaypointV2FlightPathMode.UNKNOWN : WaypointV2FlightPathMode.find(waypointType0.getValue());
    }

    private static WaypointV2 convertFromJNIWaypointV2Item(WaypointItem waypointItem0) {
    }

    private static WaypointV2HeadingMode convertFromJNIWaypointYawMode(WaypointYawMode waypointYawMode0) {
    }

    private static LocationCoordinate convertFromLocation2D(LocationCoordinate2D locationCoordinate2D0, double f) {
    }

    private static WaypointActionOperatorNavigation convertFromNavigationParam(WaypointNavigationActionParam waypointNavigationActionParam0) {
    }

    private static ActuatorPayloadControlOperatingParam convertFromOperationParam(WaypointPayloadOperationParam waypointPayloadOperationParam0) {
    }

    private static WaypointActionOperatorPayload convertFromPayloadParam(WaypointPayloadOperationActuatorParam waypointPayloadOperationActuatorParam0) {
    }

    private static WaypointActionReachPointsTriggerParam convertFromReachPoint(WaypointComplexReachPointTriggerParam waypointComplexReachPointTriggerParam0) {
    }

    private static ActuatorAircraftControlRotateYawParam convertFromRotateAircraftYaw(WaypointAircraftControlRotateYawParam waypointAircraftControlRotateYawParam0) {
    }

    private static WaypointActionSimpleIntervalParam convertFromSimpleInterval(WaypointIntervalTriggerParam waypointIntervalTriggerParam0) {
    }

    private static WaypointActionSimpleReachPointParam convertFromSimpleReachPoint(WaypointReachPointTriggerParam waypointReachPointTriggerParam0) {
    }

    private static WaypointActionTrajectoryTriggerParam convertFromTrajectoryTrigger(WaypointTrajectoryTriggerParam waypointTrajectoryTriggerParam0) {
    }

    private static WaypointActionTriggerType convertFromTriggerType(ActionTriggerType actionTypes$ActionTriggerType0) {
    }

    private static WaypointMissionFinishedAction convertFromWaypointFinishedAction(MissionFinishedAction waypointV2MissionTypes$MissionFinishedAction0) {
    }

    private static WaypointYawMode convertFromWaypointHeadingMode(WaypointV2HeadingMode waypointV2MissionTypes$WaypointV2HeadingMode0) {
    }

    private static WaypointType convertFromWaypointType(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    private static WaypointItem convertFromWaypointV2(WaypointV2 waypointV20) {
    }

    private static WaypointActionConfig convertFromWaypointV2Action(WaypointV2Action waypointV2Action0) {
    }

    private static WaypointMission convertFromWaypointV2Mission(WaypointV2Mission waypointV2Mission0) {
        double f1;
        dji.waypointv2.common.waypointv2.WaypointMission.Builder waypointMission$Builder0 = new dji.waypointv2.common.waypointv2.WaypointMission.Builder();
        LocationCoordinate2D locationCoordinate2D0 = (LocationCoordinate2D)CacheHelper.AH("RTKFusionHomeLocation");
        double f = 0.0;
        if(locationCoordinate2D0 == null) {
            f1 = 0.0;
        }
        else {
            f = locationCoordinate2D0.getLatitude();
            f1 = locationCoordinate2D0.getLongitude();
        }
        float f2 = CacheHelper.toFloat(CacheHelper.AH("RTKFusionTakeOffAltitude"));
        WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0 = WaypointV2Abstraction.convertFromGotoWaypointMode(waypointV2Mission0.getGotoFirstWaypointMode());
        Float float0 = waypointV2Mission0.getMaxFlightSpeed();
        Integer integer0 = (int)waypointV2Mission0.getMissionID();
        Integer integer1 = waypointV2Mission0.getRepeatTimes();
        WaypointMissionRCLostConnection waypointMissionRCLostConnection0 = WaypointMissionRCLostConnection.fromValue(waypointV2Mission0.isExitMissionOnRCSignalLostEnabled() ^ 1);
        waypointMission$Builder0.aO(Integer.valueOf(waypointV2Mission0.getWaypointCount())).j(Float.valueOf(waypointV2Mission0.getAutoFlightSpeed())).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Abstraction.convertFromWaypointFinishedAction(waypointV2Mission0.getFinishedAction())).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionGotoWaypointMode0).i(float0).aN(integer0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LocationCoordinate(f, f1, ((double)f2))).aQ(integer1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionRCLostConnection0).gy(WaypointV2Abstraction.getWaypointItems(waypointV2Mission0.getWaypointList())).aP(Integer.valueOf(2));
        return waypointMission$Builder0.ehn();
    }

    public void downloadActionData(CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.downloadActionData(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallback0);
    }

    public void downloadMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void enterTrajectoryReplayTeachMode(long v, CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.enterTrajectoryReplayTeachMode(DataProvider.sCurDeviceId, v, nativeCallbackUtils$CommonCallback0);
    }

    public void exitTrajectoryReplayTeachMode(CommonCallbackWithTwoParam nativeCallbackUtils$CommonCallbackWithTwoParam0) {
    }

    private void findSuspendType() {

        class dji.waypointv2.abstraction.WaypointV2Abstraction.5 implements CommonCallbackWith {
            final WaypointV2Abstraction ngZ;

            dji.waypointv2.abstraction.WaypointV2Abstraction.5(WaypointV2Abstraction waypointV2Abstraction0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onFailure(int v) {
            }

            public void onSuccess(Integer integer0) {
                if(integer0 == null) {
                    WaypointV2Abstraction.access$302(this.ngZ, WaypointV2SuspendType.UNKNOWN);
                    return;
                }
                WaypointV2Abstraction.access$302(this.ngZ, WaypointV2SuspendType.fromValue(integer0.intValue()));
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private static ActionStateChangeInformation getActionStateChangeInformation(byte[] arr_b) {
    }

    private static double getAltitudeFromJNILocation(LocationCoordinate locationCoordinate0) {
    }

    public void getAutoFlightSpeed(CommonCallbackWith nativeCallbackUtils$CommonCallbackWith0) {
        WaypointV2Core.getCruiseSpeed(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallbackWith0);
    }

    public List getCachedActions() {
        WaypointActionConfig waypointActionConfig1;
        byte[][] arr2_b = WaypointV2Core.getCurrentLoadedActions(DataProvider.sCurDeviceId);
        List list0 = new ArrayList();
        int v = 0;
        while(v < arr2_b.length) {
            WaypointActionConfig waypointActionConfig0 = null;
            try {
                waypointActionConfig1 = (WaypointActionConfig)WaypointActionConfig.ADAPTER.Illlllllllll(arr2_b[v]);
            }
            catch(IOException iOException0) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("decode WaypointV2Action error:");
                stringBuilder0.append(iOException0.getMessage());
                goto label_14;
            }
            waypointActionConfig0 = waypointActionConfig1;
        label_14:
            if(waypointActionConfig0 != null) {
                list0.add(WaypointV2Abstraction.convertFromJNIWaypointActionConfig(waypointActionConfig0));
            }
            ++v;
        }
        return list0;
    }

    public WaypointV2Mission getCachedMission() {
    }

    public ActionState getCurrentActionState() {
        return ActionState.find(WaypointV2Core.getCurrentActionState(DataProvider.sCurDeviceId));
    }

    public WaypointV2MissionState getCurrentState() {
    }

    public int getLoadedActionCount() {
    }

    public void getSuspendType(CommonCallbackWith nativeCallbackUtils$CommonCallbackWith0) {
        WaypointV2Core.getSuspendType(DataProvider.sCurDeviceId, new CommonCallbackWith(nativeCallbackUtils$CommonCallbackWith0) {
            final CommonCallbackWith ngY;
            final WaypointV2Abstraction ngZ;

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onFailure(int v) {
            }

            public void onSuccess(Integer integer0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((Integer)object0));
            }
        });
    }

    public void getTrajectoryReplayTeachMissionAndActions(CommonCallbackWithTwoParam nativeCallbackUtils$CommonCallbackWithTwoParam0) {

        class dji.waypointv2.abstraction.WaypointV2Abstraction.3 implements CommonCallbackWithTwoParam {
            final WaypointV2Abstraction ngZ;
            final CommonCallbackWithTwoParam nha;

            dji.waypointv2.abstraction.WaypointV2Abstraction.3(WaypointV2Abstraction waypointV2Abstraction0, CommonCallbackWithTwoParam nativeCallbackUtils$CommonCallbackWithTwoParam0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Byte[] arr_byte, Byte[][][] arr3_byte) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWithTwoParam
            public void onFailure(int v) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
            }
        }

    }

    private List getV2Actions(Byte[][] arr2_byte) throws IOException {
    }

    private static List getWaypointItems(List list0) {
    }

    private static WaypointStateChangeInformation getWaypointStateChangeInformation(byte[] arr_b) {
    }

    private static List getWaypointV2FromWaypointItems(List list0) {
    }

    public void interruptMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void loadMission(WaypointV2Mission waypointV2Mission0, CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointMission waypointMission0 = WaypointV2Abstraction.convertFromWaypointV2Mission(waypointV2Mission0);
        byte[] arr_b = waypointMission0.encode();
        DJILog.logWriteI(WaypointV2Abstraction.TAG, WaypointV2Abstraction.TAG + " load mission: " + waypointMission0.toString());
        WaypointV2Core.loadV2MissionData(DataProvider.sCurDeviceId, arr_b, nativeCallbackUtils$CommonCallback0);
    }

    public static void onActionDownloadStateChangeCallback(long v, byte[] arr_b) {
    }

    public static void onActionExecutionStateChangeCallback(long v, byte[] arr_b) {
    }

    public static void onActionUploadStateChangeCallback(long v, byte[] arr_b) {
    }

    public static void onTranjectoryReplayStateChangeCallback(long v, byte[] arr_b) {

        final class dji.waypointv2.abstraction.WaypointV2Abstraction.1 implements Runnable {
            final TrajectoryReplayStateChangeInformation ngX;

            dji.waypointv2.abstraction.WaypointV2Abstraction.1(TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void onWaypointDownloadStateChangeCallback(long v, byte[] arr_b) {
    }

    public static void onWaypointExecutionStateChangeCallback(long v, byte[] arr_b) {
    }

    public static void onWaypointSampleStateChangeCallback(long v, byte[] arr_b) {
        WaypointExecuteData waypointExecuteData1;
        if(v != DataProvider.sCurDeviceId) {
            return;
        }
        WaypointStateChangeInformation waypointStateChangeInformation0 = WaypointV2Abstraction.getWaypointStateChangeInformation(arr_b);
        if(waypointStateChangeInformation0 == null) {
            return;
        }
        AbstractionEvent abstractionEvent0 = waypointStateChangeInformation0.event;
        if(abstractionEvent0 == AbstractionEvent.ExecutionStarted) {
            for(Object object0: WaypointV2Abstraction.missionStateListeners) {
                ((WaypointV2MissionOperatorListener)object0).onExecutionStart();
            }
        }
        if(abstractionEvent0 == AbstractionEvent.ExecutionStopped) {
            ByteString byteString0 = waypointStateChangeInformation0.data;
            WaypointExecuteData waypointExecuteData0 = null;
            if(byteString0 != null) {
                try {
                    waypointExecuteData1 = (WaypointExecuteData)WaypointExecuteData.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteString0);
                }
                catch(IOException iOException0) {
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("decode WaypointDownloadData error:");
                    stringBuilder0.append(iOException0.getMessage());
                    goto label_25;
                }
                waypointExecuteData0 = waypointExecuteData1;
            }
        label_25:
            if(waypointExecuteData0 != null) {
                DJIWaypointV2Error.getDJIError(CacheHelper.toInt(waypointExecuteData0.error_code));
            }
            for(Object object1: WaypointV2Abstraction.missionStateListeners) {
                ((WaypointV2MissionOperatorListener)object1).onExecutionStopped();
            }
        }
    }

    public static void onWaypointUploadStateChangeCallback(long v, byte[] arr_b) {
    }

    public void pauseMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void recoverMission(InterruptRecoverActionType interruptRecoverActionType0, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void removeActionListener(WaypointV2ActionListener waypointV2ActionListener0) {
    }

    public void removeLastTrajectoryReplayTeachActions(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void removeLastTrajectoryReplayTeachMissionAndActions(CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.removeLastTrajectoryReplayTeachMissionAndActions(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallback0);
    }

    public void removeTrajectoryReplayStateListener(WaypointV2TrajectoryReplayStateListener waypointV2TrajectoryReplayStateListener0) {
    }

    public void removeWaypointListener(WaypointV2MissionOperatorListener waypointV2MissionOperatorListener0) {
    }

    public void resumeMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void retryUploadMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void setActionMediaFilePath(String s) {
    }

    public void setAutoFlightSpeed(float f, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    private void startListenMissionState() {
        dji.waypointv2.abstraction.WaypointV2Abstraction.4 waypointV2Abstraction$40 = new CommonCallback() {
            final WaypointV2Abstraction ngZ;

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onFailure(int v) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onSuccess() {
            }
        };
        WaypointV2Core.setWaypointUploadStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setWaypointDownloadStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setWaypointExecutionStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setWaypointSampleStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setActionUploadStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setActionDownloadStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setActionExecutionStateChangeCallback(waypointV2Abstraction$40);
        WaypointV2Core.setTrajectoryReplayStateChangeCallback(waypointV2Abstraction$40);
    }

    public void startMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void stopMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.stopMission(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallback0);
    }

    public void uploadMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void uploadWaypointActions(List list0, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    class dji.waypointv2.abstraction.WaypointV2Abstraction.6 {
        static final int[] fVi;
        static final int[] nhb;
        static final int[] nhc;

        static {
        }
    }

}

