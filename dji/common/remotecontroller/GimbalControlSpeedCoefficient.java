package dji.common.remotecontroller;

public class GimbalControlSpeedCoefficient {
    private int pitchSpeedCoefficient;
    private int rollSpeedCoefficient;
    private int yawSpeedCoefficient;

    public GimbalControlSpeedCoefficient(int v, int v1, int v2) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getPitchSpeedCoefficient() {
    }

    public int getRollSpeedCoefficient() {
    }

    public int getYawSpeedCoefficient() {
    }

    @Override
    public int hashCode() {
        return (this.pitchSpeedCoefficient * 0x1F + this.rollSpeedCoefficient) * 0x1F + this.yawSpeedCoefficient;
    }
}

