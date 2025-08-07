package dji.internal.mission.abstraction.tapfly;

import android.graphics.PointF;
import android.os.Message;
import dji.common.bus.MissionEventBus;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.tapfly.BypassDirection;
import dji.common.mission.tapfly.TapFlyExecutionState.Builder;
import dji.common.mission.tapfly.TapFlyExecutionState;
import dji.common.mission.tapfly.TapFlyMission;
import dji.common.mission.tapfly.TapFlyMode;
import dji.common.mission.tapfly.Vector;
import dji.common.product.Model;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.DirectionUtils;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushPointState.PointMode;
import dji.midware.data.model.P3.DataEyeGetPushPointState;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataSingleVisualParam.ParamCmdId;
import dji.midware.data.model.P3.DataSingleVisualParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class TapFlyAbstraction extends BaseMissionAbstraction implements DJIParamAccessListener {
    private static final Model[] jDM;
    private static final Model[] jDN;
    private int jDO;
    private Builder jDP;
    private TapFlyMission jDQ;
    private RcModeChannel jDR;
    private TapFlyMode jDS;
    private static final int jDT;
    private boolean jDU;
    private Runnable jDV;
    private DJIError persistentError;
    private int sessionId;

    static {
    }

    private int GZ(int v) {
    }

    private float[] IIlllllllll(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
        return dataEyeGetPushException0.isInTapFly();
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
        if(!abstractionDataHolder0.equals(this.jCd)) {
            this.jCd = abstractionDataHolder0;
            MissionEventBus.getInstance().post(abstractionDataHolder0);
        }
    }

    private Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState dataEyeGetPushPointState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyMission tapFlyMission0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState dataEyeGetPushPointState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, DataEyeGetPushException dataEyeGetPushException0) {
    }

    private TapFlyExecutionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState dataEyeGetPushPointState0) {
        BypassDirection bypassDirection0 = BypassDirection.NONE;
        if(dataEyeGetPushPointState0.detourUp()) {
            bypassDirection0 = BypassDirection.OVER;
        }
        else if(dataEyeGetPushPointState0.detourRight()) {
            bypassDirection0 = BypassDirection.RIGHT;
        }
        else if(dataEyeGetPushPointState0.detourLeft()) {
            bypassDirection0 = BypassDirection.LEFT;
        }
        float[] arr_f = DirectionUtils.calculateCurrMovingDir(new float[]{dataEyeGetPushPointState0.getAxisX(), dataEyeGetPushPointState0.getAxisY(), dataEyeGetPushPointState0.getAxisZ()});
        if(arr_f[0] == -1.0f && arr_f[1] == -1.0f) {
            return null;
        }
        Builder tapFlyExecutionState$Builder0 = new Builder();
        tapFlyExecutionState$Builder0.bypassDirection(bypassDirection0).direction(new Vector(dataEyeGetPushPointState0.getAxisX(), dataEyeGetPushPointState0.getAxisY(), dataEyeGetPushPointState0.getAxisZ())).speed(dataEyeGetPushPointState0.getMaxSpeed()).imageLocation(new PointF(arr_f[0], arr_f[1]));
        if(!Double.isNaN(DataOsdGetPushCommon.getInstance().getYaw())) {
            double f = ((double)DataOsdGetPushCommon.getInstance().getYaw()) / 10.0;
            tapFlyExecutionState$Builder0.relativeHeading(((float)(Math.atan2(dataEyeGetPushPointState0.getAxisY(), dataEyeGetPushPointState0.getAxisX()) * 180.0 / 3.141593 - f)));
            return tapFlyExecutionState$Builder0.build();
        }
        tapFlyExecutionState$Builder0.relativeHeading(0.0f);
        return tapFlyExecutionState$Builder0.build();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.sessionId = v;
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, MissionState missionState0, MissionEvent missionEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction tapFlyAbstraction0, boolean z) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    private float bu(float f) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    private void dci() {
    }

    private void ddd() {
    }

    public TapFlyMode dde() {
    }

    private boolean ddf() {
        Model model0 = (Model)CacheHelper.AB("ModelName");
        Model[] arr_model = TapFlyAbstraction.jDM;
        for(int v = 0; v < arr_model.length; ++v) {
            if(model0 == arr_model[v]) {
                return true;
            }
        }
        return false;
    }

    private boolean ddg() {
    }

    private void ddh() {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.8 implements DJISetCallback {
            final TapFlyAbstraction jDW;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.8(TapFlyAbstraction tapFlyAbstraction0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private MissionState ddi() {
    }

    private boolean ddj() {
    }

    private boolean ddk() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState.getInstance()) != null;
    }

    public boolean ddl() {
    }

    private boolean ddm() {
    }

    private boolean ddn() {
    }

    private void ddo() {
    }

    private static int ddp() {
        return 0;
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
        this.jDP = null;
        this.stopListening();
    }

    public void getAutoFlightSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.4 implements DJIDataCallBack {
            final TapFlyAbstraction jDW;
            final DataSingleVisualParam jDY;
            final CompletionCallbackWith val$callback;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.4(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DataSingleVisualParam dataSingleVisualParam0) {
                TapFlyAbstraction.this = tapFlyAbstraction0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                this.jDY = dataSingleVisualParam0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void getHorizontalObstacleBypassEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.6 implements DJIDataCallBack {
            final TapFlyAbstraction jDW;
            final DataSingleVisualParam jDY;
            final CompletionCallbackWith val$callback;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.6(TapFlyAbstraction tapFlyAbstraction0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static void lambda$jO99uRO0FVeJ2NrZaB7Fc543nHo(TapFlyAbstraction tapFlyAbstraction0, int v, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static int lambda$zCt-SXriGOnoJHEVZ63obsCxOAc() {
        return 0;
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
        DJIError dJIError0;
        if(this.dbO().equals(MissionState.NOT_SUPPORTED)) {
            return;
        }
        this.dci();
        MissionState missionState0 = this.dbO();
        if(!missionState0.equals(MissionState.DISCONNECTED) && !missionState0.equals(MissionState.NOT_SUPPORTED) && !missionState0.equals(MissionState.RECOVERING)) {
            MissionState missionState1 = this.ddi();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1);
            TapFlyExecutionState tapFlyExecutionState0 = null;
            if(this.ddm()) {
                tapFlyExecutionState0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState.getInstance());
                dJIError0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPointState.getInstance());
            }
            else {
                dJIError0 = null;
            }
            TapFlyBuilder tapFlyAbstractionDataHolder$TapFlyBuilder0 = new TapFlyBuilder();
            if(dJIError0 != null) {
                tapFlyAbstractionDataHolder$TapFlyBuilder0.Kkkkkkkkkkkkk(dJIError0);
            }
            else if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1)) {
                tapFlyAbstractionDataHolder$TapFlyBuilder0.eV(tapFlyExecutionState0);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1, tapFlyAbstractionDataHolder$TapFlyBuilder0);
            if(this.dbO().equals(MissionState.EXECUTION_RESETTING)) {
                this.ddh();
            }
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPointState dataEyeGetPushPointState0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void resetHeading(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.FLY_USER_SPEED).setUserSpeed(f).start(new DJIDataCallBack(commonCallbacks$CompletionCallback0) {
            final TapFlyAbstraction jDW;
            final CompletionCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void setHorizontalObstacleBypassEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.5 implements DJIDataCallBack {
            final TapFlyAbstraction jDW;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.5(TapFlyAbstraction tapFlyAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void setupEnvironment(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0)) {
            return;
        }
        boolean z = CacheHelper.toBool(CacheHelper.AG("NoviceModeEnabled"));
        boolean z1 = CacheHelper.toBool(CacheHelper.AG("NavigationModeEnabled"));
        if(z) {
            DJISDKCache.getInstance().setValue(KeyHelper.getFlightControllerKey("NoviceModeEnabled"), Boolean.valueOf(false), new DJISetCallback(z1, commonCallbacks$CompletionCallback0) {
                final TapFlyAbstraction jDW;
                final boolean jDZ;
                final CompletionCallback val$callback;

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onSuccess() {
                }
            });
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(z1, commonCallbacks$CompletionCallback0);
    }

    private void startListening() {
    }

    public void startMission(TapFlyMission tapFlyMission0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.1 implements DJISetCallback {
            final TapFlyAbstraction jDW;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.1(TapFlyAbstraction tapFlyAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void stopListening() {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.2 implements DJISetCallback {
            final TapFlyAbstraction jDW;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.2(TapFlyAbstraction tapFlyAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.10 {
        static final int[] jDX;

        static {
            dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.10.jDX = new int[PointMode.values().length];
            try {
                dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.10.jDX[PointMode.HIDE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.10.jDX[PointMode.CANT_FLY.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.10.jDX[PointMode.FLYING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.9 implements Runnable {
        final TapFlyAbstraction jDW;

        dji.internal.mission.abstraction.tapfly.TapFlyAbstraction.9() {
            TapFlyAbstraction.this = tapFlyAbstraction0;
            super();
        }

        @Override
        public void run() {
            DataEyeGetPushException dataEyeGetPushException0 = DataEyeGetPushException.getInstance();
            DJIError dJIError0 = TapFlyAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction.this, dataEyeGetPushException0);
            if(DJIMissionError.STOPPED_BY_USER.equals(dJIError0)) {
                MissionState missionState0 = TapFlyAbstraction.this.dbO();
                if(MissionState.CAN_NOT_START.equals(missionState0)) {
                    TapFlyAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction.this, MissionState.IDLE, MissionEvent.EXECUTION_STOPPED);
                    TapFlyAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction.this);
                }
            }
            TapFlyAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapFlyAbstraction.this, false);
        }
    }

}

