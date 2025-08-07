package dji.waypointv2.natives;

import dji.waypointv2.natives.data.DataProvider.BoolCallback;
import dji.waypointv2.natives.data.DataProvider.LinkReverseCallback;
import dji.waypointv2.natives.pack.PackHelper.PackCmdType;
import dji.waypointv2.natives.pack.PackHelper.PackRoute;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallback;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWith;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWithTwoParam;

public class WaypointV2Core {
    static {
    }

    public static native void addNewActionUnderTrajectoryReplayTeachMode(long arg0, int arg1, int arg2, int arg3, CommonCallback arg4) {
    }

    public static native void addNewWaypointUnderTrajectoryReplayTeachMode(long arg0, int arg1, int arg2, int arg3, CommonCallback arg4) {
    }

    public static native void cancelTrajectoryReplayTeachMode(long arg0, CommonCallback arg1) {
    }

    public static native void cancelUploadMission(long arg0, CommonCallback arg1) {
    }

    public static native void cancelV2UploadAction(long arg0, CommonCallback arg1) {
    }

    public static native void dataLinkReverseCallback(long arg0, boolean arg1) {
    }

    public static native void downloadActionData(long arg0, CommonCallback arg1) {
    }

    public static native void downloadV1Mission(long arg0, CommonCallback arg1) {
    }

    public static native void downloadV2Mission(long arg0, CommonCallback arg1) {
    }

    public static native void enterTrajectoryReplayTeachMode(long arg0, long arg1, CommonCallback arg2) {
    }

    public static native void exitTrajectoryReplayTeachMode(long arg0, CommonCallbackWithTwoParam arg1) {
    }

    public static native void externalLockMotorCallback(long arg0, boolean arg1) {
    }

    public static native byte[] getCachedV1Mission(long arg0) {
    }

    public static native byte[] getCachedV2Mission(long arg0) {
    }

    public static native void getCruiseSpeed(long arg0, CommonCallbackWith arg1) {
    }

    public static native int getCurrentAbstractionState(long arg0) {
    }

    public static native int getCurrentActionState(long arg0) {
    }

    public static native byte[][] getCurrentLoadedActions(long arg0) {
    }

    public static native int getLoadedActionCount(long arg0) {
    }

    public static native void getSuspendType(long arg0, CommonCallbackWith arg1) {
    }

    public static native void getTrajectoryReplayTeachMissionAndActions(long arg0, CommonCallbackWithTwoParam arg1) {
    }

    public static native void initWaypoint(boolean arg0) {
    }

    public static native void interruptMission(long arg0, CommonCallback arg1) {
    }

    public static native void loadV2MissionData(long arg0, byte[] arg1, CommonCallback arg2) {
    }

    public static native void notifyPackReceived(long arg0, int arg1, PackRoute arg2, PackRoute arg3, byte[] arg4, int arg5, int arg6) {
    }

    public static native void pauseMission(long arg0, CommonCallback arg1) {
    }

    public static native void recoverMission(long arg0, int arg1, CommonCallback arg2) {
    }

    public static native void registerDevice(long arg0) {
    }

    public static native void removeLastTrajectoryReplayTeachActions(long arg0, CommonCallback arg1) {
    }

    public static native void removeLastTrajectoryReplayTeachMissionAndActions(long arg0, CommonCallback arg1) {
    }

    public static native void resumeMission(long arg0, CommonCallback arg1) {
    }

    public static native void retryV1UploadData(long arg0, CommonCallback arg1) {
    }

    public static native void retryV2UploadData(long arg0, CommonCallback arg1) {
    }

    public static native void setActionDownloadStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setActionExecutionStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setActionMediaFilePath(String arg0) {
    }

    public static native void setActionStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setActionUploadStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setCruiseSpeed(long arg0, float arg1, CommonCallback arg2) {
    }

    public static native void setExternalLockMotorCallback(BoolCallback arg0) {
    }

    public static native void setIsWaypointV1AdaptorSupported(boolean arg0) {
    }

    public static native void setSDRLinkReverseHandle(LinkReverseCallback arg0) {
    }

    public static native void setTrajectoryReplayStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setV1WaypointStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setWaypointDownloadStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setWaypointExecutionStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setWaypointSampleStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setWaypointStateChangeCallback(CommonCallback arg0) {
    }

    public static native void setWaypointUploadStateChangeCallback(CommonCallback arg0) {
    }

    public static native void startMission(long arg0, CommonCallback arg1) {
    }

    public static native void stopMission(long arg0, CommonCallback arg1) {
    }

    public static native void unregisterDevice(long arg0) {
    }

    public static native void updateDeviceState(long arg0, int arg1) {
    }

    public static native void updatePushPackInfo(long arg0, int arg1, PackCmdType arg2, PackRoute arg3, int arg4, byte[] arg5, int arg6) {
    }

    public static native void uploadV1MissionData(long arg0, byte[] arg1, byte[] arg2, CommonCallback arg3) {
    }

    public static native void uploadV2ActionData(long arg0, byte[][] arg1, CommonCallback arg2) {
    }

    public static native void uploadV2Mission(long arg0, CommonCallback arg1) {
    }

    public static native void uploadV2MissionData(long arg0, byte[] arg1, CommonCallback arg2) {
    }
}

