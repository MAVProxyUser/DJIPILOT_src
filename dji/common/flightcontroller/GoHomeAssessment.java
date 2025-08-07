package dji.common.flightcontroller;

public final class GoHomeAssessment {
    public static final class Builder {
        private int batteryPercentageNeededToGoHome;
        private int batteryPercentageNeededToLandFromCurrentHeight;
        private float maxRadiusAircraftCanFlyAndGoHome;
        private int remainingFlightTime;
        private int smartRTHCountdown;
        private SmartRTHState smartRTHState;
        private int timeNeededToGoHome;
        private int timeNeededToLandFromCurrentHeight;

        static int access$000(Builder goHomeAssessment$Builder0) {
        }

        static int access$100(Builder goHomeAssessment$Builder0) {
        }

        static int access$200(Builder goHomeAssessment$Builder0) {
        }

        static int access$300(Builder goHomeAssessment$Builder0) {
        }

        static float access$400(Builder goHomeAssessment$Builder0) {
        }

        static int access$500(Builder goHomeAssessment$Builder0) {
            return goHomeAssessment$Builder0.batteryPercentageNeededToLandFromCurrentHeight;
        }

        static SmartRTHState access$600(Builder goHomeAssessment$Builder0) {
        }

        static int access$700(Builder goHomeAssessment$Builder0) {
        }

        public Builder batteryPercentageNeededToGoHome(int v) {
            this.batteryPercentageNeededToGoHome = v;
            return this;
        }

        public Builder batteryPercentageNeededToLandFromCurrentHeight(int v) {
        }

        public GoHomeAssessment build() {
        }

        public Builder maxRadiusAircraftCanFlyAndGoHome(float f) {
        }

        public Builder remainingFlightTime(int v) {
        }

        public Builder smartRTHCountdown(int v) {
            this.smartRTHCountdown = v;
            return this;
        }

        public Builder smartRTHState(SmartRTHState smartRTHState0) {
        }

        public Builder timeNeededToGoHome(int v) {
        }

        public Builder timeNeededToLandFromCurrentHeight(int v) {
        }
    }

    private final int batteryPercentageNeededToGoHome;
    private final int batteryPercentageNeededToLandFromCurrentHeight;
    private final float maxRadiusAircraftCanFlyAndGoHome;
    private final int remainingFlightTime;
    private final int smartRTHCountdown;
    private final SmartRTHState smartRTHState;
    private final int timeNeededToGoHome;
    private final int timeNeededToLandFromCurrentHeight;

    private GoHomeAssessment(Builder goHomeAssessment$Builder0) {
    }

    GoHomeAssessment(Builder goHomeAssessment$Builder0, dji.common.flightcontroller.GoHomeAssessment.1 goHomeAssessment$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getBatteryPercentageNeededToGoHome() {
        return this.batteryPercentageNeededToGoHome;
    }

    public int getBatteryPercentageNeededToLandFromCurrentHeight() {
    }

    public float getMaxRadiusAircraftCanFlyAndGoHome() {
    }

    public int getRemainingFlightTime() {
    }

    public int getSmartRTHCountdown() {
        return this.smartRTHCountdown;
    }

    public SmartRTHState getSmartRTHState() {
    }

    public int getTimeNeededToGoHome() {
    }

    public int getTimeNeededToLandFromCurrentHeight() {
        return this.timeNeededToLandFromCurrentHeight;
    }

    @Override
    public int hashCode() {
    }

    class dji.common.flightcontroller.GoHomeAssessment.1 {
    }

}

