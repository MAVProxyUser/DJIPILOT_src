package dji.internal.mission.abstraction.waypoint;

import dji.common.mission.MissionEvent;
import dji.internal.mission.abstraction.AbstractionDataHolder.Builder;
import dji.internal.mission.abstraction.AbstractionDataHolder;

public class WaypointAbstractionDataHolder extends AbstractionDataHolder {
    public static class WaypointBuilder extends Builder {
        public WaypointBuilder() {
        }

        public WaypointBuilder(MissionEvent missionEvent0) {
        }

        @Override  // dji.internal.mission.abstraction.AbstractionDataHolder$Builder
        public AbstractionDataHolder dbM() {
        }

        public WaypointAbstractionDataHolder ddt() {
            if(this.jBU != null) {
                return new WaypointAbstractionDataHolder(this);
            }
            throw new RuntimeException("Current State cannot be null!");
        }
    }

    public WaypointAbstractionDataHolder(Builder abstractionDataHolder$Builder0) {
        super(abstractionDataHolder$Builder0);
    }
}

