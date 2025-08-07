package dji.common.basestation;

public class BaseStationBatteryState {
    public static final class Builder {
        private int capacityPercent;
        private int current;
        private float temperature;
        private int voltage;

        static int access$100(Builder baseStationBatteryState$Builder0) {
        }

        static float access$200(Builder baseStationBatteryState$Builder0) {
        }

        static int access$300(Builder baseStationBatteryState$Builder0) {
        }

        public BaseStationBatteryState build() {
            return new BaseStationBatteryState(this, null);
        }

        public Builder capacityPercent(int v) {
        }

        public Builder current(int v) {
        }

        public Builder temperature(float f) {
        }

        public Builder voltage(int v) {
        }
    }

    public interface Callback {
        void onUpdateBaseStationBatteryState(BaseStationBatteryState arg1);
    }

    private final int capacityPercent;
    private final int current;
    private final float temperature;
    private final int voltage;

    private BaseStationBatteryState(Builder baseStationBatteryState$Builder0) {
        this.voltage = baseStationBatteryState$Builder0.voltage;
        this.current = Builder.access$100(baseStationBatteryState$Builder0);
        this.temperature = Builder.access$200(baseStationBatteryState$Builder0);
        this.capacityPercent = Builder.access$300(baseStationBatteryState$Builder0);
    }

    BaseStationBatteryState(Builder baseStationBatteryState$Builder0, dji.common.basestation.BaseStationBatteryState.1 baseStationBatteryState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCapacityPercent() {
    }

    public int getCurrent() {
        return this.current;
    }

    public float getTemperature() {
    }

    public int getVoltage() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class dji.common.basestation.BaseStationBatteryState.1 {
    }

}

