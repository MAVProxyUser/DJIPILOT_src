package dji.common.flightcontroller;

public class VisionControlState {
    public static final class Builder {
        private boolean isAdvancedPilotAssistanceSystemActive;
        private boolean isAscentLimitedByObstacle;
        private boolean isAvoidingActiveObstacleCollision;
        private boolean isBraking;
        private boolean isPerformingPrecisionLanding;
        private VisionLandingProtectionState landingProtectionState;

        static VisionLandingProtectionState access$000(Builder visionControlState$Builder0) {
        }

        static boolean access$100(Builder visionControlState$Builder0) {
        }

        static boolean access$200(Builder visionControlState$Builder0) {
        }

        static boolean access$300(Builder visionControlState$Builder0) {
        }

        static boolean access$400(Builder visionControlState$Builder0) {
        }

        static boolean access$500(Builder visionControlState$Builder0) {
        }

        public VisionControlState build() {
        }

        public Builder isAdvancedPilotAssistanceSystemActive(boolean z) {
            this.isAdvancedPilotAssistanceSystemActive = z;
            return this;
        }

        public Builder isAscentLimitedByObstacle(boolean z) {
        }

        public Builder isAvoidingActiveObstacleCollision(boolean z) {
        }

        public Builder isBraking(boolean z) {
        }

        public Builder isPerformingPrecisionLanding(boolean z) {
        }

        public Builder landingProtectionState(VisionLandingProtectionState visionLandingProtectionState0) {
        }
    }

    public interface Callback {
        void onUpdate(VisionControlState arg1);
    }

    private final boolean ascentLimitedByObstacle;
    private final boolean avoidingActiveObstacleCollision;
    private final boolean isAdvancedPilotAssistanceSystemActive;
    private final boolean isBraking;
    private final boolean landingPrecisely;
    private final VisionLandingProtectionState landingProtectionState;

    public VisionControlState(Builder visionControlState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAdvancedPilotAssistanceSystemActive() {
    }

    public boolean isAscentLimitedByObstacle() {
    }

    public boolean isAvoidingActiveObstacleCollision() {
        return this.avoidingActiveObstacleCollision;
    }

    public boolean isBraking() {
    }

    public boolean isPerformingPrecisionLanding() {
    }

    public VisionLandingProtectionState landingProtectionState() {
    }
}

