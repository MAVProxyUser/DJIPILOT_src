package dji.internal.mission.abstraction.followme;

import dji.common.mission.MissionEvent;
import dji.internal.mission.abstraction.AbstractionDataHolder.Builder;
import dji.internal.mission.abstraction.AbstractionDataHolder;

public class FollowMeAbstractionDataHolder extends AbstractionDataHolder {
    public static class FollowMeBuilder extends Builder {
        public FollowMeBuilder() {
        }

        public FollowMeBuilder(MissionEvent missionEvent0) {
            super(missionEvent0);
        }

        @Override  // dji.internal.mission.abstraction.AbstractionDataHolder$Builder
        public AbstractionDataHolder dbM() {
        }

        public FollowMeAbstractionDataHolder dcE() {
        }
    }

    public FollowMeAbstractionDataHolder(Builder abstractionDataHolder$Builder0) {
    }
}

