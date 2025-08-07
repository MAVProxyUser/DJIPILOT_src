package dji.sdk.mission.intelligenthotpoint;

import android.graphics.RectF;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.MissionEvent;
import dji.common.mission.StateHelper;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointExecutionData;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMission;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMissionEvent.Builder;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMissionState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointAbstractionDataHolder;
import dji.internal.mission.abstraction.intelligenthotpoint.IntelligentHotpointMissionAbstraction;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.rx.Subscription;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public class IntelligentHotpointMissionOperator {
    private static final float DEFAULT_VELOCITY;
    private static final float MIN_VALUE_OFFSET;
    private IntelligentHotpointMissionAbstraction abstraction;
    private IntelligentHotpointMission intelligentHotpointMission;
    private final Map listenerToSubscriptionMap;

    public void acceptConfirmation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void addListener(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0) {
    }

    private DJIError checkPrerequisite() {
    }

    public void destroy() {
    }

    public void disablePOIMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void enablePOIMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public IntelligentHotpointMissionState getCurrentState() {
    }

    public boolean isPOIModeEnabled() {
    }

    public boolean isPOIModeSupported() {
    }

    private boolean isValidParameters(IntelligentHotpointMission intelligentHotpointMission0) {
    }

    static void lambda$acceptConfirmation$4(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void lambda$addListener$3$IntelligentHotpointMissionOperator(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0, IntelligentHotpointAbstractionDataHolder intelligentHotpointAbstractionDataHolder0) {
    }

    static void lambda$notifyListener$0(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0, DJIError dJIError0) {
    }

    static void lambda$notifyListener$1(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0) {
    }

    static void lambda$notifyListener$2(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0, Builder intelligentHotpointMissionEvent$Builder0) {
    }

    static void lambda$pauseMission$5(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static void lambda$resetGimbalToCenter$11(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static void lambda$resumeMission$6(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void lambda$setAltitude$9$IntelligentHotpointMissionOperator(float f, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void lambda$setAngularVelocity$10$IntelligentHotpointMissionOperator(float f, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void lambda$setRadius$8$IntelligentHotpointMissionOperator(float f, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static void lambda$stopMission$7(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void notifyListener(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0, IntelligentHotpointAbstractionDataHolder intelligentHotpointAbstractionDataHolder0) {
        MissionEvent missionEvent0 = intelligentHotpointAbstractionDataHolder0.dbK();
        DJIError dJIError0 = intelligentHotpointAbstractionDataHolder0.getError();
        IntelligentHotpointMissionState intelligentHotpointMissionState0 = StateHelper.convertToIntelligentHotpointPublicState(intelligentHotpointAbstractionDataHolder0.dbI());
        IntelligentHotpointMissionState intelligentHotpointMissionState1 = StateHelper.convertToIntelligentHotpointPublicState(intelligentHotpointAbstractionDataHolder0.dbJ());
        if(!intelligentHotpointMissionState1.equals(intelligentHotpointMissionState0)) {
            MissionAnalytics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intelligentHotpointAbstractionDataHolder0);
        }
        if(missionEvent0 != null && ((missionEvent0.equals(MissionEvent.EXECUTION_FINISHED)) || (missionEvent0.equals(MissionEvent.EXECUTION_STOPPED)))) {
            CallbackThreadMgr.post(new -..Lambda.IntelligentHotpointMissionOperator.yZdIlb-3PvrHfmAqqx0SeOJ7guY(intelligentHotpointMissionOperatorListener0, dJIError0));
            return;
        }
        if(missionEvent0 != null && (missionEvent0.equals(MissionEvent.EXECUTION_STARTED))) {
            CallbackThreadMgr.post(new -..Lambda.IntelligentHotpointMissionOperator.Po2ZHU9CChkaySkukgOk0Rnw9BA(intelligentHotpointMissionOperatorListener0));
            return;
        }
        if((intelligentHotpointAbstractionDataHolder0.dbL() instanceof IntelligentHotpointExecutionData)) {
            Builder intelligentHotpointMissionEvent$Builder0 = new Builder();
            intelligentHotpointMissionEvent$Builder0.previousState(intelligentHotpointMissionState0);
            if((intelligentHotpointAbstractionDataHolder0.dbL() instanceof IntelligentHotpointExecutionData)) {
                IntelligentHotpointExecutionData intelligentHotpointExecutionData0 = (IntelligentHotpointExecutionData)intelligentHotpointAbstractionDataHolder0.dbL();
                intelligentHotpointMissionEvent$Builder0.radius(intelligentHotpointExecutionData0.getRadius());
                intelligentHotpointMissionEvent$Builder0.targetRadius(intelligentHotpointExecutionData0.getTargetRadius());
                intelligentHotpointMissionEvent$Builder0.altitude(intelligentHotpointExecutionData0.getAltitude());
                intelligentHotpointMissionEvent$Builder0.targetAltitude(intelligentHotpointExecutionData0.getTargetAltitude());
                intelligentHotpointMissionEvent$Builder0.angularVelocity(intelligentHotpointExecutionData0.getAngularVelocity());
                intelligentHotpointMissionEvent$Builder0.maxAngularVelocity(intelligentHotpointExecutionData0.getMaxAngularVelocity());
                intelligentHotpointMissionEvent$Builder0.hotpoint(intelligentHotpointExecutionData0.getHotpoint());
                intelligentHotpointMissionEvent$Builder0.targetRectF(intelligentHotpointExecutionData0.getTargetRectF());
                intelligentHotpointMissionEvent$Builder0.missionMode(intelligentHotpointExecutionData0.getMissionMode());
                intelligentHotpointMissionEvent$Builder0.error(intelligentHotpointExecutionData0.getError());
            }
            intelligentHotpointMissionEvent$Builder0.currentState(intelligentHotpointMissionState1);
            CallbackThreadMgr.post(new -..Lambda.IntelligentHotpointMissionOperator.nScpyHEb41TaGbU9-zM-urLmOtg(intelligentHotpointMissionOperatorListener0, intelligentHotpointMissionEvent$Builder0));
        }
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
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

    public void removeListener(IntelligentHotpointMissionOperatorListener intelligentHotpointMissionOperatorListener0) {
    }

    public void resetGimbalToCenter(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAltitude(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAngularVelocity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRadius(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(((double)f) >= 5.0 && ((double)f) <= 500.0) {
            MissionAnalytics.Ill(CacheHelper.toFloat(CacheHelper.AI("POI_RADIUS")), f);
            this.abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, new -..Lambda.IntelligentHotpointMissionOperator.GoSKi47RDOGZzH94Rga5Y2nQK9o(this, f, commonCallbacks$CompletionCallback0));
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.MISSION_PARAMETERS_INVALID);
    }

    public void startMission(IntelligentHotpointMission intelligentHotpointMission0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startRecognizeTargetInRect(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        MissionAnalytics.cXh();
        this.abstraction.stopMission(new -..Lambda.IntelligentHotpointMissionOperator.oED4QvLmF0ZgZuafTt2CkK57X-U(commonCallbacks$CompletionCallback0));
    }
}

