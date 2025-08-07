package dji.sdk.mission.hotpoint;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.hotpoint.HotpointMission;
import dji.common.mission.hotpoint.HotpointMissionEvent.Builder;
import dji.common.mission.hotpoint.HotpointMissionState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.mission.abstraction.hotpoint.HotpointAbstractionDataHolder;
import dji.internal.mission.abstraction.hotpoint.HotpointMissionAbstraction;
import dji.thirdparty.rx.Subscription;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public class HotpointMissionOperator {
    private final long DEFAULT_TIMEOUT_FOR_NAVIGATION;
    private HotpointMissionAbstraction abstraction;
    private HotpointMission hotPointMission;
    private final Map listenerToSubscriptionMap;

    static HotpointMission access$000(HotpointMissionOperator hotpointMissionOperator0) {
    }

    static HotpointMission access$002(HotpointMissionOperator hotpointMissionOperator0, HotpointMission hotpointMission0) {
    }

    static HotpointMissionAbstraction access$100(HotpointMissionOperator hotpointMissionOperator0) {
    }

    public void addListener(HotpointMissionOperatorListener hotpointMissionOperatorListener0) {
    }

    private DJIError checkPrerequisite() {
    }

    public void destroy() {
        this.abstraction.destroy();
        this.hotPointMission = null;
        this.removeAllListeners();
    }

    public HotpointMissionState getCurrentState() {
    }

    public void getExecutingMission(HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.hotpoint.HotpointMissionOperator.2 implements CompletionCallback {
            final CompletionCallback val$callback;
            final HotpointMission val$mission;

            dji.sdk.mission.hotpoint.HotpointMissionOperator.2(HotpointMissionOperator hotpointMissionOperator0, HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    public static void getMaxAngularVelocityForRadius(double f, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private boolean isValidParameters(HotpointMission hotpointMission0) {
    }

    public void lambda$addListener$3$HotpointMissionOperator(HotpointMissionOperatorListener hotpointMissionOperatorListener0, HotpointAbstractionDataHolder hotpointAbstractionDataHolder0) {
    }

    static void lambda$notifyListener$0(HotpointMissionOperatorListener hotpointMissionOperatorListener0, DJIError dJIError0) {
    }

    static void lambda$notifyListener$1(HotpointMissionOperatorListener hotpointMissionOperatorListener0) {
    }

    static void lambda$notifyListener$2(HotpointMissionOperatorListener hotpointMissionOperatorListener0, Builder hotpointMissionEvent$Builder0) {
    }

    public void lambda$setAngularVelocity$4$HotpointMissionOperator(float f, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.hotPointMission.setAngularVelocity(f);
            CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
    }

    public void lambda$setRadius$5$HotpointMissionOperator(float f, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void notifyListener(HotpointMissionOperatorListener hotpointMissionOperatorListener0, HotpointAbstractionDataHolder hotpointAbstractionDataHolder0) {
    }

    public void pause(CompletionCallback commonCallbacks$CompletionCallback0) {
        MissionAnalytics.cXa();
        this.abstraction.pauseMission(commonCallbacks$CompletionCallback0);
    }

    public void removeAllListeners() {
        if(this.listenerToSubscriptionMap != null && this.listenerToSubscriptionMap.size() > 0) {
            Iterator iterator0 = this.listenerToSubscriptionMap.entrySet().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Subscription subscription0 = (Subscription)((Map.Entry)object0).getValue();
                if(subscription0 != null && !subscription0.isUnsubscribed()) {
                    subscription0.unsubscribe();
                }
                iterator0.remove();
            }
        }
    }

    public void removeListener(HotpointMissionOperatorListener hotpointMissionOperatorListener0) {
    }

    public void resetHeading(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void resume(CompletionCallback commonCallbacks$CompletionCallback0) {
        MissionAnalytics.cXb();
        this.abstraction.resumeMission(commonCallbacks$CompletionCallback0);
    }

    public void setAngularVelocity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRadius(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startMission(HotpointMission hotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        MissionAnalytics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hotpointMission0);
        if(hotpointMission0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            MissionAnalytics.vN(DJIMissionError.NULL_MISSION.getDescription());
            return;
        }
        if(!this.isValidParameters(hotpointMission0)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.MISSION_PARAMETERS_INVALID);
            MissionAnalytics.vN(DJIMissionError.MISSION_PARAMETERS_INVALID.getDescription());
            return;
        }
        if(this.abstraction.dbO().equals(HotpointMissionState.NOT_READY)) {
            DJIError dJIError0 = this.checkPrerequisite();
            if(dJIError0 != null) {
                MissionAnalytics.vN(dJIError0.getDescription());
                CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
                return;
            }
            this.abstraction.setupEnvironment(new CompletionCallback(commonCallbacks$CompletionCallback0, hotpointMission0) {
                final CompletionCallback val$callback;
                final HotpointMission val$mission;

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        this.hotPointMission = hotpointMission0;
        this.abstraction.startMission(hotpointMission0, commonCallbacks$CompletionCallback0);
    }

    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

