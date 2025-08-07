package dji.common.gimbal;

public class DJIGimbalAttitude {
    private final float pitch;
    private final float roll;
    private final float yaw;

    public DJIGimbalAttitude(float f, float f1, float f2) {
        this.pitch = f;
        this.roll = f1;
        this.yaw = f2;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

