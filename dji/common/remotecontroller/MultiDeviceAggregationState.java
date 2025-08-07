package dji.common.remotecontroller;

public class MultiDeviceAggregationState {
    public static final class Builder {
        private MultiDeviceState aircraftState;
        private MultiDeviceState rtkBaseStationState;

        public Builder aircraftMultiDeviceState(MultiDeviceState multiDeviceState0) {
        }

        public Builder baseStationSDRMultiDeviceState(MultiDeviceState multiDeviceState0) {
        }

        public MultiDeviceAggregationState build() {
        }
    }

    public interface Callback {
        void onMultiDeviceAggregationStateChanged(MultiDeviceAggregationState arg1);
    }

    private MultiDeviceState aircraftState;
    private MultiDeviceState rtkBaseStationState;

    private MultiDeviceAggregationState(Builder multiDeviceAggregationState$Builder0) {
        this.aircraftState = multiDeviceAggregationState$Builder0.aircraftState;
        this.rtkBaseStationState = multiDeviceAggregationState$Builder0.rtkBaseStationState;
    }

    MultiDeviceAggregationState(Builder multiDeviceAggregationState$Builder0, dji.common.remotecontroller.MultiDeviceAggregationState.1 multiDeviceAggregationState$10) {
        this(multiDeviceAggregationState$Builder0);
    }

    public MultiDeviceState getAircraftState() {
    }

    public MultiDeviceState getRtkBaseStationState() {
    }

    class dji.common.remotecontroller.MultiDeviceAggregationState.1 {
    }

}

