package dji.common.mission.followme;

import dji.common.mission.MissionEvent;

public class FollowMeEvent extends MissionEvent {
    public static final FollowMeEvent GOT_STUCK;

    static {
        FollowMeEvent.GOT_STUCK = new FollowMeEvent("GOT_STUCK");
    }

    public FollowMeEvent(String s) {
    }
}

