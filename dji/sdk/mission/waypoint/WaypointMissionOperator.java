package dji.sdk.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.waypoint.WaypointMission.Builder;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.mission.abstraction.waypoint.WaypointAbstractionDataHolder;
import dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction;
import dji.thirdparty.rx.functions.Action1;
import java.util.Map;

public class WaypointMissionOperator {
    private WaypointMissionAbstraction abstraction;
    protected final Map listenerToSubscriptionMap;
    protected Builder mutableOperatingMission;
    private WaypointAnalytics waypointAnalytics;

    static void access$000(WaypointMissionOperator waypointMissionOperator0, WaypointMissionOperatorListener waypointMissionOperatorListener0, WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
    }

    static WaypointMissionAbstraction access$100(WaypointMissionOperator waypointMissionOperator0) {
    }

    public void addListener(WaypointMissionOperatorListener waypointMissionOperatorListener0) {

        class dji.sdk.mission.waypoint.WaypointMissionOperator.1 implements Action1 {
            final WaypointMissionOperatorListener val$listener;

            dji.sdk.mission.waypoint.WaypointMissionOperator.1(WaypointMissionOperator waypointMissionOperator0, WaypointMissionOperatorListener waypointMissionOperatorListener0) {
            }

            public void call(WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((WaypointAbstractionDataHolder)object0));
            }
        }

    }

    public void cancelUploadingMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private DJIError checkPrerequisite() {
    }

    public void clearMission() {
    }

    public void destroy() {
    }

    public void downloadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public WaypointMissionState getCurrentState() {
    }

    public WaypointMission getLoadedMission() {
        Builder waypointMission$Builder0 = this.getLoadedMissionBuilder();
        return waypointMission$Builder0 == null ? null : waypointMission$Builder0.build();
    }

    public Builder getLoadedMissionBuilder() {
    }

    public void getPreviousInterruption(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.abstraction.getPreviousInterruption(commonCallbacks$CompletionCallbackWith0);
    }

    public DJIError loadMission(WaypointMission waypointMission0) {
        this.waypointAnalytics.waypointLoad();
        if(waypointMission0 == null) {
            this.waypointAnalytics.waypointStartFailed("Null Mission");
            return DJIMissionError.NULL_MISSION;
        }
        this.mutableOperatingMission = new Builder(waypointMission0);
        DJIError dJIError0 = this.abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mutableOperatingMission);
        if(dJIError0 != null) {
            String s = dJIError0.getDescription();
            this.waypointAnalytics.waypointStartFailed(s);
            this.mutableOperatingMission = null;
        }
        return dJIError0;
    }

    private void notifyListener(WaypointMissionOperatorListener waypointMissionOperatorListener0, WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void removeListener(WaypointMissionOperatorListener waypointMissionOperatorListener0) {
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void retryUploadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.mutableOperatingMission == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        this.abstraction.Wwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
    }

    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void uploadMission(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.waypoint.WaypointMissionOperator.2 implements CompletionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.waypoint.WaypointMissionOperator.2(WaypointMissionOperator waypointMissionOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }
}

