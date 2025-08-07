package dji.waypointv2.abstraction;

import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypointv2.WaypointV2SuspendType;
import dji.log.DJILog;
import dji.waypointv2.natives.WaypointV2Core;
import dji.waypointv2.natives.data.DataProvider;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallback;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWith;

public class WaypointV1Abstraction extends WaypointBaseAbstraction {
    private WaypointV2SuspendType suspendType;

    static WaypointV2SuspendType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV1Abstraction waypointV1Abstraction0, WaypointV2SuspendType waypointV2SuspendType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void cancelUploadingMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void downloadMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public WaypointMission egk() {
    }

    private void egl() {

        class dji.waypointv2.abstraction.WaypointV1Abstraction.1 implements CommonCallback {
            final WaypointV1Abstraction ngW;

            dji.waypointv2.abstraction.WaypointV1Abstraction.1(WaypointV1Abstraction waypointV1Abstraction0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onFailure(int v) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onSuccess() {
                DJILog.e("WP_JNI", "setV1WaypointStateChangeCallback Success:", new Object[0]);
            }
        }

    }

    private void findSuspendType() {

        class dji.waypointv2.abstraction.WaypointV1Abstraction.2 implements CommonCallbackWith {
            final WaypointV1Abstraction ngW;

            dji.waypointv2.abstraction.WaypointV1Abstraction.2(WaypointV1Abstraction waypointV1Abstraction0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onFailure(int v) {
            }

            public void onSuccess(Integer integer0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    public void getAutoFlightSpeed(CommonCallbackWith nativeCallbackUtils$CommonCallbackWith0) {
        WaypointV2Core.getCruiseSpeed(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallbackWith0);
    }

    public WaypointMissionState getCurrentState() {
    }

    public void pauseMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void resumeMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void retryUploadMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.retryV1UploadData(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallback0);
    }

    public void setAutoFlightSpeed(float f, CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    @Override  // dji.waypointv2.abstraction.WaypointBaseAbstraction
    protected void setIsWaypointV1AdaptorSupported() {
    }

    public void startMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
    }

    public void stopMission(CommonCallback nativeCallbackUtils$CommonCallback0) {
        WaypointV2Core.stopMission(DataProvider.sCurDeviceId, nativeCallbackUtils$CommonCallback0);
    }
}

