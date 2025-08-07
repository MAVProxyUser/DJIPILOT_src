package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataEyeGetPushAdvancedPilotAssistantSystemState;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushDrawState;
import dji.midware.data.model.P3.DataEyeGetPushEasySelfCalibration;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushFaceDetectionTakeOffState;
import dji.midware.data.model.P3.DataEyeGetPushFixedWingState;
import dji.midware.data.model.P3.DataEyeGetPushFlatCheck;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushFunctionList;
import dji.midware.data.model.P3.DataEyeGetPushLog;
import dji.midware.data.model.P3.DataEyeGetPushMultiTargetInfo;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingInformation;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingState;
import dji.midware.data.model.P3.DataEyeGetPushNavigationOSD;
import dji.midware.data.model.P3.DataEyeGetPushOmniAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushPOIExecutionParams;
import dji.midware.data.model.P3.DataEyeGetPushPOITargetInformation;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlNotification;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlState;
import dji.midware.data.model.P3.DataEyeGetPushPanoramaInformation;
import dji.midware.data.model.P3.DataEyeGetPushPerceptionInformation;
import dji.midware.data.model.P3.DataEyeGetPushPointAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushPointLog;
import dji.midware.data.model.P3.DataEyeGetPushPointState;
import dji.midware.data.model.P3.DataEyeGetPushPreciseLandingEnergy;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraShotState;
import dji.midware.data.model.P3.DataEyeGetPushSensorException;
import dji.midware.data.model.P3.DataEyeGetPushStabilizationState;
import dji.midware.data.model.P3.DataEyeGetPushTimeLapseKeyFrame;
import dji.midware.data.model.P3.DataEyeGetPushTimeLapseOverallData;
import dji.midware.data.model.P3.DataEyeGetPushTrackLog;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus;
import dji.midware.data.model.P3.DataEyeGetPushTrajectory;
import dji.midware.data.model.P3.DataEyeGetPushUAVState;
import dji.midware.data.model.P3.DataEyeObjectDetectionPushInfo;
import dji.midware.data.model.P3.DataEyePushSmartTrackStatePush;
import dji.midware.data.model.P3.DataEyePushVisionTip;
import dji.midware.data.model.P3.DataSingleGetPushPointPosValid;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdEYE extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType AppState;
        public static final enum CmdIdType CheckPointPosValid;
        public static final enum CmdIdType CommonCtrl;
        public static final enum CmdIdType CtrlTrackSelect;
        public static final enum CmdIdType DebugCtrlParam;
        public static final enum CmdIdType DrawOperation;
        public static final enum CmdIdType EasySelfCal;
        public static final enum CmdIdType FixedWingCtrl;
        public static final enum CmdIdType GetEyePushLog;
        public static final enum CmdIdType GetHandGestureEnabled;
        public static final enum CmdIdType GetParams;
        public static final enum CmdIdType GetPerceptionGesture;
        public static final enum CmdIdType GetPushAdvancedPilotAssistantSystemState;
        public static final enum CmdIdType GetPushAvoidance;
        public static final enum CmdIdType GetPushDrawState;
        public static final enum CmdIdType GetPushEasySelfCal;
        public static final enum CmdIdType GetPushException;
        public static final enum CmdIdType GetPushFaceDetectionTakeOffState;
        public static final enum CmdIdType GetPushFixWingState;
        public static final enum CmdIdType GetPushFlatCheck;
        public static final enum CmdIdType GetPushFrontAvoidance;
        public static final enum CmdIdType GetPushFunctionList;
        public static final enum CmdIdType GetPushMultiTrackingInformation;
        public static final enum CmdIdType GetPushMultiTrackingState;
        public static final enum CmdIdType GetPushNavigationOSD;
        public static final enum CmdIdType GetPushObjectDetect;
        public static final enum CmdIdType GetPushOmniAvoidance;
        public static final enum CmdIdType GetPushPOIExecutionParams;
        public static final enum CmdIdType GetPushPOITargetInformation;
        public static final enum CmdIdType GetPushPalmControlNotification;
        public static final enum CmdIdType GetPushPalmControlState;
        public static final enum CmdIdType GetPushPanoramaInformation;
        public static final enum CmdIdType GetPushPerceptionInformation;
        public static final enum CmdIdType GetPushPointAvoidance;
        public static final enum CmdIdType GetPushPointLog;
        public static final enum CmdIdType GetPushPointPosValid;
        public static final enum CmdIdType GetPushPointState;
        public static final enum CmdIdType GetPushPreciseLandingEnergy;
        public static final enum CmdIdType GetPushPseudoCameraParams;
        public static final enum CmdIdType GetPushPseudoCameraShotState;
        public static final enum CmdIdType GetPushSensorException;
        public static final enum CmdIdType GetPushStabilizationState;
        public static final enum CmdIdType GetPushTimeLapseKeyFrame;
        public static final enum CmdIdType GetPushTimeLapseOverallData;
        public static final enum CmdIdType GetPushTrackLog;
        public static final enum CmdIdType GetPushTrackStatus;
        public static final enum CmdIdType GetPushTrajectory;
        public static final enum CmdIdType GetPushUAVState;
        public static final enum CmdIdType GetQuickMovieParams;
        public static final enum CmdIdType GetSmartCaptureStatisticsData;
        public static final enum CmdIdType GetTimeLapseKeyFrameInfoByIndex;
        public static final enum CmdIdType MoveTrackSelect;
        public static final enum CmdIdType MultiTargetInfoPush;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PushVisionTips;
        public static final enum CmdIdType SendDrawTrajectory;
        public static final enum CmdIdType SendGPSInfo;
        public static final enum CmdIdType SendTrackingUserLocation;
        public static final enum CmdIdType SetFlyYaw;
        public static final enum CmdIdType SetHandGestureEnabled;
        public static final enum CmdIdType SetNavigationMode;
        public static final enum CmdIdType SetPOIAction;
        public static final enum CmdIdType SetPOIInitialTarget;
        public static final enum CmdIdType SetPOIParams;
        public static final enum CmdIdType SetPOIStartWithGPS;
        public static final enum CmdIdType SetPanoramaEnabled;
        public static final enum CmdIdType SetParam;
        public static final enum CmdIdType SetPerceptionGesture;
        public static final enum CmdIdType SetPointPos;
        public static final enum CmdIdType SetPseudoCameraControlMode;
        public static final enum CmdIdType SetQuickMovieParams;
        public static final enum CmdIdType SetTimeLapseAction;
        public static final enum CmdIdType SetTimeLapseKeyFrame;
        public static final enum CmdIdType SetTimeLapseLoadTask;
        public static final enum CmdIdType SetTimeLapseParams;
        public static final enum CmdIdType SetTimeLapseStart;
        public static final enum CmdIdType SetTimeLapseSubMode;
        public static final enum CmdIdType SetTrackSelect;
        public static final enum CmdIdType SmartTrackStatePush;
        public static final enum CmdIdType SpotlightSelectTarget;
        public static final enum CmdIdType Stabilization;
        public static final enum CmdIdType StartMultiTracking;
        public static final enum CmdIdType StopMultiTracking;
        public static final enum CmdIdType UavStatePushSwitch;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isNeedCcode;
        private static CmdIdType[] kde;
        private static final CmdIdType[] kdg;

        static {
            CmdIdType.GetEyePushLog = new CmdIdType("GetEyePushLog", 0, 1, false, DataEyeGetPushLog.class);
            CmdIdType.GetPushAvoidance = new CmdIdType("GetPushAvoidance", 1, 6, false, DataEyeGetPushAvoidanceParam.class);
            CmdIdType.GetPushFrontAvoidance = new CmdIdType("GetPushFrontAvoidance", 2, 7, false, DataEyeGetPushFrontAvoidance.class);
            CmdIdType.GetPushOmniAvoidance = new CmdIdType("GetPushOmniAvoidance", 3, 0xA0, false, DataEyeGetPushOmniAvoidance.class);
            CmdIdType.GetPushPalmControlNotification = new CmdIdType("GetPushPalmControlNotification", 4, 0xA2, false, DataEyeGetPushPalmControlNotification.class);
            CmdIdType.GetSmartCaptureStatisticsData = new CmdIdType("GetSmartCaptureStatisticsData", 5, 0xA3);
            CmdIdType.GetPushPointAvoidance = new CmdIdType("GetPushPointAvoidance", 6, 8, false, DataEyeGetPushPointAvoidance.class);
            CmdIdType.DebugCtrlParam = new CmdIdType("DebugCtrlParam", 7, 9);
            CmdIdType.GetPushTrackLog = new CmdIdType("GetPushTrackLog", 8, 13, false, DataEyeGetPushTrackLog.class);
            CmdIdType.GetPushPointLog = new CmdIdType("GetPushPointLog", 9, 14, false, DataEyeGetPushPointLog.class);
            CmdIdType.GetPushTrajectory = new CmdIdType("GetPushTrajectory", 10, 19, false, DataEyeGetPushTrajectory.class);
            CmdIdType.GetPushUAVState = new CmdIdType("GetPushUAVState", 11, 20, false, DataEyeGetPushUAVState.class);
            CmdIdType.GetHandGestureEnabled = new CmdIdType("GetHandGestureEnabled", 12, 22);
            CmdIdType.SetHandGestureEnabled = new CmdIdType("SetHandGestureEnabled", 13, 23);
            CmdIdType.GetPushObjectDetect = new CmdIdType("GetPushObjectDetect", 14, 24, false, DataEyeObjectDetectionPushInfo.class);
            CmdIdType.GetPushFlatCheck = new CmdIdType("GetPushFlatCheck", 15, 25, false, DataEyeGetPushFlatCheck.class);
            CmdIdType.FixedWingCtrl = new CmdIdType("FixedWingCtrl", 16, 29);
            CmdIdType.GetPushFixWingState = new CmdIdType("GetPushFixWingState", 17, 30, false, DataEyeGetPushFixedWingState.class);
            CmdIdType.SetTrackSelect = new CmdIdType("SetTrackSelect", 18, 0x20);
            CmdIdType.CtrlTrackSelect = new CmdIdType("CtrlTrackSelect", 19, 33);
            CmdIdType.MoveTrackSelect = new CmdIdType("MoveTrackSelect", 20, 34);
            CmdIdType.GetPushTrackStatus = new CmdIdType("GetPushTrackStatus", 21, 35, false, DataEyeGetPushTrackStatus.class);
            CmdIdType.SetPointPos = new CmdIdType("SetPointPos", 22, 36);
            CmdIdType.SetFlyYaw = new CmdIdType("SetFlyYaw", 23, 37);
            CmdIdType.GetPushPointState = new CmdIdType("GetPushPointState", 24, 38, false, DataEyeGetPushPointState.class);
            CmdIdType.CommonCtrl = new CmdIdType("CommonCtrl", 25, 39);
            CmdIdType.GetParams = new CmdIdType("GetParams", 26, 40);
            CmdIdType.SetParam = new CmdIdType("SetParam", 27, 41);
            CmdIdType.GetPushException = new CmdIdType("GetPushException", 28, 42, false, DataEyeGetPushException.class);
            CmdIdType.GetPushFunctionList = new CmdIdType("GetPushFunctionList", 29, 46, false, DataEyeGetPushFunctionList.class);
            CmdIdType.GetPushSensorException = new CmdIdType("GetPushSensorException", 30, 0x2F, false, DataEyeGetPushSensorException.class);
            CmdIdType.EasySelfCal = new CmdIdType("EasySelfCal", 0x1F, 0x30);
            CmdIdType.SendTrackingUserLocation = new CmdIdType("SendTrackingUserLocation", 0x20, 49);
            CmdIdType.GetPushEasySelfCal = new CmdIdType("GetPushEasySelfCal", 33, 50, false, DataEyeGetPushEasySelfCalibration.class);
            CmdIdType.PushVisionTips = new CmdIdType("PushVisionTips", 34, 57, false, DataEyePushVisionTip.class);
            CmdIdType.GetPushPreciseLandingEnergy = new CmdIdType("GetPushPreciseLandingEnergy", 35, 58, false, DataEyeGetPushPreciseLandingEnergy.class);
            CmdIdType.Stabilization = new CmdIdType("Stabilization", 36, 0x60);
            CmdIdType.GetPushStabilizationState = new CmdIdType("GetPushStabilizationState", 37, 97, false, DataEyeGetPushStabilizationState.class);
            CmdIdType.AppState = new CmdIdType("AppState", 38, 98);
            CmdIdType.SendDrawTrajectory = new CmdIdType("SendDrawTrajectory", 39, 59);
            CmdIdType.DrawOperation = new CmdIdType("DrawOperation", 40, 60);
            CmdIdType.GetPushDrawState = new CmdIdType("GetPushDrawState", 41, 61, false, DataEyeGetPushDrawState.class);
            CmdIdType.SetPseudoCameraControlMode = new CmdIdType("SetPseudoCameraControlMode", 42, 62);
            CmdIdType.SendGPSInfo = new CmdIdType("SendGPSInfo", 43, 73);
            CmdIdType.SetQuickMovieParams = new CmdIdType("SetQuickMovieParams", 44, 74);
            CmdIdType.GetQuickMovieParams = new CmdIdType("GetQuickMovieParams", 45, 75);
            CmdIdType.GetPushPseudoCameraShotState = new CmdIdType("GetPushPseudoCameraShotState", 46, 77, false, DataEyeGetPushPseudoCameraShotState.class);
            CmdIdType.GetPushAdvancedPilotAssistantSystemState = new CmdIdType("GetPushAdvancedPilotAssistantSystemState", 0x2F, 78, false, DataEyeGetPushAdvancedPilotAssistantSystemState.class);
            CmdIdType.GetPushPseudoCameraParams = new CmdIdType("GetPushPseudoCameraParams", 0x30, 84, false, DataEyeGetPushPseudoCameraParams.class);
            CmdIdType.SetPerceptionGesture = new CmdIdType("SetPerceptionGesture", 49, 86);
            CmdIdType.GetPerceptionGesture = new CmdIdType("GetPerceptionGesture", 50, 88);
            CmdIdType.GetPushPerceptionInformation = new CmdIdType("GetPushPerceptionInformation", 51, 87, false, DataEyeGetPushPerceptionInformation.class);
            CmdIdType.SetNavigationMode = new CmdIdType("SetNavigationMode", 52, 91);
            CmdIdType.GetPushNavigationOSD = new CmdIdType("GetPushNavigationOSD", 53, 90, false, DataEyeGetPushNavigationOSD.class);
            CmdIdType.SetPanoramaEnabled = new CmdIdType("SetPanoramaEnabled", 54, 107);
            CmdIdType.GetPushPanoramaInformation = new CmdIdType("GetPushPanoramaInformation", 55, 108, false, DataEyeGetPushPanoramaInformation.class);
            CmdIdType.GetPushFaceDetectionTakeOffState = new CmdIdType("GetPushFaceDetectionTakeOffState", 56, 0x70, false, DataEyeGetPushFaceDetectionTakeOffState.class);
            CmdIdType.GetPushPalmControlState = new CmdIdType("GetPushPalmControlState", 57, 0x71, false, DataEyeGetPushPalmControlState.class);
            CmdIdType.GetPushTimeLapseOverallData = new CmdIdType("GetPushTimeLapseOverallData", 58, 0x79, false, DataEyeGetPushTimeLapseOverallData.class);
            CmdIdType.SetTimeLapseSubMode = new CmdIdType("SetTimeLapseSubMode", 59, 0x74);
            CmdIdType.SetTimeLapseLoadTask = new CmdIdType("SetTimeLapseLoadTask", 60, 0x7C);
            CmdIdType.GetPushTimeLapseKeyFrame = new CmdIdType("GetPushTimeLapseKeyFrame", 61, 0x75, false, DataEyeGetPushTimeLapseKeyFrame.class);
            CmdIdType.SetTimeLapseKeyFrame = new CmdIdType("SetTimeLapseKeyFrame", 62, 0x76);
            CmdIdType.GetTimeLapseKeyFrameInfoByIndex = new CmdIdType("GetTimeLapseKeyFrameInfoByIndex", 0x3F, 0x77);
            CmdIdType.SetTimeLapseStart = new CmdIdType("SetTimeLapseStart", 0x40, 120);
            CmdIdType.SetTimeLapseAction = new CmdIdType("SetTimeLapseAction", 65, 0x7A);
            CmdIdType.SetTimeLapseParams = new CmdIdType("SetTimeLapseParams", 66, 0x7B);
            CmdIdType.UavStatePushSwitch = new CmdIdType("UavStatePushSwitch", 67, 0x81);
            CmdIdType.CheckPointPosValid = new CmdIdType("CheckPointPosValid", 68, 130);
            CmdIdType.SpotlightSelectTarget = new CmdIdType("SpotlightSelectTarget", 69, 0x8E);
            CmdIdType.MultiTargetInfoPush = new CmdIdType("MultiTargetInfoPush", 70, 0x8F, false, DataEyeGetPushMultiTargetInfo.class);
            CmdIdType.SmartTrackStatePush = new CmdIdType("SmartTrackStatePush", 71, 0x90, false, DataEyePushSmartTrackStatePush.class);
            CmdIdType.StartMultiTracking = new CmdIdType("StartMultiTracking", 72, 0x94);
            CmdIdType.GetPushMultiTrackingInformation = new CmdIdType("GetPushMultiTrackingInformation", 73, 0x95, false, DataEyeGetPushMultiTrackingInformation.class);
            CmdIdType.GetPushMultiTrackingState = new CmdIdType("GetPushMultiTrackingState", 74, 150, false, DataEyeGetPushMultiTrackingState.class);
            CmdIdType.StopMultiTracking = new CmdIdType("StopMultiTracking", 75, 0x97);
            CmdIdType.GetPushPointPosValid = new CmdIdType("GetPushPointPosValid", 76, 0x83, false, DataSingleGetPushPointPosValid.class);
            CmdIdType.SetPOIStartWithGPS = new CmdIdType("SetPOIStartWithGPS", 77, 0xC0);
            CmdIdType.SetPOIInitialTarget = new CmdIdType("SetPOIInitialTarget", 78, 0xC1);
            CmdIdType.GetPushPOITargetInformation = new CmdIdType("GetPushPOITargetInformation", 0x4F, 0xC2, false, DataEyeGetPushPOITargetInformation.class);
            CmdIdType.SetPOIAction = new CmdIdType("SetPOIAction", 80, 0xC3);
            CmdIdType.SetPOIParams = new CmdIdType("SetPOIParams", 81, 0xC4);
            CmdIdType.GetPushPOIExecutionParams = new CmdIdType("GetPushPOIExecutionParams", 82, 0xC5, false, DataEyeGetPushPOIExecutionParams.class);
            CmdIdType.Other = new CmdIdType("Other", 83, 0x1FF);
            CmdIdType.kdg = new CmdIdType[]{CmdIdType.GetEyePushLog, CmdIdType.GetPushAvoidance, CmdIdType.GetPushFrontAvoidance, CmdIdType.GetPushOmniAvoidance, CmdIdType.GetPushPalmControlNotification, CmdIdType.GetSmartCaptureStatisticsData, CmdIdType.GetPushPointAvoidance, CmdIdType.DebugCtrlParam, CmdIdType.GetPushTrackLog, CmdIdType.GetPushPointLog, CmdIdType.GetPushTrajectory, CmdIdType.GetPushUAVState, CmdIdType.GetHandGestureEnabled, CmdIdType.SetHandGestureEnabled, CmdIdType.GetPushObjectDetect, CmdIdType.GetPushFlatCheck, CmdIdType.FixedWingCtrl, CmdIdType.GetPushFixWingState, CmdIdType.SetTrackSelect, CmdIdType.CtrlTrackSelect, CmdIdType.MoveTrackSelect, CmdIdType.GetPushTrackStatus, CmdIdType.SetPointPos, CmdIdType.SetFlyYaw, CmdIdType.GetPushPointState, CmdIdType.CommonCtrl, CmdIdType.GetParams, CmdIdType.SetParam, CmdIdType.GetPushException, CmdIdType.GetPushFunctionList, CmdIdType.GetPushSensorException, CmdIdType.EasySelfCal, CmdIdType.SendTrackingUserLocation, CmdIdType.GetPushEasySelfCal, CmdIdType.PushVisionTips, CmdIdType.GetPushPreciseLandingEnergy, CmdIdType.Stabilization, CmdIdType.GetPushStabilizationState, CmdIdType.AppState, CmdIdType.SendDrawTrajectory, CmdIdType.DrawOperation, CmdIdType.GetPushDrawState, CmdIdType.SetPseudoCameraControlMode, CmdIdType.SendGPSInfo, CmdIdType.SetQuickMovieParams, CmdIdType.GetQuickMovieParams, CmdIdType.GetPushPseudoCameraShotState, CmdIdType.GetPushAdvancedPilotAssistantSystemState, CmdIdType.GetPushPseudoCameraParams, CmdIdType.SetPerceptionGesture, CmdIdType.GetPerceptionGesture, CmdIdType.GetPushPerceptionInformation, CmdIdType.SetNavigationMode, CmdIdType.GetPushNavigationOSD, CmdIdType.SetPanoramaEnabled, CmdIdType.GetPushPanoramaInformation, CmdIdType.GetPushFaceDetectionTakeOffState, CmdIdType.GetPushPalmControlState, CmdIdType.GetPushTimeLapseOverallData, CmdIdType.SetTimeLapseSubMode, CmdIdType.SetTimeLapseLoadTask, CmdIdType.GetPushTimeLapseKeyFrame, CmdIdType.SetTimeLapseKeyFrame, CmdIdType.GetTimeLapseKeyFrameInfoByIndex, CmdIdType.SetTimeLapseStart, CmdIdType.SetTimeLapseAction, CmdIdType.SetTimeLapseParams, CmdIdType.UavStatePushSwitch, CmdIdType.CheckPointPosValid, CmdIdType.SpotlightSelectTarget, CmdIdType.MultiTargetInfoPush, CmdIdType.SmartTrackStatePush, CmdIdType.StartMultiTracking, CmdIdType.GetPushMultiTrackingInformation, CmdIdType.GetPushMultiTrackingState, CmdIdType.StopMultiTracking, CmdIdType.GetPushPointPosValid, CmdIdType.SetPOIStartWithGPS, CmdIdType.SetPOIInitialTarget, CmdIdType.GetPushPOITargetInformation, CmdIdType.SetPOIAction, CmdIdType.SetPOIParams, CmdIdType.GetPushPOIExecutionParams, CmdIdType.Other};
            CmdIdType.kde = CmdIdType.values();
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
        return DataUtil.getDataModelName(DeviceType.find(v).toString(), CmdIdType.find(v1).toString());
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

