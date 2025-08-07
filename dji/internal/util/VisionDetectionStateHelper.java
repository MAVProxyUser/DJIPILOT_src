package dji.internal.util;

import dji.common.flightcontroller.ObstacleDetectionSector;
import dji.common.flightcontroller.ObstacleDetectionSectorWarning;
import dji.common.flightcontroller.VisionControlState;
import dji.common.flightcontroller.VisionDetectionState.Callback;
import dji.common.flightcontroller.VisionSensorPosition;
import dji.common.flightcontroller.VisionSystemWarning;
import dji.common.flightcontroller.flightassistant.SmartCaptureState;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance.SensorType;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushFunctionList;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus;

public class VisionDetectionStateHelper {
    private static VisionSensorPosition convertSensorPositionFromProtocolToSDK(SensorType dataEyeGetPushFrontAvoidance$SensorType0) {
    }

    private static int getAvoidAlertLevel(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0, VisionSensorPosition visionSensorPosition0) {
        switch(dji.internal.util.VisionDetectionStateHelper.1.$SwitchMap$dji$common$flightcontroller$VisionSensorPosition[visionSensorPosition0.ordinal()]) {
            case 1: {
                return dataEyeGetPushAvoidanceParam0.getAvoidRightAlertLevel();
            }
            case 2: {
                return dataEyeGetPushAvoidanceParam0.getAvoidLeftAlertLevel();
            }
            case 3: {
                return dataEyeGetPushAvoidanceParam0.getAvoidBehindAlertLevel();
            }
            case 4: {
                return dataEyeGetPushAvoidanceParam0.getAvoidFrontAlertLevel();
            }
            default: {
                return VisionSystemWarning.UNKNOWN.value();
            }
        }
    }

    private static ObstacleDetectionSectorWarning getSectorWarningLevel(int v) {
    }

    public static SmartCaptureState getSmartCaptureState() {
    }

    public static VisionControlState getVisionControlState() {
    }

    private static ObstacleDetectionSector[] getVisionSectorState(int[] arr_v) {
        if(arr_v != null && arr_v.length != 0 && arr_v.length <= 15) {
            ObstacleDetectionSector[] arr_obstacleDetectionSector = new ObstacleDetectionSector[arr_v.length];
            for(int v = 0; v < arr_v.length; ++v) {
                arr_obstacleDetectionSector[v] = new ObstacleDetectionSector(VisionDetectionStateHelper.getSectorWarningLevel(arr_v[v]), ((float)arr_v[v]) / 100.0f);
            }
            return arr_obstacleDetectionSector;
        }
        return null;
    }

    private static boolean isDisabled(VisionSensorPosition visionSensorPosition0) {
        DataEyeGetPushFunctionList dataEyeGetPushFunctionList0 = DataEyeGetPushFunctionList.getInstance();
        switch(dji.internal.util.VisionDetectionStateHelper.1.$SwitchMap$dji$common$flightcontroller$VisionSensorPosition[visionSensorPosition0.ordinal()]) {
            case 1: {
                return dataEyeGetPushFunctionList0.isRightDisable();
            }
            case 2: {
                return dataEyeGetPushFunctionList0.isLeftDisable();
            }
            case 3: {
                return dataEyeGetPushFunctionList0.isBackDisable();
            }
            case 4: {
                return dataEyeGetPushFunctionList0.isFrontDisable();
            }
            default: {
                return false;
            }
        }
    }

    private static boolean isDistanceDataValid(VisionSensorPosition visionSensorPosition0, int[] arr_v) {
    }

    private static boolean isPushAvoidanceValid(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0) {
    }

    private static boolean isRectDimissionValid(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
        return dataEyeGetPushTrackStatus0.getCenterX() == 0.0f && dataEyeGetPushTrackStatus0.getCenterY() == 0.0f && dataEyeGetPushTrackStatus0.getWidth() == 0.0f ? dataEyeGetPushTrackStatus0.getHeight() != 0.0f : true;
    }

    public static void parseInformationFromDetectionPushedData(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0, DataEyeGetPushFrontAvoidance dataEyeGetPushFrontAvoidance0, Callback visionDetectionState$Callback0) {
    }

    class dji.internal.util.VisionDetectionStateHelper.1 {
        static final int[] $SwitchMap$dji$common$flightcontroller$VisionSensorPosition;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataEyeGetPushFrontAvoidance$SensorType;

        static {
        }
    }

}

