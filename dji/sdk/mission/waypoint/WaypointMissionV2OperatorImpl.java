package dji.sdk.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.mission.waypointv2.Action.ActionState;
import dji.common.mission.waypointv2.Action.InterruptRecoverActionType;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionState;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayTeachMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.PackInfo.PackType;
import dji.internal.callback.CallbackThreadMgr;
import dji.log.DJILog;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.waypointv2.abstraction.WaypointV2Abstraction;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallback;
import java.util.List;

public class WaypointMissionV2OperatorImpl implements WaypointV2MissionOperator {
    private static final float MAX_FLIGHT_SPEED;
    private static final String TAG;
    private DJIParamAccessListener paramAccessListener;
    private WaypointV2Abstraction waypointV2Abstraction;

    static {
    }

    static String access$000() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void addActionListener(WaypointV2ActionListener waypointV2ActionListener0) {
        this.waypointV2Abstraction.addActionListener(waypointV2ActionListener0);
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void addNewActionUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode trajectoryReplayTeachMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void addNewWaypointUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode trajectoryReplayTeachMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void addTrajectoryReplayStateListener(WaypointV2TrajectoryReplayStateListener waypointV2TrajectoryReplayStateListener0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void addWaypointEventListener(WaypointV2MissionOperatorListener waypointV2MissionOperatorListener0) {
        this.waypointV2Abstraction.addWaypointListener(waypointV2MissionOperatorListener0);
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void cancelTrajectoryReplayTeachMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void cancelUploadingMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void cancelV2UploadAction(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void destroy() {

        class dji.sdk.mission.waypoint.WaypointMissionV2OperatorImpl.3 implements DJIActionCallback {
            dji.sdk.mission.waypoint.WaypointMissionV2OperatorImpl.3(WaypointMissionV2OperatorImpl waypointMissionV2OperatorImpl0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                DJILog.d("UNSUBSCRIBE_PACK Success: UnsubscribePack", new Object[0]);
            }
        }

    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void downloadActions(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void downloadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void enterTrajectoryReplayTeachMode(long v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void exitTrajectoryReplayTeachMode(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
        this.waypointV2Abstraction.exitTrajectoryReplayTeachMode(CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0));
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void getAutoFlightSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public ActionState getCurrentActionState() {
        return this.waypointV2Abstraction.getCurrentActionState();
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public WaypointV2MissionState getCurrentState() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public int getLoadedActionCount() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public List getLoadedActions() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public WaypointV2Mission getLoadedMission() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void getTrajectoryReplayTeachMissionAndActions(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void getWaypoint2SuspendType(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void init() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void interruptMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void lambda$init$0$WaypointMissionV2OperatorImpl(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void lambda$init$1$WaypointMissionV2OperatorImpl(boolean z, long v) {
        DJILog.saveLog("onExternalLockMotorCallback");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("TempMotorLocked", Boolean.valueOf(z), new dji.sdk.mission.waypoint.WaypointMissionV2OperatorImpl.1(this, v));
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void loadMission(WaypointV2Mission waypointV2Mission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void recoverMission(InterruptRecoverActionType interruptRecoverActionType0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.waypointV2Abstraction.recoverMission(interruptRecoverActionType0, CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void recoverMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        WaypointV2Abstraction waypointV2Abstraction0 = this.waypointV2Abstraction;
        CommonCallback nativeCallbackUtils$CommonCallback0 = CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
        waypointV2Abstraction0.recoverMission(InterruptRecoverActionType.GoBackToRecordPoint, nativeCallbackUtils$CommonCallback0);
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void removeActionListener(WaypointV2ActionListener waypointV2ActionListener0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void removeLastTrajectoryReplayTeachActions(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void removeLastTrajectoryReplayTeachMissionAndActions(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void removeTrajectoryReplayStateChangeListener(WaypointV2TrajectoryReplayStateListener waypointV2TrajectoryReplayStateListener0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void removeWaypointListener(WaypointV2MissionOperatorListener waypointV2MissionOperatorListener0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void setActionMediaFilePath(String s) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void subscribeGimbalInfo(String s) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "SubscribePack", new DJIActionCallback(s) {
            final String val$tag;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                DJILog.logWriteI(WaypointMissionV2OperatorImpl.access$000(), this.val$tag + "-SUBSCRIBE_PACK Success: ");
            }
        }, new Object[]{PackType.WAYPOINT_GIMBAL});
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void uploadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperator
    public void uploadWaypointActions(List list0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

