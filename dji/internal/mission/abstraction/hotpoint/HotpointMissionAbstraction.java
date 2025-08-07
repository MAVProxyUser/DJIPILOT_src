package dji.internal.mission.abstraction.hotpoint;

import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.MissionUtils;
import dji.common.mission.hotpoint.HotpointExecutionData;
import dji.common.mission.hotpoint.HotpointMission;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FSMTempStateTimer;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycCancelHotPointMission;
import dji.midware.data.model.P3.DataFlycGetHPMaxAngularVelocity;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataFlycHotPointMissionDownload;
import dji.midware.data.model.P3.DataFlycHotPointMissionSwitch;
import dji.midware.data.model.P3.DataFlycHotPointResetParams;
import dji.midware.data.model.P3.DataFlycStartHotPointMissionWithInfo.ROTATION_DIR;
import dji.midware.data.model.P3.DataFlycStartHotPointMissionWithInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class HotpointMissionAbstraction extends BaseMissionAbstraction {
    private static final int INITIALIZING;
    private DJIParamAccessListener connectionListener;
    private boolean hfr;
    private static final int jCV;
    private int jCX;
    private static final int jDc;
    private static final int jDd;
    private static final int jDe;
    private boolean jDf;
    private MissionState jDg;
    private boolean jDh;
    private HotpointAbstractionCacheData jDi;

    public HotpointMissionAbstraction() {
        this.jCX = 0;
        this.connectionListener = new -..Lambda.HotpointMissionAbstraction.PhwcnrZb-EylXZ9vUhj3u3Y-EeU(this);
        this.jDi = new HotpointAbstractionCacheData();
        this.reset();
        this.dcI();
        this.startListen();
        this.dcF();
    }

    public static float OO000(double f) {

        final class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.7 implements DJIDataCallBack {
            final DataFlycGetHPMaxAngularVelocity jDm;
            final double jDn;
            final float[] jDo;
            final CountDownLatch val$cdl;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.7(DataFlycGetHPMaxAngularVelocity dataFlycGetHPMaxAngularVelocity0, float[] arr_f, double f, CountDownLatch countDownLatch0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static float OO0000(double f) {
        if(f >= 5.0 && f <= 500.0) {
            float f1 = 3.5f;
            float f2 = 5.0f;
            DJISDKCacheParamValue dJISDKCacheParamValue0 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("FlightControllerConfigHotpointMaxAcceleration"), 2000);
            Float float0 = dJISDKCacheParamValue0 == null ? ((float)3.5f) : ((Float)dJISDKCacheParamValue0.getData());
            if(float0 != null) {
                f1 = (float)float0;
            }
            DJISDKCacheParamValue dJISDKCacheParamValue1 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("FlightControllerConfigHotpointMinRadius"), 2000);
            Float float1 = dJISDKCacheParamValue1 == null ? null : ((Float)dJISDKCacheParamValue1.getData());
            if(float1 != null) {
                f2 = (float)float1;
            }
            if(f < ((double)(25.0f + f2))) {
                f1 = (float)((f - ((double)f2)) / 25.0 * ((double)(f1 - 2.0f)) + 2.0);
            }
            return (float)(Math.floor(Math.toDegrees((Math.sqrt(((double)f1) * f) > 10.0 ? 10.0 : Math.sqrt(((double)f1) * f)) / f) * 10.0) / 10.0);
        }
        return 0.0f;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
        return (missionState0.equals(MissionState.EXECUTING)) || (missionState0.equals(MissionState.EXECUTION_PAUSED)) || (missionState0.equals(MissionState.EXECUTION_PAUSING)) || (missionState0.equals(MissionState.EXECUTION_RESUMING)) || (missionState0.equals(MissionState.INITIAL_PHASE));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    static HotpointAbstractionCacheData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.5 implements DJIDataCallBack {
            final HotpointMissionAbstraction jDk;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.5(HotpointMissionAbstraction hotpointMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycHotPointMissionSwitch dataFlycHotPointMissionSwitch0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if((this.dcP()) && !this.jDf) {
            int v = 1;
            this.jDf = true;
            DataFlycHotPointResetParams dataFlycHotPointResetParams0 = DataFlycHotPointResetParams.getInstance();
            if(f >= 0.0f) {
                v = 0;
            }
            dataFlycHotPointResetParams0.setRotationDir(ROTATION_DIR.find(v));
            dataFlycHotPointResetParams0.setVelocity(Math.abs(f));
            dataFlycHotPointResetParams0.start(new DJIDataCallBack() {
                final HotpointMissionAbstraction jDk;

                {
                    HotpointMissionAbstraction.this = hotpointMissionAbstraction0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            FSMTempStateTimer fSMTempStateTimer0 = this.jCb;
            -..Lambda.HotpointMissionAbstraction.wlPXPr__0x6aS0Wh363pIPude-E -$$Lambda$HotpointMissionAbstraction$wlPXPr__0x6aS0Wh363pIPude-E0 = new -..Lambda.HotpointMissionAbstraction.wlPXPr__0x6aS0Wh363pIPude-E(this, f, commonCallbacks$CompletionCallback0);
            fSMTempStateTimer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.EXECUTING, false, 0.5, -$$Lambda$HotpointMissionAbstraction$wlPXPr__0x6aS0Wh363pIPude-E0);
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.3 implements DJIDataCallBack {
            final HotpointMission jDj;
            final HotpointMissionAbstraction jDk;
            final DataFlycHotPointMissionDownload jDl;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.3(HotpointMissionAbstraction hotpointMissionAbstraction0, DataFlycHotPointMissionDownload dataFlycHotPointMissionDownload0, HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycCancelHotPointMission dataFlycCancelHotPointMission0) {
        return dataFlycCancelHotPointMission0.getResult();
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycHotPointMissionSwitch dataFlycHotPointMissionSwitch0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycStartHotPointMissionWithInfo dataFlycStartHotPointMissionWithInfo0) {
        return dataFlycStartHotPointMissionWithInfo0.getResult();
    }

    static MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0, DJIError dJIError0) {
        HotpointBuilder hotpointAbstractionDataHolder$HotpointBuilder0 = new HotpointBuilder((dJIError0 == null ? MissionEvent.DOWNLOAD_DONE : MissionEvent.DOWNLOAD_FAILED));
        hotpointAbstractionDataHolder$HotpointBuilder0.eV(hotpointMission0);
        hotpointAbstractionDataHolder$HotpointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbO());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hotpointAbstractionDataHolder$HotpointBuilder0.dcM());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0, MissionState missionState0, MissionEvent missionEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0, HotpointMission hotpointMission0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMissionAbstraction hotpointMissionAbstraction0, boolean z) {
        hotpointMissionAbstraction0.jDh = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.2 implements CompletionCallback {
            final HotpointMission jDj;
            final HotpointMissionAbstraction jDk;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.2(HotpointMissionAbstraction hotpointMissionAbstraction0, HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean dbT() {
        return DataOsdGetPushCommon.getInstance().getDroneType() == DroneType.PomatoRTK ? false : super.dbT();
    }

    private void dcF() {
    }

    public void dcI() {
    }

    private void dcN() {

        class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.1 implements CompletionCallback {
            final HotpointMission jDj;
            final HotpointMissionAbstraction jDk;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.1(HotpointMissionAbstraction hotpointMissionAbstraction0, HotpointMission hotpointMission0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private boolean dcO() {
    }

    public boolean dcP() {
    }

    private MissionState dcj() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    public static void getMaxAngularVelocityForRadius(double f, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        final class dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.6 implements DJIDataCallBack {
            final DataFlycGetHPMaxAngularVelocity jDm;
            final double jDn;
            final CompletionCallbackWith val$callback;

            dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction.6(DataFlycGetHPMaxAngularVelocity dataFlycGetHPMaxAngularVelocity0, double f, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.jDm.getResult() == 0) {
                    double f = (double)this.jDm.getMaxAngularVelocity();
                    CallbackUtils.onSuccess(this.val$callback, Float.valueOf(((float)MissionUtils.Degree(f / this.jDn)) - 0.000005f));
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    private boolean isValidParameters(HotpointMission hotpointMission0) {
    }

    public static int lambda$6dxRhg_sZAta9acRKG782VrhB3E(DataFlycStartHotPointMissionWithInfo dataFlycStartHotPointMissionWithInfo0) {
    }

    public static int lambda$CkqlB8cebw2e3snx6rxghRJCIFg(DataFlycHotPointMissionSwitch dataFlycHotPointMissionSwitch0) {
        return HotpointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycHotPointMissionSwitch0);
    }

    public static void lambda$UFysMgTcDB2d7G8L4fYscFgkpvM(HotpointMissionAbstraction hotpointMissionAbstraction0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static int lambda$fsVqWDzatLAAWgJFJys1aRq2YyU(DataFlycCancelHotPointMission dataFlycCancelHotPointMission0) {
    }

    public void lambda$new$0$HotpointMissionAbstraction(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static int lambda$nhJ7QbGL4uMvDukwFGG6n5XDnmg(DataFlycHotPointMissionSwitch dataFlycHotPointMissionSwitch0) {
    }

    public static void lambda$wlPXPr__0x6aS0Wh363pIPude-E(HotpointMissionAbstraction hotpointMissionAbstraction0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
        if(dataFlycGetPushWayPointMissionInfo0.getMissionType() == 2) {
            MissionState missionState0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycGetPushWayPointMissionInfo0);
            HotpointBuilder hotpointAbstractionDataHolder$HotpointBuilder0 = this.jCX == 0 ? new HotpointBuilder(MissionEvent.EXECUTION_STARTED) : new HotpointBuilder(MissionEvent.EXECUTION_PROGRESS_UPDATE);
            HotpointAbstractionCacheData hotpointAbstractionCacheData0 = this.jDi;
            if(hotpointAbstractionCacheData0 != null) {
                hotpointAbstractionCacheData0.dcK();
            }
            hotpointAbstractionDataHolder$HotpointBuilder0.eV(new HotpointExecutionData(dataFlycGetPushWayPointMissionInfo0));
            if((missionState0.equals(MissionState.EXECUTING)) || (missionState0.equals(MissionState.INITIAL_PHASE)) || (missionState0.equals(MissionState.EXECUTION_PAUSED))) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState0, hotpointAbstractionDataHolder$HotpointBuilder0);
            }
        }
        else {
            HotpointAbstractionCacheData hotpointAbstractionCacheData1 = this.jDi;
            if(hotpointAbstractionCacheData1 != null) {
                hotpointAbstractionCacheData1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            }
            MissionState missionState1 = this.dbO();
            if(missionState1.equals(MissionState.EXECUTION_STOPPING)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.READY_TO_EXECUTE, MissionEvent.EXECUTION_STOPPED);
            }
            else if(missionState1.equals(MissionState.EXECUTING)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.READY_TO_EXECUTE, MissionEvent.EXECUTION_INTERRUPTED);
            }
        }
        this.jCX = dataFlycGetPushWayPointMissionInfo0.getMissionType();
        HotpointAbstractionCacheData hotpointAbstractionCacheData2 = this.jDi;
        if(hotpointAbstractionCacheData2 != null) {
            hotpointAbstractionCacheData2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycGetPushWayPointMissionInfo0);
            this.dcI();
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void reset() {
    }

    public void resetHeading(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListen() {
    }

    public void startMission(HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

