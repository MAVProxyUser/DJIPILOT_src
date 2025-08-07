package dji.internal.mission.abstraction.intelligenthotpoint;

import dji.common.mission.MissionEvent;
import dji.internal.mission.abstraction.AbstractionDataHolder.Builder;
import dji.internal.mission.abstraction.AbstractionDataHolder;

public class IntelligentHotpointAbstractionDataHolder extends AbstractionDataHolder {
    public static class HotpointBuilder extends Builder {
        public HotpointBuilder() {
        }

        public HotpointBuilder(MissionEvent missionEvent0) {
        }

        @Override  // dji.internal.mission.abstraction.AbstractionDataHolder$Builder
        public AbstractionDataHolder dbM() {
        }

        public IntelligentHotpointAbstractionDataHolder dcT() {
            return new IntelligentHotpointAbstractionDataHolder(this);
        }
    }

    public IntelligentHotpointAbstractionDataHolder(Builder abstractionDataHolder$Builder0) {
    }
}

