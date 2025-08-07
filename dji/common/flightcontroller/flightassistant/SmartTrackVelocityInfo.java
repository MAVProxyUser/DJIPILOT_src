package dji.common.flightcontroller.flightassistant;

public class SmartTrackVelocityInfo {
    public static final class Builder {
        private float east;
        private float north;
        private float up;

        public static Builder aSmartTrackVelocityInfo() {
        }

        public SmartTrackVelocityInfo build() {
        }

        public Builder east(float f) {
        }

        public Builder north(float f) {
        }

        public Builder up(float f) {
        }
    }

    private float east;
    private float north;
    private float up;

    private SmartTrackVelocityInfo() {
    }

    SmartTrackVelocityInfo(dji.common.flightcontroller.flightassistant.SmartTrackVelocityInfo.1 smartTrackVelocityInfo$10) {
    }

    static float access$102(SmartTrackVelocityInfo smartTrackVelocityInfo0, float f) {
    }

    static float access$202(SmartTrackVelocityInfo smartTrackVelocityInfo0, float f) {
    }

    static float access$302(SmartTrackVelocityInfo smartTrackVelocityInfo0, float f) {
        smartTrackVelocityInfo0.up = f;
        return f;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getEast() {
    }

    public float getNorth() {
    }

    public float getUp() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.flightcontroller.flightassistant.SmartTrackVelocityInfo.1 {
    }

}

