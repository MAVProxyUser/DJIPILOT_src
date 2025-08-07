package dji.common.battery;

public class AggregationState {
    public static final class Builder {
        private boolean anyBatteryDisconnected;
        private BatteryOverview[] batteryOverviews;
        private boolean cellDamaged;
        private int chargeRemaining;
        private int chargeRemainingInPercent;
        private int current;
        private boolean firmwareDifferenceDetected;
        private int fullChargeCapacity;
        private int highestTemperature;
        private boolean lowCellVoltageDetected;
        private int numberOfConnectedBatteries;
        private int voltage;
        private boolean voltageDifferenceDetected;

        static BatteryOverview[] access$000(Builder aggregationState$Builder0) {
        }

        static int access$100(Builder aggregationState$Builder0) {
        }

        static boolean access$1000(Builder aggregationState$Builder0) {
        }

        static boolean access$1100(Builder aggregationState$Builder0) {
        }

        static boolean access$1200(Builder aggregationState$Builder0) {
        }

        static int access$200(Builder aggregationState$Builder0) {
        }

        static int access$300(Builder aggregationState$Builder0) {
        }

        static int access$400(Builder aggregationState$Builder0) {
        }

        static int access$500(Builder aggregationState$Builder0) {
        }

        static int access$600(Builder aggregationState$Builder0) {
        }

        static int access$700(Builder aggregationState$Builder0) {
        }

        static boolean access$900(Builder aggregationState$Builder0) {
            return aggregationState$Builder0.voltageDifferenceDetected;
        }

        public Builder anyBatteryDisconnected(boolean z) {
        }

        public Builder batteryOverviews(BatteryOverview[] arr_batteryOverview) {
        }

        public AggregationState build() {
        }

        public Builder cellDamaged(boolean z) {
            this.cellDamaged = z;
            return this;
        }

        public Builder chargeRemaining(int v) {
            this.chargeRemaining = v;
            return this;
        }

        public Builder chargeRemainingInPercent(int v) {
            this.chargeRemainingInPercent = v;
            return this;
        }

        public Builder current(int v) {
            this.current = v;
            return this;
        }

        public Builder firmwareDifferenceDetected(boolean z) {
        }

        public Builder fullChargeCapacity(int v) {
        }

        public Builder highestTemperature(int v) {
            this.highestTemperature = v;
            return this;
        }

        public Builder lowCellVoltageDetected(boolean z) {
        }

        public Builder numberOfConnectedBatteries(int v) {
        }

        public Builder voltage(int v) {
            this.voltage = v;
            return this;
        }

        public Builder voltageDifferenceDetected(boolean z) {
            this.voltageDifferenceDetected = z;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(AggregationState arg1);
    }

    private final boolean anyBatteryDisconnected;
    private final BatteryOverview[] batteryOverviews;
    private final boolean cellDamaged;
    private final int chargeRemaining;
    private final int chargeRemainingInPercent;
    private final int current;
    private final boolean firmwareDifferenceDetected;
    private final int fullChargeCapacity;
    private final int highestTemperature;
    private final boolean lowCellVoltageDetected;
    private final int numberOfConnectedBatteries;
    private final int voltage;
    private final boolean voltageDifferenceDetected;

    private AggregationState(Builder aggregationState$Builder0) {
        this.batteryOverviews = Builder.access$000(aggregationState$Builder0);
        this.voltage = Builder.access$100(aggregationState$Builder0);
        this.current = Builder.access$200(aggregationState$Builder0);
        this.fullChargeCapacity = Builder.access$300(aggregationState$Builder0);
        this.chargeRemaining = Builder.access$400(aggregationState$Builder0);
        this.chargeRemainingInPercent = Builder.access$500(aggregationState$Builder0);
        this.numberOfConnectedBatteries = Builder.access$600(aggregationState$Builder0);
        this.highestTemperature = Builder.access$700(aggregationState$Builder0);
        this.anyBatteryDisconnected = aggregationState$Builder0.anyBatteryDisconnected;
        this.voltageDifferenceDetected = Builder.access$900(aggregationState$Builder0);
        this.lowCellVoltageDetected = Builder.access$1000(aggregationState$Builder0);
        this.cellDamaged = Builder.access$1100(aggregationState$Builder0);
        this.firmwareDifferenceDetected = Builder.access$1200(aggregationState$Builder0);
    }

    AggregationState(Builder aggregationState$Builder0, dji.common.battery.AggregationState.1 aggregationState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BatteryOverview[] getBatteryOverviews() {
    }

    public int getChargeRemaining() {
    }

    public int getChargeRemainingInPercent() {
        return this.chargeRemainingInPercent;
    }

    public int getCurrent() {
    }

    public int getFullChargeCapacity() {
    }

    public int getHighestTemperature() {
    }

    public int getNumberOfConnectedBatteries() {
        return this.numberOfConnectedBatteries;
    }

    public int getVoltage() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAnyBatteryDisconnected() {
        return this.anyBatteryDisconnected;
    }

    public boolean isCellDamaged() {
    }

    public boolean isFirmwareDifferenceDetected() {
    }

    public boolean isLowCellVoltageDetected() {
    }

    public boolean isVoltageDifferenceDetected() {
        return this.voltageDifferenceDetected;
    }

    class dji.common.battery.AggregationState.1 {
    }

}

