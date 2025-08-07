package dji.sdk.mission.tapfly;

import android.os.Handler;
import dji.common.bus.MissionEventBus;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.tapfly.TapFlyMission;
import dji.common.mission.tapfly.TapFlyMissionState;
import dji.common.mission.tapfly.TapFlyMode;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.mission.abstraction.tapfly.TapFlyAbstraction;
import dji.internal.mission.abstraction.tapfly.TapFlyAbstractionDataHolder;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TapFlyMissionOperator implements DJIParamAccessListener {
    private static final int START_MISSION_DELAY_TIME_FOR_CHECKING_IN_MS;
    private CompletionCallback cacheCallback;
    private Handler handler;
    private Subscription internalSubscription;
    private Boolean isAvoidanceEnabled;
    private Map listenerToSubscriptionMap;
    private DJIError persistentError;
    private Runnable runnable;
    private TapFlyAbstraction tapFlyAbstraction;
    private TapFlyMissionState tapFlyMissionState;
    private TapFlyMode tapFlyMode;

    static void access$000(TapFlyMissionOperator tapFlyMissionOperator0, TapFlyMission tapFlyMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        tapFlyMissionOperator0.internalStartMission(tapFlyMission0, commonCallbacks$CompletionCallback0);
    }

    static CompletionCallback access$100(TapFlyMissionOperator tapFlyMissionOperator0) {
    }

    static CompletionCallback access$102(TapFlyMissionOperator tapFlyMissionOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void addListener(TapFlyMissionOperatorListener tapFlyMissionOperatorListener0) {
        if(tapFlyMissionOperatorListener0 != null) {
            -..Lambda.TapFlyMissionOperator.0RvXbHiMYoBvYN0HUWckE22eoYM -$$Lambda$TapFlyMissionOperator$0RvXbHiMYoBvYN0HUWckE22eoYM0 = new -..Lambda.TapFlyMissionOperator.0RvXbHiMYoBvYN0HUWckE22eoYM(tapFlyMissionOperatorListener0);
            this.listenerToSubscriptionMap.put(tapFlyMissionOperatorListener0, MissionEventBus.getInstance().serializedRegister(TapFlyAbstractionDataHolder.class).observeOn(Schedulers.computation()).subscribe(-$$Lambda$TapFlyMissionOperator$0RvXbHiMYoBvYN0HUWckE22eoYM0));
        }
    }

    private DJIError canStartTapFly(TapFlyMission tapFlyMission0) {
    }

    private void cleanupStartTrackingTimerIfNeeded(DJIError dJIError0) {
    }

    private DJIError deductErrorForStartTapFlyFromCurrentState() {
    }

    public void destroy() {
    }

    public void getAutoFlightSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.tapFlyAbstraction.getAutoFlightSpeed(commonCallbacks$CompletionCallbackWith0);
    }

    public void getHorizontalObstacleBypassEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.tapFlyAbstraction.getHorizontalObstacleBypassEnabled(commonCallbacks$CompletionCallbackWith0);
    }

    public TapFlyMode getTapFlyMode() {
    }

    private void internalStartMission(TapFlyMission tapFlyMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean isMissionValid(TapFlyMission tapFlyMission0) {
        return tapFlyMission0 == null ? false : tapFlyMission0.speed >= 0.0f && tapFlyMission0.speed <= 10.0f && tapFlyMission0.target != null && tapFlyMission0.target.x >= 0.0f && tapFlyMission0.target.y >= 0.0f && ((double)tapFlyMission0.target.x) <= 1.0 && ((double)tapFlyMission0.target.y) <= 1.0;
    }

    static void lambda$addListener$2(TapFlyMissionOperatorListener tapFlyMissionOperatorListener0, TapFlyAbstractionDataHolder tapFlyAbstractionDataHolder0) {
    }

    public void lambda$internalStartMission$3$TapFlyMissionOperator(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static void lambda$null$1(TapFlyMissionOperatorListener tapFlyMissionOperatorListener0, TapFlyMissionEvent tapFlyMissionEvent0) {
    }

    public void lambda$startListening$0$TapFlyMissionOperator(TapFlyAbstractionDataHolder tapFlyAbstractionDataHolder0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void removeAllListeners() {
        for(Object object0: this.listenerToSubscriptionMap.values()) {
            Subscription subscription0 = (Subscription)object0;
            if(subscription0.isUnsubscribed()) {
                continue;
            }
            subscription0.unsubscribe();
        }
        this.listenerToSubscriptionMap = new ConcurrentHashMap();
    }

    public void removeListener(TapFlyMissionOperatorListener tapFlyMissionOperatorListener0) {
    }

    public void resetHeading(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.tapFlyAbstraction.setAutoFlightSpeed(f, commonCallbacks$CompletionCallback0);
    }

    public void setHorizontalObstacleBypassEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setupEnvironment(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListening() {
    }

    public void startMission(TapFlyMission tapFlyMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        MissionAnalytics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(tapFlyMission0);
        if(tapFlyMission0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            MissionAnalytics.vQ(DJIMissionError.NULL_MISSION.getDescription());
            return;
        }
        if(!this.tapFlyAbstraction.dbO().equals(TapFlyMissionState.IDLE)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.COMMON_EXECUTION_FAILED);
            MissionAnalytics.vQ(DJIMissionError.COMMON_EXECUTION_FAILED.getDescription());
            return;
        }
        Boolean boolean0 = this.isAvoidanceEnabled;
        if(boolean0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            MissionAnalytics.vQ("The execution could not be executed.");
            return;
        }
        if(CacheHelper.toBool(boolean0)) {
            this.internalStartMission(tapFlyMission0, commonCallbacks$CompletionCallback0);
            return;
        }
        DJISDKCache.getInstance().setValue(KeyHelper.getIntelligentFlightAssistantKey("ActiveAvoidanceEnabled"), Boolean.valueOf(true), new DJISetCallback(tapFlyMission0, commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;
            final TapFlyMission val$mission;

            {
                TapFlyMissionOperator.this = tapFlyMissionOperator0;
                this.val$mission = tapFlyMission0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    private void stopListening() {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.tapFlyAbstraction.stopMission(commonCallbacks$CompletionCallback0);
        MissionAnalytics.cXl();
    }

    class dji.sdk.mission.tapfly.TapFlyMissionOperator.2 implements Runnable {
        dji.sdk.mission.tapfly.TapFlyMissionOperator.2() {
            TapFlyMissionOperator.this = tapFlyMissionOperator0;
            super();
        }

        @Override
        public void run() {
        }
    }

}

