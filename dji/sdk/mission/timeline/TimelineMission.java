package dji.sdk.mission.timeline;

import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointMission;

public class TimelineMission extends TimelineElement {
    private Object missionObject;

    private TimelineMission(Object object0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    public static TimelineElement elementFromWaypointMission(WaypointMission waypointMission0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void finishRun(DJIError dJIError0) {
    }

    public Object getMissionObject() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {
    }
}

