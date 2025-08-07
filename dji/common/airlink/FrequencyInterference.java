package dji.common.airlink;

public class FrequencyInterference {
    public float frequencyFrom;
    public float frequencyTo;
    public byte rssi;

    public FrequencyInterference(float f, float f1, byte b) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return (Float.floatToIntBits(this.frequencyFrom) * 0x1F + Float.floatToIntBits(this.frequencyTo)) * 0x1F + this.rssi;
    }
}

