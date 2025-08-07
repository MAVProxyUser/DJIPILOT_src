package dji.common.flightcontroller.adsb;

public class AirSenseAirplaneState {
    public static class Builder {
        private String code;
        private int distance;
        private float heading;
        private AirSenseDirection relativeDirection;
        private AirSenseWarningLevel warningLevel;

        static String access$000(Builder airSenseAirplaneState$Builder0) {
            return airSenseAirplaneState$Builder0.code;
        }

        static float access$100(Builder airSenseAirplaneState$Builder0) {
        }

        static int access$200(Builder airSenseAirplaneState$Builder0) {
        }

        static AirSenseWarningLevel access$300(Builder airSenseAirplaneState$Builder0) {
        }

        static AirSenseDirection access$400(Builder airSenseAirplaneState$Builder0) {
            return airSenseAirplaneState$Builder0.relativeDirection;
        }

        public AirSenseAirplaneState build() {
        }

        public Builder code(String s) {
        }

        public Builder distance(int v) {
        }

        public Builder heading(float f) {
        }

        public Builder relativeDirection(AirSenseDirection airSenseDirection0) {
        }

        public Builder warningLevel(AirSenseWarningLevel airSenseWarningLevel0) {
        }
    }

    public interface Callback {
        void onUpdate(AirSenseAirplaneState[] arg1);
    }

    private final String code;
    private final int distance;
    private final float heading;
    private final AirSenseDirection relativeDirection;
    private final AirSenseWarningLevel warningLevel;

    public AirSenseAirplaneState(Builder airSenseAirplaneState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getCode() {
    }

    public int getDistance() {
    }

    public float getHeading() {
    }

    public AirSenseDirection getRelativeDirection() {
    }

    public AirSenseWarningLevel getWarningLevel() {
    }

    @Override
    public int hashCode() {
    }
}

