package dji.internal.mission.abstraction.hotpoint;

import dji.common.mission.MissionEvent;
import dji.internal.mission.abstraction.AbstractionDataHolder.Builder;
import dji.internal.mission.abstraction.AbstractionDataHolder;

public class HotpointAbstractionDataHolder extends AbstractionDataHolder {
    public static class HotpointBuilder extends Builder {
        public HotpointBuilder() {
        }

        public HotpointBuilder(MissionEvent missionEvent0) {
        }

        @Override  // dji.internal.mission.abstraction.AbstractionDataHolder$Builder
        public AbstractionDataHolder dbM() {
            return this.dcM();
        }

        public HotpointAbstractionDataHolder dcM() {
        }
    }

    public HotpointAbstractionDataHolder(Builder abstractionDataHolder$Builder0) {
    }
}

