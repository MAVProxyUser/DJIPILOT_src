package dji.common.remotecontroller;

public class AircraftStickMapping {
    public static final class Builder {
        private boolean isReversed;
        private AircraftStickMappingTarget target;

        static AircraftStickMappingTarget access$000(Builder aircraftStickMapping$Builder0) {
        }

        static boolean access$100(Builder aircraftStickMapping$Builder0) {
        }

        public AircraftStickMapping build() {
        }

        public Builder isReversed(boolean z) {
            this.isReversed = z;
            return this;
        }

        public Builder mappingTarget(AircraftStickMappingTarget aircraftStickMappingTarget0) {
        }
    }

    private boolean isReversed;
    private AircraftStickMappingTarget mappingTarget;

    private AircraftStickMapping(Builder aircraftStickMapping$Builder0) {
    }

    AircraftStickMapping(Builder aircraftStickMapping$Builder0, dji.common.remotecontroller.AircraftStickMapping.1 aircraftStickMapping$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            return this.isReversed != ((AircraftStickMapping)object0).isReversed ? false : this.mappingTarget == ((AircraftStickMapping)object0).mappingTarget;
        }
        return false;
    }

    public AircraftStickMappingTarget getMappingTarget() {
    }

    @Override
    public int hashCode() {
        AircraftStickMappingTarget aircraftStickMappingTarget0 = this.mappingTarget;
        return aircraftStickMappingTarget0 != null ? aircraftStickMappingTarget0.hashCode() * 0x1F + this.isReversed : this.isReversed;
    }

    public boolean isReversed() {
    }

    class dji.common.remotecontroller.AircraftStickMapping.1 {
    }

}

