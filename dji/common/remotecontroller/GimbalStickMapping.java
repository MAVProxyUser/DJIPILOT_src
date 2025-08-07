package dji.common.remotecontroller;

public class GimbalStickMapping {
    public static final class Builder {
        private boolean isReversed;
        private GimbalStickMappingTarget target;

        static GimbalStickMappingTarget access$000(Builder gimbalStickMapping$Builder0) {
            return gimbalStickMapping$Builder0.target;
        }

        static boolean access$100(Builder gimbalStickMapping$Builder0) {
        }

        public GimbalStickMapping build() {
        }

        public Builder isReversed(boolean z) {
        }

        public Builder mappingTarget(GimbalStickMappingTarget gimbalStickMappingTarget0) {
        }
    }

    private boolean isReversed;
    private GimbalStickMappingTarget mappingTarget;

    private GimbalStickMapping(Builder gimbalStickMapping$Builder0) {
    }

    GimbalStickMapping(Builder gimbalStickMapping$Builder0, dji.common.remotecontroller.GimbalStickMapping.1 gimbalStickMapping$10) {
        this(gimbalStickMapping$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public GimbalStickMappingTarget getMappingTarget() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isReversed() {
    }

    class dji.common.remotecontroller.GimbalStickMapping.1 {
    }

}

