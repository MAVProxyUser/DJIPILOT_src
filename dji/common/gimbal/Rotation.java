package dji.common.gimbal;

public class Rotation {
    public static final class Builder {
        private RotationMode mode;
        private float pitch;
        private float roll;
        private double time;
        private float yaw;

        public Builder() {
        }

        public Builder(Rotation rotation0) {
        }

        static RotationMode access$000(Builder rotation$Builder0) {
            return rotation$Builder0.mode;
        }

        static float access$100(Builder rotation$Builder0) {
            return rotation$Builder0.pitch;
        }

        static float access$200(Builder rotation$Builder0) {
        }

        static float access$300(Builder rotation$Builder0) {
        }

        static double access$400(Builder rotation$Builder0) {
            return rotation$Builder0.time;
        }

        public Rotation build() {
            return new Rotation(this, null);
        }

        public Builder mode(RotationMode rotationMode0) {
        }

        public Builder pitch(float f) {
        }

        public Builder roll(float f) {
            this.roll = f;
            return this;
        }

        public Builder time(double f) {
        }

        public Builder yaw(float f) {
        }
    }

    public static final float NO_ROTATION;
    private final RotationMode mode;
    private final float pitch;
    private final float roll;
    private final double time;
    private final float yaw;

    private Rotation(Builder rotation$Builder0) {
    }

    Rotation(Builder rotation$Builder0, dji.common.gimbal.Rotation.1 rotation$10) {
        this(rotation$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public RotationMode getMode() {
    }

    public float getPitch() {
    }

    public float getRoll() {
    }

    public double getTime() {
    }

    public float getYaw() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.gimbal.Rotation.1 {
    }

}

