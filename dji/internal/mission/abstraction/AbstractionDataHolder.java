package dji.internal.mission.abstraction;

import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;

public class AbstractionDataHolder {
    public static class Builder {
        protected DJIError error;
        protected MissionState jBT;
        protected MissionState jBU;
        protected Object jBV;
        protected MissionEvent jBW;

        public Builder() {
        }

        public Builder(MissionEvent missionEvent0) {
        }

        public Builder Kkkkkkkkkkkkk(DJIError dJIError0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEvent missionEvent0) {
            this.jBW = missionEvent0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
        }

        public AbstractionDataHolder dbM() {
        }

        public Builder eV(Object object0) {
        }
    }

    private final DJIError error;
    private final MissionState jBT;
    private final MissionState jBU;
    private final Object jBV;
    private final MissionEvent jBW;

    public AbstractionDataHolder(Builder abstractionDataHolder$Builder0) {
    }

    public MissionState dbI() {
        return this.jBT;
    }

    public MissionState dbJ() {
    }

    public MissionEvent dbK() {
    }

    public Object dbL() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public DJIError getError() {
    }

    @Override
    public int hashCode() {
    }
}

