package dji.sdk.mission.timeline.triggers;

import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionExecutionEvent;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;
import dji.sdk.mission.waypoint.WaypointMissionOperatorListener;
import java.util.concurrent.atomic.AtomicBoolean;

public class WaypointReachedTrigger extends Trigger {
    private AtomicBoolean isTriggered;
    private int waypointIndex;
    private WaypointMissionOperatorListener waypointListener;

    static int access$000(WaypointReachedTrigger waypointReachedTrigger0) {
    }

    static AtomicBoolean access$100(WaypointReachedTrigger waypointReachedTrigger0) {
    }

    public int getWaypointIndex() {
    }

    public void setWaypointIndex(int v) {
    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void start() {

        class dji.sdk.mission.timeline.triggers.WaypointReachedTrigger.1 implements WaypointMissionOperatorListener {
            dji.sdk.mission.timeline.triggers.WaypointReachedTrigger.1(WaypointReachedTrigger waypointReachedTrigger0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onDownloadUpdate(WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionFinish(DJIError dJIError0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionStart() {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionUpdate(WaypointMissionExecutionEvent waypointMissionExecutionEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onUploadUpdate(WaypointMissionUploadEvent waypointMissionUploadEvent0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void stop() {
    }
}

