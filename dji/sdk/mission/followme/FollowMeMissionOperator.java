package dji.sdk.mission.followme;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.StateHelper;
import dji.common.mission.followme.FollowMeMission;
import dji.common.mission.followme.FollowMeMissionEvent.Builder;
import dji.common.mission.followme.FollowMeMissionState;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.mission.abstraction.followme.FollowMeAbstractionDataHolder;
import dji.internal.mission.abstraction.followme.FollowMeMissionAbstraction;
import dji.sdksharedlib.extension.CacheHelper;
import java.util.Map;

public class FollowMeMissionOperator {
    private FollowMeMissionAbstraction abstraction;
    private volatile LocationCoordinate2D followingTarget;
    private final Map listenerToSubscriptionMap;

    static FollowMeMissionAbstraction access$000(FollowMeMissionOperator followMeMissionOperator0) {
        return followMeMissionOperator0.abstraction;
    }

    public void addListener(FollowMeMissionOperatorListener followMeMissionOperatorListener0) {
    }

    private DJIError checkPrerequisite() {
        return CacheHelper.toBool(CacheHelper.AB("IsOSMO")) ? DJIError.COMMON_UNSUPPORTED : null;
    }

    public void destroy() {
    }

    public FollowMeMissionState getCurrentState() {
        return StateHelper.convertToFollowMePublicState(this.abstraction.dbO());
    }

    public LocationCoordinate2D getFollowingTarget() {
    }

    private boolean isValidParameters(FollowMeMission followMeMission0) {
        return followMeMission0.getHeading() != null && (LocationCoordinate2D.isValid(followMeMission0.getLatitude(), followMeMission0.getLongitude())) && followMeMission0.getAltitude() >= 0.0f;
    }

    public void lambda$addListener$0$FollowMeMissionOperator(FollowMeMissionOperatorListener followMeMissionOperatorListener0, FollowMeAbstractionDataHolder followMeAbstractionDataHolder0) {
    }

    static void lambda$notifyListener$1(FollowMeMissionOperatorListener followMeMissionOperatorListener0, DJIError dJIError0) {
    }

    static void lambda$notifyListener$2(FollowMeMissionOperatorListener followMeMissionOperatorListener0) {
    }

    static void lambda$notifyListener$3(FollowMeMissionOperatorListener followMeMissionOperatorListener0, Builder followMeMissionEvent$Builder0) {
    }

    private void notifyListener(FollowMeMissionOperatorListener followMeMissionOperatorListener0, FollowMeAbstractionDataHolder followMeAbstractionDataHolder0) {
    }

    public void removeAllListeners() {
    }

    public void removeListener(FollowMeMissionOperatorListener followMeMissionOperatorListener0) {
    }

    public void startMission(FollowMeMission followMeMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(followMeMission0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            MissionAnalytics.vM(DJIMissionError.NULL_MISSION.getDescription());
            return;
        }
        MissionAnalytics.cWX();
        if(!this.isValidParameters(followMeMission0)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.MISSION_PARAMETERS_INVALID);
            MissionAnalytics.vM(DJIMissionError.MISSION_PARAMETERS_INVALID.getDescription());
            return;
        }
        if(this.abstraction.dbO().equals(FollowMeMissionState.NOT_READY)) {
            DJIError dJIError0 = this.checkPrerequisite();
            if(dJIError0 != null) {
                MissionAnalytics.vM(dJIError0.getDescription());
                CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
                return;
            }
            this.abstraction.setupEnvironment(new CompletionCallback(commonCallbacks$CompletionCallback0, followMeMission0) {
                final CompletionCallback val$callback;
                final FollowMeMission val$mission;

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        this.abstraction.startMission(followMeMission0, commonCallbacks$CompletionCallback0);
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void updateFollowingTarget(LocationCoordinate2D locationCoordinate2D0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

