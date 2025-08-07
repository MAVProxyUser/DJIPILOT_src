package dji.common.flightcontroller.virtualstick;

public class FlightControlData {
    private float pitch;
    private float roll;
    private float verticalThrottle;
    private float yaw;

    public FlightControlData(float f, float f1, float f2, float f3) {
        this.pitch = f;
        this.roll = f1;
        this.yaw = f2;
        this.verticalThrottle = f3;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof FlightControlData))) {
            return this == object0 ? true : this.pitch == ((FlightControlData)object0).pitch && this.roll == ((FlightControlData)object0).roll && this.yaw == ((FlightControlData)object0).yaw && this.verticalThrottle == ((FlightControlData)object0).verticalThrottle;
        }
        return false;
    }

    public float getPitch() {
    }

    public float getRoll() {
    }

    public float getVerticalThrottle() {
    }

    public float getYaw() {
        return this.yaw;
    }

    @Override
    public int hashCode() {
    }

    public void setPitch(float f) {
    }

    public void setRoll(float f) {
    }

    public void setVerticalThrottle(float f) {
    }

    public void setYaw(float f) {
    }
}

