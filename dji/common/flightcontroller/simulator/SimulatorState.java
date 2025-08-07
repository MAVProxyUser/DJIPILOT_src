package dji.common.flightcontroller.simulator;

import dji.common.model.LocationCoordinate2D;

public class SimulatorState {
    public static final class Builder {
        private boolean areMotorsOn;
        private boolean isFlying;
        private LocationCoordinate2D location;
        private float pitch;
        private float positionX;
        private float positionY;
        private float positionZ;
        private float roll;
        private float yaw;

        static boolean access$000(Builder simulatorState$Builder0) {
            return simulatorState$Builder0.areMotorsOn;
        }

        static boolean access$100(Builder simulatorState$Builder0) {
        }

        static float access$200(Builder simulatorState$Builder0) {
        }

        static float access$300(Builder simulatorState$Builder0) {
        }

        static float access$400(Builder simulatorState$Builder0) {
            return simulatorState$Builder0.yaw;
        }

        static float access$500(Builder simulatorState$Builder0) {
            return simulatorState$Builder0.positionX;
        }

        static float access$600(Builder simulatorState$Builder0) {
        }

        static float access$700(Builder simulatorState$Builder0) {
        }

        static LocationCoordinate2D access$800(Builder simulatorState$Builder0) {
        }

        public Builder areMotorsOn(boolean z) {
        }

        public SimulatorState build() {
        }

        public Builder isFlying(boolean z) {
        }

        public Builder location(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder pitch(float f) {
        }

        public Builder positionX(float f) {
        }

        public Builder positionY(float f) {
        }

        public Builder positionZ(float f) {
        }

        public Builder roll(float f) {
        }

        public Builder yaw(float f) {
        }
    }

    public interface Callback {
        void onUpdate(SimulatorState arg1);
    }

    private final boolean areMotorsOn;
    private final boolean isFlying;
    private final LocationCoordinate2D location;
    private final float pitch;
    private final float positionX;
    private final float positionY;
    private final float positionZ;
    private final float roll;
    private final float yaw;

    private SimulatorState(Builder simulatorState$Builder0) {
    }

    SimulatorState(Builder simulatorState$Builder0, dji.common.flightcontroller.simulator.SimulatorState.1 simulatorState$10) {
    }

    public boolean areMotorsOn() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public LocationCoordinate2D getLocation() {
    }

    public float getPitch() {
    }

    public float getPositionX() {
    }

    public float getPositionY() {
    }

    public float getPositionZ() {
    }

    public float getRoll() {
    }

    public float getYaw() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getLocation() == null ? 0 : this.getLocation().hashCode();
        int v2 = this.getPitch() == 0.0f ? 0 : Float.floatToIntBits(this.getPitch());
        int v3 = this.getRoll() == 0.0f ? 0 : Float.floatToIntBits(this.getRoll());
        int v4 = this.getYaw() == 0.0f ? 0 : Float.floatToIntBits(this.getYaw());
        int v5 = this.getPositionX() == 0.0f ? 0 : Float.floatToIntBits(this.getPositionX());
        int v6 = this.getPositionY() == 0.0f ? 0 : Float.floatToIntBits(this.getPositionY());
        if(this.getPositionZ() != 0.0f) {
            v = Float.floatToIntBits(this.getPositionZ());
        }
        return (((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v) * 0x1F + (this.areMotorsOn() ^ 1)) * 0x1F + (this.isFlying() ^ 1);
    }

    public boolean isFlying() {
    }

    class dji.common.flightcontroller.simulator.SimulatorState.1 {
    }

}

