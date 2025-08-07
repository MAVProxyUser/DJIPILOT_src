package dji.common.mission.waypointv2.Action;

public class WaypointPayloadOperationParam {
    public static final class Builder {
        private int payloadIndex;
        private int payloadOperation;
        private int payloadType;

        static int access$000(Builder waypointPayloadOperationParam$Builder0) {
            return waypointPayloadOperationParam$Builder0.payloadType;
        }

        static int access$100(Builder waypointPayloadOperationParam$Builder0) {
        }

        static int access$200(Builder waypointPayloadOperationParam$Builder0) {
            return waypointPayloadOperationParam$Builder0.payloadOperation;
        }

        public WaypointPayloadOperationParam build() {
        }

        public Builder setPayloadIndex(int v) {
            this.payloadIndex = v;
            return this;
        }

        public Builder setPayloadOperation(int v) {
        }

        public Builder setPayloadType(int v) {
        }
    }

    private final int payloadIndex;
    private final int payloadOperation;
    private final int payloadType;

    public WaypointPayloadOperationParam(Builder waypointPayloadOperationParam$Builder0) {
    }

    public int getPayloadIndex() {
        return this.payloadIndex;
    }

    public int getPayloadOperation() {
    }

    public int getPayloadType() {
    }
}

