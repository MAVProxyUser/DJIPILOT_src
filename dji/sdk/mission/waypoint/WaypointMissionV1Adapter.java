package dji.sdk.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.thirdparty.rx.Subscription;
import dji.waypointv2.abstraction.WaypointV1Abstraction;

public class WaypointMissionV1Adapter extends WaypointMissionOperator {
    private WaypointV1Abstraction waypointV1Abstraction;

    public WaypointMissionV1Adapter() {
        this.waypointV1Abstraction = new WaypointV1Abstraction();
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void addListener(WaypointMissionOperatorListener waypointMissionOperatorListener0) {
        super.addListener(waypointMissionOperatorListener0);
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void cancelUploadingMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void clearMission() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void destroy() {
        this.waypointV1Abstraction.destroy();
        this.mutableOperatingMission = null;
        for(Object object0: this.listenerToSubscriptionMap.values()) {
            Subscription subscription0 = (Subscription)object0;
            if(subscription0 == null || (subscription0.isUnsubscribed())) {
                continue;
            }
            subscription0.unsubscribe();
        }
        this.listenerToSubscriptionMap.clear();
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void downloadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void getAutoFlightSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public WaypointMissionState getCurrentState() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public WaypointMission getLoadedMission() {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public DJIError loadMission(WaypointMission waypointMission0) {
        return super.loadMission(waypointMission0);
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void removeListener(WaypointMissionOperatorListener waypointMissionOperatorListener0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void retryUploadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.waypointV1Abstraction.setAutoFlightSpeed(f, CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.waypoint.WaypointMissionOperator
    public void uploadMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.mutableOperatingMission == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            return;
        }
        if(!this.mutableOperatingMission.isMissionComplete()) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.INCOMPLETE_MISSION);
            return;
        }
        this.waypointV1Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mutableOperatingMission.build(), CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0));
    }
}

