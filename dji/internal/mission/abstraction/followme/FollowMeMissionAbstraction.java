package dji.internal.mission.abstraction.followme;

import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.MissionUtils;
import dji.common.mission.followme.FollowMeMission;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycCancelFollowMeMission;
import dji.midware.data.model.P3.DataFlycFollowMeMissionSwitch;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataFlycSendGpsInfo;
import dji.midware.data.model.P3.DataFlycStartFollowMeWithInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FollowMeMissionAbstraction extends BaseMissionAbstraction {
    private static final String TAG;
    private DJIParamAccessListener connectionListener;
    private static final int jCU;
    private static final int jCV;
    private FollowMeAbstractionCacheData jCW;
    private int jCX;

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycFollowMeMissionSwitch dataFlycFollowMeMissionSwitch0) {
        return dataFlycFollowMeMissionSwitch0.getResult();
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycCancelFollowMeMission dataFlycCancelFollowMeMission0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycFollowMeMissionSwitch dataFlycFollowMeMissionSwitch0) {
        return dataFlycFollowMeMissionSwitch0.getResult();
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycStartFollowMeWithInfo dataFlycStartFollowMeWithInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(!this.dcJ()) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        DataFlycSendGpsInfo dataFlycSendGpsInfo0 = DataFlycSendGpsInfo.getInstance();
        dataFlycSendGpsInfo0.setLatitude(MissionUtils.Radian(locationCoordinate2D0.getLatitude()));
        dataFlycSendGpsInfo0.setLongitude(MissionUtils.Radian(locationCoordinate2D0.getLongitude()));
        dataFlycSendGpsInfo0.setAltitude(((short)(((int)(f * 10.0f)))));
        dataFlycSendGpsInfo0.start(CallbackUtils.getDJIDataCallback(commonCallbacks$CompletionCallback0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean dbT() {
    }

    private void dcF() {
    }

    private void dcG() {

        class dji.internal.mission.abstraction.followme.FollowMeMissionAbstraction.1 implements DJIDataCallBack {
            final FollowMeMissionAbstraction jCY;

            dji.internal.mission.abstraction.followme.FollowMeMissionAbstraction.1(FollowMeMissionAbstraction followMeMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dcH() {
    }

    public void dcI() {
    }

    public boolean dcJ() {
        MissionState missionState0 = this.dbO();
        return missionState0 != null && ((missionState0.equals(MissionState.EXECUTING)) || (missionState0.equals(MissionState.EXECUTION_PAUSING)) || (missionState0.equals(MissionState.EXECUTION_PAUSED)) || (missionState0.equals(MissionState.EXECUTION_RESUMING)));
    }

    private MissionState dcj() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    private boolean isValidParameters(FollowMeMission followMeMission0) {
    }

    public static int lambda$HCUUNy1Zaj5briY6gLLnS41dW8o(DataFlycFollowMeMissionSwitch dataFlycFollowMeMissionSwitch0) {
    }

    public static int lambda$ZQRuWQkarkmZTJqNQG46t9CLEYI(DataFlycFollowMeMissionSwitch dataFlycFollowMeMissionSwitch0) {
    }

    public static int lambda$ZuwbajI_Pad5W4oxj2oxCQlzIHk(DataFlycCancelFollowMeMission dataFlycCancelFollowMeMission0) {
    }

    public void lambda$new$0$FollowMeMissionAbstraction(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static int lambda$zk3M_-Tb0mNcoSr0zQGhMYAXJlc(DataFlycStartFollowMeWithInfo dataFlycStartFollowMeWithInfo0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void reset() {
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListen() {
    }

    public void startMission(FollowMeMission followMeMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

