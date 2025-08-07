package dji.common.accessory;

public class AccessoryAggregationState {
    public static final class Builder {
        private boolean beaconConnected;
        private boolean rtkDongleConnected;
        private boolean speakerConnected;
        private boolean spotlightConnected;

        static boolean access$000(Builder accessoryAggregationState$Builder0) {
        }

        static boolean access$100(Builder accessoryAggregationState$Builder0) {
            return accessoryAggregationState$Builder0.spotlightConnected;
        }

        static boolean access$200(Builder accessoryAggregationState$Builder0) {
        }

        static boolean access$300(Builder accessoryAggregationState$Builder0) {
        }

        public Builder beaconConnected(boolean z) {
        }

        public AccessoryAggregationState build() {
        }

        public Builder rtkDongleConnected(boolean z) {
            this.rtkDongleConnected = z;
            return this;
        }

        public Builder speakerConnected(boolean z) {
        }

        public Builder spotlightConnected(boolean z) {
        }
    }

    public interface Callback {
        void onUpdate(AccessoryAggregationState arg1);
    }

    private final boolean beaconConnected;
    private final boolean rtkDongleConnected;
    private final boolean speakerConnected;
    private final boolean spotlightConnected;

    private AccessoryAggregationState(Builder accessoryAggregationState$Builder0) {
    }

    AccessoryAggregationState(Builder accessoryAggregationState$Builder0, dji.common.accessory.AccessoryAggregationState.1 accessoryAggregationState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isBeaconConnected() {
    }

    public boolean isRtkDongleConnected() {
        return this.rtkDongleConnected;
    }

    public boolean isSpeakerConnected() {
    }

    public boolean isSpotlightConnected() {
    }

    class dji.common.accessory.AccessoryAggregationState.1 {
    }

}

