package dji.internal.mission.abstraction.intelligenthotpoint;

import android.graphics.RectF;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.flightcontroller.flightassistant.IntelligentHotpointMissionMode;
import dji.common.flightcontroller.flightassistant.PoiException;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointExecutionData;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMission;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeGetPushPOIExecutionParams;
import dji.midware.data.model.P3.DataEyeGetPushPOITargetInformation;
import dji.midware.data.model.P3.DataEyeSetPOIParams.ParamType;
import dji.midware.data.model.P3.DataEyeSetPOIParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class IntelligentHotpointMissionAbstraction extends BaseMissionAbstraction implements DJIParamAccessListener {
    private static final int IDLE;
    private static final float MIN_VALUE_OFFSET;
    private static final int NONE;
    private static final int RUNNING;
    private static final int UNKNOWN;
    private static final int jDe;
    private static final int jDt;
    private static final int jDu;
    private static final int jDv;
    private static final int jDw;
    private IntelligentHotpointAbstractionCacheData jDx;
    private IntelligentHotpointExecutionData jDy;
    private boolean jDz;

    public void Wwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.jDz = false;
        if((Math.abs(this.jDx.dcR().getTargetHeight() - f) < 0.1f)) {
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.4 implements DJIDataCallBack {
            final IntelligentHotpointMissionAbstraction jDA;

            dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.4(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.3 implements DJIDataCallBack {
            final IntelligentHotpointMissionAbstraction jDA;

            dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.3(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.1 implements DJISetCallback {
            final IntelligentHotpointMissionAbstraction jDA;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.1(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.jDz = false;
        if((Math.abs(this.jDx.dcR().getTargetRadius() - f) < 0.1f)) {
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0) {
        if(dJISDKCacheParamValue0 != null && ((dJISDKCacheParamValue0.getData() instanceof IntelligentHotpointMissionMode))) {
            IntelligentHotpointMissionMode intelligentHotpointMissionMode0 = (IntelligentHotpointMissionMode)dJISDKCacheParamValue0.getData();
            if(intelligentHotpointMissionMode0 != IntelligentHotpointMissionMode.NONE && intelligentHotpointMissionMode0 != IntelligentHotpointMissionMode.UNKNOWN && (this.jDx != null && intelligentHotpointMissionMode0 != this.jDx.getMissionMode())) {
                this.jDx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intelligentHotpointMissionMode0);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.2 implements DJIDataCallBack {
            final IntelligentHotpointMissionAbstraction jDA;

            dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.2(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(!this.dcP()) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        new DataEyeSetPOIParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType.ORIENTATION).Wwwwwwwwwww(Integer.valueOf(v)).start(new DJIDataCallBack(commonCallbacks$CompletionCallback0) {
            final IntelligentHotpointMissionAbstraction jDA;
            final CompletionCallback val$callback;

            {
                IntelligentHotpointMissionAbstraction.this = intelligentHotpointMissionAbstraction0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    protected DJIMissionError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PoiException poiException0) {
    }

    protected MissionEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
        MissionState missionState1 = this.dbO();
        MissionEvent missionEvent0 = MissionEvent.UNKNOWN;
        if((missionState0.equals(MissionState.NOT_READY)) || (missionState0.equals(MissionState.READY_TO_START))) {
            if(missionState1.equals(missionState0)) {
                return MissionEvent.UNKNOWN;
            }
            switch(dataEyeGetPushPOIExecutionParams0.getException()) {
                case 0: 
                case 0xFF: {
                    break;
                }
                default: {
                    return MissionEvent.EXECUTION_INTERRUPTED;
                }
            }
        }
        if((missionState0.equals(MissionState.NOT_READY)) && (missionState1.equals(MissionState.READY_TO_START))) {
            missionEvent0 = MissionEvent.EXIT_POI_MODE;
        }
        if(missionState0.equals(MissionState.READY_TO_START)) {
            if(missionState1.equals(MissionState.NOT_READY)) {
                missionEvent0 = MissionEvent.ENTER_POI_MODE;
                goto label_14;
            }
            return MissionEvent.EXECUTION_STOPPED;
        }
    label_14:
        if(missionState1.equals(MissionState.SEND_TRACK_TARGET)) {
            return MissionEvent.RECOGNIZING_TARGET_STARTED;
        }
        if(missionState1.equals(MissionState.EXECUTION_PAUSING)) {
            return MissionEvent.EXECUTION_PAUSED;
        }
        if(missionState1.equals(MissionState.EXECUTION_STOPPING)) {
            return MissionEvent.EXECUTION_STOPPED;
        }
        if(missionState1.equals(MissionState.EXECUTION_RESUMING)) {
            return MissionEvent.EXECUTION_STARTED;
        }
        if((missionState0.equals(MissionState.RECOGNIZING_TARGET)) && !missionState1.equals(MissionState.RECOGNIZING_TARGET)) {
            missionEvent0 = MissionEvent.RECOGNIZING_TARGET_STARTED;
        }
        if((missionState0.equals(MissionState.WAITING_FOR_CONFIRMATION)) && !missionState1.equals(MissionState.WAITING_FOR_CONFIRMATION)) {
            missionEvent0 = MissionEvent.WAITING_FOR_CONFIRMATION;
        }
        if((missionState0.equals(MissionState.MEASURING_TARGET)) && !missionState1.equals(MissionState.MEASURING_TARGET)) {
            missionEvent0 = MissionEvent.MEASURING_TARGET_STARTED;
        }
        if(missionState0.equals(MissionState.EXECUTING)) {
            missionEvent0 = missionState1.equals(MissionState.EXECUTING) ? MissionEvent.EXECUTION_PROGRESS_UPDATE : MissionEvent.EXECUTION_STARTED;
        }
        return !missionState0.equals(MissionState.EXECUTION_PAUSED) || (missionState1.equals(MissionState.EXECUTION_PAUSED)) ? missionEvent0 : MissionEvent.EXECUTION_PAUSED;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    private void dcF() {
        if(DataEyeGetPushPOIExecutionParams.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataEyeGetPushPOIExecutionParams.getInstance());
        }
        if(DataEyeGetPushPOITargetInformation.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataEyeGetPushPOITargetInformation.getInstance());
        }
        if(DataOsdGetPushCommon.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOsdGetPushCommon.getInstance());
        }
    }

    public void dcI() {
    }

    protected boolean dcP() {
    }

    private static int dcU() {
        return 0;
    }

    private static int dcV() {
    }

    private static int dcW() {
        return 0;
    }

    private static int dcX() {
    }

    private static int dcY() {
    }

    private static int dcZ() {
    }

    private MissionState dcj() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    private void init() {
    }

    private boolean isValidParameters(IntelligentHotpointMission intelligentHotpointMission0) {
    }

    public static int lambda$5_Ty9aRRp1_v_JHjkdBzcLoifV0() {
    }

    public static void lambda$C1-PMB4hNEJSFkmBDHfy42_v70U(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        intelligentHotpointMissionAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(f, commonCallbacks$CompletionCallback0);
    }

    public static int lambda$DVBsM2RUukxo7ZrTFIfQEY26F6c() {
    }

    public static int lambda$OY7hO9jZDoTeU3PGh1EBauuDSTs() {
        return 0;
    }

    public static void lambda$Svou-MnnthaSZpAiElXJSwdtPCU(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static int lambda$Tps1fIEaPBQD8Ksbb0_kALDmM_U() {
    }

    public static void lambda$aJJ4kceISVJEUIseW7ELZevtZ5s(IntelligentHotpointMissionAbstraction intelligentHotpointMissionAbstraction0, float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static int lambda$tzztiunxAdBwh2e4KwKf_YL0n2c() {
    }

    public static int lambda$xK21ob_JwVE5R93ibH4WOt7hcKU() {
        return 0;
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        if(dataOsdGetPushCommon0.isGetted()) {
            IntelligentHotpointAbstractionCacheData intelligentHotpointAbstractionCacheData0 = this.jDx;
            if(intelligentHotpointAbstractionCacheData0 != null) {
                if(intelligentHotpointAbstractionCacheData0.dcA() != null && this.jDx.dcA() != dataOsdGetPushCommon0.getModeChannel()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.NOT_READY, MissionEvent.RC_MODE_CHANGED);
                }
                this.jDx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushCommon0.getModeChannel());
                this.dcI();
            }
        }
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheKey0.dXy().equals("ModelName")) {
            if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
                this.dcI();
            }
            else {
                this.reset();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.DISCONNECTED, MissionEvent.DISCONNECTED);
            }
        }
        if(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) {
            if(dJISDKCacheKey0.dXy().equals("IsPOI2Enabled")) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheParamValue1);
            }
            if(dJISDKCacheKey0.dXy().equals("POI_MISSION_MODE")) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheParamValue1);
            }
        }
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void reset() {
        this.jDx.reset();
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void setupEnvironment(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListen() {
    }

    public void startMission(IntelligentHotpointMission intelligentHotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction.6 {
        static final int[] jDB;

        static {
        }
    }

}

