package dji.sdk.mission.activetrack;

import android.os.Handler;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.StateHelper;
import dji.common.mission.activetrack.ActiveTrackMission;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.mission.activetrack.ActiveTrackState;
import dji.common.mission.activetrack.ActiveTrackTrackingState;
import dji.common.mission.activetrack.QuickShotMode;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.activetrack.ActiveTrackAbstraction;
import dji.internal.mission.abstraction.activetrack.ActiveTrackAbstractionDataHolder;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.rx.Subscription;
import java.util.Map;

public class ActiveTrackOperator {
    private static final int MAIN_CAMERA_INDEX;
    private static final int START_TRACKING_DELAY_TIME;
    private ActiveTrackAbstraction activeTrackAbstraction;
    private Handler handler;
    private Subscription internalSubscription;
    private Map listenerSubscriptionMap;
    private CompletionCallback startTrackingCompletionCallback;
    private Runnable startingTrackingListerningRunnable;

    public void acceptConfirmation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static CompletionCallback access$000(ActiveTrackOperator activeTrackOperator0) {
    }

    static CompletionCallback access$002(ActiveTrackOperator activeTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static DJIError access$100(ActiveTrackOperator activeTrackOperator0) {
    }

    public void addListener(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0) {
    }

    private DJIError canSetAutoSensingEnabled() {
        if(!this.isAutoSensingSupported()) {
            return DJIMissionError.COMMON_UNSUPPORTED;
        }
        ActiveTrackState activeTrackState0 = StateHelper.convertToActiveTrackPublicState(this.activeTrackAbstraction.dbO());
        if(activeTrackState0 != ActiveTrackState.RECOVERING && activeTrackState0 != ActiveTrackState.DISCONNECTED) {
            return !this.isFlying() ? DJIMissionError.POINTING_AIRCRAFT_NOT_IN_THE_AIR : null;
        }
        return DJIMissionError.COMMON_DISCONNECTED;
    }

    private boolean canStartQuickShot() {
    }

    public DJIError canStartTracking(ActiveTrackMission activeTrackMission0) {
    }

    private DJIError canSwitchMode(ActiveTrackMode activeTrackMode0) {
    }

    private DJIError deductErrorForStartTrackingFromCurrentState() {
        ActiveTrackState activeTrackState0 = StateHelper.convertToActiveTrackPublicState(this.activeTrackAbstraction.dbO());
        if(!activeTrackState0.equals(ActiveTrackState.DISCONNECTED) && !activeTrackState0.equals(ActiveTrackState.RECOVERING)) {
            if(activeTrackState0 == ActiveTrackState.NOT_SUPPORT) {
                return DJIError.COMMON_UNSUPPORTED;
            }
            if(!this.isGestureModeEnabled() && !activeTrackState0.equals(ActiveTrackState.DETECTING_HUMAN) && !activeTrackState0.equals(ActiveTrackState.CANNOT_START)) {
                if(!this.isAutoSensingSupported() && (this.activeTrackAbstraction.dcp())) {
                    return DJIMissionError.COMMON_SYSTEM_BUSY;
                }
                return !this.isAutoSensingSupported() || !ActiveTrackAbstraction.dcv() ? null : DJIMissionError.COMMON_SYSTEM_BUSY;
            }
            return DJIError.COMMON_EXECUTION_FAILED;
        }
        return DJIError.COMMON_DISCONNECTED;
    }

    public void destroy() {
    }

    public void disableAutoSensing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean doesProductSupportActiveTrackMode(ActiveTrackMode activeTrackMode0) {
    }

    public void enableAutoSensing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void enableAutoSensingForQuickShot(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void getCircularSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public ActiveTrackState getCurrentState() {
        return StateHelper.convertToActiveTrackPublicState(this.activeTrackAbstraction.dbO());
    }

    public void getRetreatEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.activeTrackAbstraction.getRetreatEnabled(commonCallbacks$CompletionCallbackWith0);
    }

    public boolean isAutoSensingEnabled() {
    }

    public boolean isAutoSensingForQuickShotEnabled() {
    }

    public boolean isAutoSensingSupported() {
    }

    private boolean isFlying() {
        return CacheHelper.toBool(CacheHelper.AG("IsFlying"));
    }

    public boolean isGestureModeEnabled() {
        return this.isGestureModeSupported() ? DataEyeGetPushException.getInstance().isMovingObjectDetectEnable() : false;
    }

    private boolean isGestureModeSupported() {
    }

    public void lambda$addListener$1$ActiveTrackOperator(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0, ActiveTrackAbstractionDataHolder activeTrackAbstractionDataHolder0) {
    }

    static void lambda$notifyListener$2(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0, AbstractionDataHolder abstractionDataHolder0) {
        activeTrackMissionOperatorListener0.onUpdate(new ActiveTrackMissionEvent(StateHelper.convertToActiveTrackPublicState(abstractionDataHolder0.dbI()), StateHelper.convertToActiveTrackPublicState(abstractionDataHolder0.dbJ()), abstractionDataHolder0.getError(), null));
    }

    static void lambda$notifyListener$3(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0, AbstractionDataHolder abstractionDataHolder0) {
        activeTrackMissionOperatorListener0.onUpdate(new ActiveTrackMissionEvent(StateHelper.convertToActiveTrackPublicState(abstractionDataHolder0.dbI()), StateHelper.convertToActiveTrackPublicState(abstractionDataHolder0.dbJ()), abstractionDataHolder0.getError(), ((ActiveTrackTrackingState)abstractionDataHolder0.dbL())));
    }

    public void lambda$startListening$0$ActiveTrackOperator(ActiveTrackAbstractionDataHolder activeTrackAbstractionDataHolder0) {
        if(this.startTrackingCompletionCallback != null && (this.activeTrackAbstraction.dcp())) {
            CompletionCallback commonCallbacks$CompletionCallback0 = this.startTrackingCompletionCallback;
            this.startTrackingCompletionCallback = null;
            this.handler.removeCallbacks(this.startingTrackingListerningRunnable);
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
        }
    }

    public void lambda$startTracking$4$ActiveTrackOperator(CompletionCallback commonCallbacks$CompletionCallback0, ActiveTrackMission activeTrackMission0, DJIError dJIError0) {
        if(dJIError0 != null) {
            MissionAnalytics.vL(dJIError0.getDescription());
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
            return;
        }
        if(activeTrackMission0.getMode() == ActiveTrackMode.QUICK_SHOT) {
            this.setCameraMode();
        }
        if(this.activeTrackAbstraction.dcp()) {
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
            return;
        }
        this.startTrackingCompletionCallback = commonCallbacks$CompletionCallback0;
        this.setupStartTrackingTimer();
    }

    public void lambda$switchMode$5$ActiveTrackOperator(ActiveTrackMode activeTrackMode0, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void notifyListener(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0, AbstractionDataHolder abstractionDataHolder0) {
        if(abstractionDataHolder0.dbL() == null) {
            CallbackThreadMgr.post(new -..Lambda.ActiveTrackOperator.c5Joj8YriMwAKK8t33_30CbctjA(activeTrackMissionOperatorListener0, abstractionDataHolder0));
            return;
        }
        if((abstractionDataHolder0.dbL() instanceof ActiveTrackTrackingState)) {
            CallbackThreadMgr.post(new -..Lambda.ActiveTrackOperator.bFdnXzlXzo__kmpeRfQDcQYogN4(activeTrackMissionOperatorListener0, abstractionDataHolder0));
        }
    }

    public void rejectConfirmation(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.activeTrackAbstraction.rejectConfirmation(commonCallbacks$CompletionCallback0);
    }

    public void removeAllListeners() {
    }

    public void removeListener(ActiveTrackMissionOperatorListener activeTrackMissionOperatorListener0) {
    }

    private void setCameraMode() {
        if(((CameraMode)CacheHelper.AC("Mode")) != CameraMode.RECORD_VIDEO) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Mode", CameraMode.RECORD_VIDEO, null);
        }
    }

    public void setCircularSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setGestureModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRecommendedConfiguration(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.activeTrackAbstraction.setRecommendedConfiguration(commonCallbacks$CompletionCallback0);
    }

    public void setRetreatEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void setupStartTrackingTimer() {
    }

    public void startAutoSensingMission(ActiveTrackMission activeTrackMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(!this.isAutoSensingSupported()) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.COMMON_UNSUPPORTED);
            return;
        }
        if(activeTrackMission0 != null && activeTrackMission0.getMode() == ActiveTrackMode.QUICK_SHOT) {
            if(!this.canStartQuickShot()) {
                CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.COMMON_SYSTEM_BUSY);
                return;
            }
            this.setCameraMode();
        }
        this.activeTrackAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activeTrackMission0, commonCallbacks$CompletionCallback0);
    }

    private void startListening() {
    }

    public void startTracking(ActiveTrackMission activeTrackMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(activeTrackMission0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            return;
        }
        MissionAnalytics.cWU();
        if(this.startTrackingCompletionCallback != null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.COMMON_SYSTEM_BUSY);
            MissionAnalytics.vL("The system is too busy to execute the action");
            return;
        }
        DJIError dJIError0 = this.canStartTracking(activeTrackMission0);
        if(dJIError0 != null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
            MissionAnalytics.vL(dJIError0.getDescription());
            return;
        }
        this.activeTrackAbstraction.startTracking(activeTrackMission0, new -..Lambda.ActiveTrackOperator.vdvzNFh4PeVSDM6Oy4tvI5lxxiE(this, commonCallbacks$CompletionCallback0, activeTrackMission0));
    }

    public void stopAircraftFollowing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void stopListening() {
    }

    public void stopTracking(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.activeTrackAbstraction.stopTracking(commonCallbacks$CompletionCallback0);
        MissionAnalytics.cWV();
    }

    public void switchMode(ActiveTrackMode activeTrackMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void switchQuickShotMode(QuickShotMode quickShotMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.mission.activetrack.ActiveTrackOperator.1 implements Runnable {
        dji.sdk.mission.activetrack.ActiveTrackOperator.1(ActiveTrackOperator activeTrackOperator0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.sdk.mission.activetrack.ActiveTrackOperator.2 {
        static final int[] $SwitchMap$dji$common$mission$activetrack$ActiveTrackMode;

        static {
        }
    }

}

