package dji.common.battery;

public class BatteryState {
    public static final class Builder {
        private BatteryCellVoltageLevel cellVoltageLevel;
        private int chargeRemaining;
        private int chargeRemainingInPercent;
        private ConnectionState connectionState;
        private int current;
        private int designCapacity;
        private int fullChargeCapacity;
        private boolean isBeingCharged;
        private boolean isBigBattery;
        private boolean isSingleBattery;
        private int lifetimeRemaining;
        private int numberOfDischarges;
        private SelfHeatingState selfHeatingState;
        private float temperature;
        private int voltage;

        static BatteryCellVoltageLevel access$000(Builder batteryState$Builder0) {
        }

        static int access$100(Builder batteryState$Builder0) {
        }

        static boolean access$1000(Builder batteryState$Builder0) {
        }

        static boolean access$1100(Builder batteryState$Builder0) {
        }

        static boolean access$1200(Builder batteryState$Builder0) {
        }

        static ConnectionState access$1300(Builder batteryState$Builder0) {
        }

        static SelfHeatingState access$1400(Builder batteryState$Builder0) {
        }

        static int access$200(Builder batteryState$Builder0) {
        }

        static int access$300(Builder batteryState$Builder0) {
            return batteryState$Builder0.chargeRemaining;
        }

        static int access$400(Builder batteryState$Builder0) {
        }

        static int access$500(Builder batteryState$Builder0) {
        }

        static int access$600(Builder batteryState$Builder0) {
        }

        static int access$700(Builder batteryState$Builder0) {
        }

        static float access$800(Builder batteryState$Builder0) {
        }

        static int access$900(Builder batteryState$Builder0) {
        }

        public BatteryState build() {
        }

        public Builder cellVoltageLevel(BatteryCellVoltageLevel batteryCellVoltageLevel0) {
        }

        public Builder chargeRemaining(int v) {
            this.chargeRemaining = v;
            return this;
        }

        public Builder chargeRemainingInPercent(int v) {
            this.chargeRemainingInPercent = v;
            return this;
        }

        public Builder connectionState(ConnectionState connectionState0) {
        }

        public Builder current(int v) {
            this.current = v;
            return this;
        }

        public Builder designCapacity(int v) {
            this.designCapacity = v;
            return this;
        }

        public Builder fullChargeCapacity(int v) {
        }

        public Builder isBeingCharged(boolean z) {
        }

        public Builder isBigBattery(boolean z) {
        }

        public Builder isSingleBattery(boolean z) {
        }

        public Builder lifetimeRemaining(int v) {
        }

        public Builder numberOfDischarges(int v) {
        }

        public Builder selfHeatingState(SelfHeatingState selfHeatingState0) {
        }

        public Builder temperature(float f) {
        }

        public Builder voltage(int v) {
        }
    }

    public interface Callback {
        void onUpdate(BatteryState arg1);
    }

    private final BatteryCellVoltageLevel cellVoltageLevel;
    private final int chargeRemaining;
    private final int chargeRemainingInPercent;
    private final ConnectionState connectionState;
    private final int current;
    private final int designCapacity;
    private final int fullChargeCapacity;
    private final boolean isBeingCharged;
    private final boolean isBigBattery;
    private final boolean isSingleBattery;
    private final int lifetimeRemaining;
    private final int numberOfDischarges;
    private final SelfHeatingState selfHeatingState;
    private final float temperature;
    private final int voltage;

    private BatteryState(Builder batteryState$Builder0) {
    }

    BatteryState(Builder batteryState$Builder0, dji.common.battery.BatteryState.1 batteryState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BatteryCellVoltageLevel getCellVoltageLevel() {
    }

    public int getChargeRemaining() {
    }

    public int getChargeRemainingInPercent() {
    }

    public ConnectionState getConnectionState() {
        return this.connectionState;
    }

    public int getCurrent() {
    }

    public int getDesignCapacity() {
    }

    public int getFullChargeCapacity() {
    }

    public int getLifetimeRemaining() {
    }

    public int getNumberOfDischarges() {
    }

    public SelfHeatingState getSelfHeatingState() {
        return this.selfHeatingState;
    }

    public float getTemperature() {
    }

    public int getVoltage() {
        return this.voltage;
    }

    @Override
    public int hashCode() {
    }

    public boolean isBeingCharged() {
    }

    public boolean isBigBattery() {
    }

    public boolean isInSingleBatteryMode() {
    }

    class dji.common.battery.BatteryState.1 {
    }

}

