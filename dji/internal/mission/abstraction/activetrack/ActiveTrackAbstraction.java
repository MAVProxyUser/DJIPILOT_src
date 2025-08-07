package dji.internal.mission.abstraction.activetrack;

import android.graphics.RectF;
import dji.common.bus.MissionEventBus;
import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.activetrack.ActiveTrackCannotConfirmReason;
import dji.common.mission.activetrack.ActiveTrackMission;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.mission.activetrack.ActiveTrackState;
import dji.common.mission.activetrack.ActiveTrackTargetState;
import dji.common.mission.activetrack.ActiveTrackTargetType;
import dji.common.mission.activetrack.ActiveTrackTrackingState;
import dji.common.mission.activetrack.QuickShotMode;
import dji.common.product.Model;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataEyeGetPushException.TrackExceptionStatus;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingInformation;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingState;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TargetObjType;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TrackException;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TrackMode;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataSingleSetTrackSelect;
import dji.midware.data.model.P3.DataSingleVisualParam.TrackingMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJISetCallback;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ActiveTrackAbstraction extends BaseMissionAbstraction {
    class ConfirmTrackingRunnable implements Runnable {
        private final boolean byY;
        private final ArrayList indexes;
        final ActiveTrackAbstraction jCA;
        private final DJIDataCallBack jCK;
        private final QuickShotMode quickShotMode;

        public ConfirmTrackingRunnable(ActiveTrackAbstraction activeTrackAbstraction0, boolean z, QuickShotMode quickShotMode0, ArrayList arrayList0, DJIDataCallBack dJIDataCallBack0) {
        }

        @Override
        public void run() {
        }
    }

    class RecommendedConfigurationRunnable implements Runnable {
        private CompletionCallback callback;
        final ActiveTrackAbstraction jCA;
        private int jCL;
        private DJIError jCM;
        private long jCN;
        private DJISetCallback jCO;
        private int result;

        public RecommendedConfigurationRunnable(ActiveTrackAbstraction activeTrackAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecommendedConfigurationRunnable activeTrackAbstraction$RecommendedConfigurationRunnable0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecommendedConfigurationRunnable activeTrackAbstraction$RecommendedConfigurationRunnable0, DJIError dJIError0) {
        }

        @Override
        public void run() {
        }

        class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.RecommendedConfigurationRunnable.1 implements DJISetCallback {
            final RecommendedConfigurationRunnable jCP;

            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.RecommendedConfigurationRunnable.1() {
                RecommendedConfigurationRunnable.this = activeTrackAbstraction$RecommendedConfigurationRunnable0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                synchronized(this) {
                    RecommendedConfigurationRunnable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecommendedConfigurationRunnable.this);
                    RecommendedConfigurationRunnable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecommendedConfigurationRunnable.this, dJIError0);
                    return;
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private static final int jCt;
    private static final int jCu;
    private static final Model[] jCv;
    private static final Model[] jCw;
    private static final Model[] jCx;
    private boolean jCy;
    private int jCz;
    private ActiveTrackMode mode;
    private DJIError persistentError;
    private QuickShotMode quickShotMode;

    static {
    }

    public ActiveTrackAbstraction() {
        this.jCz = 0;
        this.startListen();
        this.dci();
    }

    private ActiveTrackTargetState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    private ActiveTrackTrackingState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
        return dataEyeGetPushException0.isMovingObjectDetectEnable();
    }

    private DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackExceptionStatus dataEyeGetPushException$TrackExceptionStatus0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    private ActiveTrackCannotConfirmReason Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackException dataEyeGetPushTrackStatus$TrackException0) {
    }

    private ActiveTrackTrackingState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushMultiTrackingInformation dataEyeGetPushMultiTrackingInformation0) {
    }

    protected TrackingMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0) {
        switch(dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[activeTrackMode0.ordinal()]) {
            case 1: {
                return TrackingMode.HEADLESS_FOLLOW;
            }
            case 2: {
                return ((Model)CacheHelper.AB("ModelName")) == Model.MAVIC_AIR ? TrackingMode.SPOTLIGHT : TrackingMode.HEAD_LOCK;
            }
            case 3: {
                return TrackingMode.WATCH_TARGET;
            }
            case 4: {
                return TrackingMode.WATCH_TARGET;
            }
            case 5: {
                return TrackingMode.FIXED_ANGLE;
            }
            case 6: {
                return TrackingMode.QUICK_MOVIE;
            }
            default: {
                return TrackingMode.HEADLESS_FOLLOW;
            }
        }
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushMultiTrackingState dataEyeGetPushMultiTrackingState0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    private ActiveTrackTargetState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackMode dataEyeGetPushTrackStatus$TrackMode0) {
    }

    private ActiveTrackTargetType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TargetObjType dataEyeGetPushTrackStatus$TargetObjType0) {
    }

    private ActiveTrackTrackingState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushMultiTrackingInformation dataEyeGetPushMultiTrackingInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0, QuickShotMode quickShotMode0, ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.2 implements DJIDataCallBack {
            final ActiveTrackAbstraction jCA;
            final QuickShotMode jCB;
            final ArrayList jCC;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.2(ActiveTrackAbstraction activeTrackAbstraction0, QuickShotMode quickShotMode0, ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIDataCallBack dJIDataCallBack0 = CallbackUtils.getDJIDataCallback(this.val$callback);
                BackgroundLooper.postDelayed(new ConfirmTrackingRunnable(this.jCA, true, this.jCB, this.jCC, dJIDataCallBack0), 2000L);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0, short v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.3 implements DJIDataCallBack {
            final ActiveTrackAbstraction jCA;
            final short jCD;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.3(ActiveTrackAbstraction activeTrackAbstraction0, short v, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackAbstraction activeTrackAbstraction0, boolean z, QuickShotMode quickShotMode0, ArrayList arrayList0, DJIDataCallBack dJIDataCallBack0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, QuickShotMode quickShotMode0, DJIDataCallBack dJIDataCallBack0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, QuickShotMode quickShotMode0, ArrayList arrayList0, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.4 implements DJIDataCallBack {
            final ActiveTrackAbstraction jCA;
            final ArrayList jCC;
            final DJIDataCallBack jkz;

            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.4(ActiveTrackAbstraction activeTrackAbstraction0, ArrayList arrayList0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackExceptionStatus dataEyeGetPushException$TrackExceptionStatus0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushException dataEyeGetPushException0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackException dataEyeGetPushTrackStatus$TrackException0) {
        switch(dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[dataEyeGetPushTrackStatus$TrackException0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return false;
            }
            default: {
                return true;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMission activeTrackMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    public void acceptConfirmation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    private void dch() {
    }

    private void dci() {
    }

    private MissionState dcj() {
    }

    private boolean dck() {
    }

    private boolean dcl() {
    }

    private boolean dcm() {
    }

    private boolean dcn() {
    }

    private boolean dco() {
    }

    public boolean dcp() {
    }

    private boolean dcq() {
    }

    private ActiveTrackMode dcr() {
    }

    private boolean dcs() {
    }

    private static boolean dct() {
    }

    private static boolean dcu() {
    }

    public static boolean dcv() {
    }

    public static boolean dcw() {
    }

    public ActiveTrackMode dcx() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    public void getCircularSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getRetreatEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private static boolean isMultiQuickShotEnabled() {
        return CacheHelper.toBool(CacheHelper.AI("IsMultiQuickShotEnabled"));
    }

    private static boolean isMultiTrackingEnabled() {
    }

    private boolean isRectDimissionValid(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingInformation dataEyeGetPushMultiTrackingInformation0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
        if(this.dbO() == MissionState.NOT_SUPPORTED) {
            return;
        }
        this.dci();
        MissionState missionState0 = this.dbO();
        if(missionState0 != MissionState.RECOVERING && missionState0 != ActiveTrackState.DISCONNECTED && missionState0 != MissionState.NOT_SUPPORTED) {
            MissionState missionState1 = this.dcj();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1);
            this.dch();
            ActiveTrackTrackingState activeTrackTrackingState0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushTrackStatus0);
            DJIError dJIError0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushTrackStatus0);
            if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1) || (this.dcq())) {
                activeTrackTrackingState0 = null;
            }
            ActiveTrackBuilder activeTrackAbstractionDataHolder$ActiveTrackBuilder0 = new ActiveTrackBuilder();
            activeTrackAbstractionDataHolder$ActiveTrackBuilder0.Kkkkkkkkkkkkk(dJIError0);
            activeTrackAbstractionDataHolder$ActiveTrackBuilder0.eV(activeTrackTrackingState0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1, activeTrackAbstractionDataHolder$ActiveTrackBuilder0);
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void rejectConfirmation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void reset() {
    }

    public void setCircularSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.1 implements DJISetCallback {
            final ActiveTrackAbstraction jCA;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.1(ActiveTrackAbstraction activeTrackAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setGestureModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRecommendedConfiguration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRetreatEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListen() {
        DJIEventBusUtil.register(this);
    }

    public void startTracking(ActiveTrackMission activeTrackMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        RectF rectF0;
        if(!this.dcl() && !this.dbO().equals(MissionState.IDLE)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        if((this.dcl()) && !this.dbO().equals(MissionState.IDLE) && !this.dbO().equals(MissionState.AUTO_SENSING) && !this.dbO().equals(MissionState.WAITING_FOR_SELECT) && !this.dbO().equals(MissionState.AUTO_SENSING_FOR_QUICK_SHOT)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        if(activeTrackMission0 != null && activeTrackMission0.getTargetRect() != null) {
            if(activeTrackMission0.getTargetRect().width() == 0.0f) {
                rectF0 = new RectF(activeTrackMission0.getTargetRect().centerX(), activeTrackMission0.getTargetRect().centerY(), activeTrackMission0.getTargetRect().centerX(), activeTrackMission0.getTargetRect().centerY());
            }
            else if(activeTrackMission0.getTargetRect().height() == 0.0f) {
                rectF0 = new RectF(activeTrackMission0.getTargetRect().centerX(), activeTrackMission0.getTargetRect().centerY(), activeTrackMission0.getTargetRect().centerX(), activeTrackMission0.getTargetRect().centerY());
            }
            else {
                rectF0 = activeTrackMission0.getTargetRect();
            }
            this.jCz = activeTrackMission0.getTargetIndex();
            if(activeTrackMission0.getMode() == ActiveTrackMode.QUICK_SHOT) {
                if(activeTrackMission0.getQuickShotMode() != null && activeTrackMission0.getQuickShotMode() != QuickShotMode.UNKNOWN) {
                    this.quickShotMode = activeTrackMission0.getQuickShotMode();
                    new DataSingleSetTrackSelect().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activeTrackMission0.getMode())).Wwwwwwwwwwwwwwww(rectF0.centerX(), rectF0.centerY(), rectF0.width(), rectF0.height()).Kkkkkkkkkkkkkkkkkkkkkk(((short)activeTrackMission0.getTargetIndex())).tY(activeTrackMission0.getMode() == ActiveTrackMode.SPOTLIGHT_HEAT_POINT).start(CallbackUtils.getDJIDataCallback(commonCallbacks$CompletionCallback0));
                    return;
                }
                CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_ILLEGAL);
                return;
            }
            new DataSingleSetTrackSelect().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activeTrackMission0.getMode())).Wwwwwwwwwwwwwwww(rectF0.centerX(), rectF0.centerY(), rectF0.width(), rectF0.height()).Kkkkkkkkkkkkkkkkkkkkkk(((short)activeTrackMission0.getTargetIndex())).tY(activeTrackMission0.getMode() == ActiveTrackMode.SPOTLIGHT_HEAT_POINT).start(CallbackUtils.getDJIDataCallback(commonCallbacks$CompletionCallback0));
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    public void stopAircraftFollowing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void stopListen() {
    }

    public void stopTracking(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void switchMode(ActiveTrackMode activeTrackMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void switchQuickShotMode(QuickShotMode quickShotMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5 {
        static final int[] $SwitchMap$dji$common$mission$activetrack$ActiveTrackMode;
        static final int[] jCE;
        static final int[] jCF;
        static final int[] jCG;
        static final int[] jCH;
        static final int[] jCI;
        static final int[] jCJ;

        static {
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ = new int[TargetObjType.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.UNKNOWN.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.ANIMAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.PERSON.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.CAR.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.VAN.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.BIKE.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.BOAT.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCJ[TargetObjType.HOT_POINT.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI = new int[TrackMode.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI[TrackMode.NORMAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI[TrackMode.WEAK.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI[TrackMode.TRACKING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI[TrackMode.CONFIRM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCI[TrackMode.DETECT_AFTER_LOST.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH = new int[TrackingMode.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.HEADLESS_FOLLOW.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.HEAD_LOCK.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.SPOTLIGHT.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.FIXED_ANGLE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.WATCH_TARGET.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCH[TrackingMode.QUICK_MOVIE.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode = new int[ActiveTrackMode.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.TRACE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.SPOTLIGHT.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.SPOTLIGHT_PRO.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.SPOTLIGHT_HEAT_POINT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.PROFILE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.$SwitchMap$dji$common$mission$activetrack$ActiveTrackMode[ActiveTrackMode.QUICK_SHOT.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG = new int[TrackExceptionStatus.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.LOST_TIMEOUT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.INVALID_SPEED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.NONE_IMAGE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.LOW_FRAME.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.NFZ.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.RCCONN_TIMEOUT.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.APPCONN_TIMEOUT.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.LOST_CONTROL.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.APP_STOP.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.EXIT_BYSELF.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.TOO_SMALL.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.TOO_LARGE.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.NO_DETECT.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCG[TrackExceptionStatus.PITCH_LOW.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF = new int[TrackException.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.NONE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.LOW_DETECT.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.APP_HALT.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.TOO_HIGH.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.OBSTACLE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.PITCH_LOW.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.TOO_FAR.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.DRONE_TOO_HIGH.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.DRONE_TOO_LOW.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCF[TrackException.RADAR_FAILED.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE = new int[QuickShotMode.values().length];
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.UNKNOWN.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.DRONIE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.CIRCLE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.HELIX.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.ROCKET.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.BOOMERANG.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction.5.jCE[QuickShotMode.DOLLY_ZOOM.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

