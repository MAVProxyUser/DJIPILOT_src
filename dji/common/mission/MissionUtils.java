package dji.common.mission;

import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission.Builder;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.model.LocationCoordinate2D;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg;
import dji.midware.data.model.P3.DataFlycUploadWayPointMsgByIndex;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class MissionUtils {
    public static final float ACCURACY_ERROR;
    public static int LOCK_RC_PARAM;
    public static int START_GROUPING_MEDIA;
    public static int STOP_GROUPING_MEDIA;
    public static int UNLOCK_RC_PARAM;

    static {
    }

    public static double Degree(double f) {
    }

    public static double Radian(double f) {
    }

    private static DJIError checkEachWaypointValid(List list0) {
    }

    public static boolean checkValidGPSCoordinate(double f, double f1) {
    }

    private static DJIError checkWaypointCountValid(float f, int v, int v1, List list0) {
    }

    public static DJIError checkWaypointMissionParameters(float f, float f1, int v, int v1, List list0) {
    }

    public static DownloadedWPDetailedEvent createDownloadedWPDetailedEvent(byte[] arr_b) {
    }

    public static DownloadedWPSummaryEvent createDownloadedWPSummaryEvent(byte[] arr_b) {
    }

    public static DataFlycUploadWayPointMissionMsg generateUploadWayPointMissionMsg(Builder waypointMission$Builder0) {
    }

    public static DJIError getMaxWaypointNumSynchronously(float f, int v, List list0) {
        int[] arr_v = {CacheHelper.toInt(CacheHelper.AG("MaxWaypointNum"))};
        if(arr_v[0] != 0) {
            if(arr_v[0] < 0) {
                arr_v[0] = 99;
            }
            return MissionUtils.checkWaypointCountValid(f, arr_v[0], v, list0);
        }
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("MaxWaypointNum", new DJIGetCallback(arr_v, countDownLatch0) {
            final CountDownLatch val$cdl;
            final int[] val$maxWaypointCount;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
        try {
            countDownLatch0.await(500L, TimeUnit.MILLISECONDS);
        }
        catch(InterruptedException unused_ex) {
        }
        if(arr_v[0] < 0) {
            arr_v[0] = 99;
        }
        return MissionUtils.checkWaypointCountValid(f, arr_v[0], v, list0);
    }

    public static DataFlycUploadWayPointMsgByIndex getWayPointMsgByIndex(Waypoint waypoint0, int v) {
    }

    public static boolean isGPSCoordinateValid(LocationCoordinate3D locationCoordinate3D0) {
    }

    public static boolean isGPSCoordinateValid(LocationCoordinate2D locationCoordinate2D0) {
    }

    public static boolean isNrtkGPSCoordinateValid(LocationCoordinate3D locationCoordinate3D0) {
    }

    public static boolean isWaypointMissionComplete(WaypointMission waypointMission0) {
    }
}

