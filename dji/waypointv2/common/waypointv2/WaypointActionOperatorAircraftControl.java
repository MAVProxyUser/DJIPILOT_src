package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorAircraftControl extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public AircraftControlActionType action_type;
        public ActuatorAircraftControlRotateYawParam rotate_yaw_param;
        public ActuatorAircraftControlStartStopFlyParam start_stop_fly_param;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftControlActionType aircraftControlActionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionOperatorAircraftControl egZ() {
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorAircraftControl extends ProtoAdapter {
        public WaypointActionOperatorAircraftControl OO00000000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionOperatorAircraftControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0) {
            Builder waypointActionOperatorAircraftControl$Builder0 = waypointActionOperatorAircraftControl0.newBuilder();
            if(waypointActionOperatorAircraftControl$Builder0.rotate_yaw_param != null) {
                waypointActionOperatorAircraftControl$Builder0.rotate_yaw_param = (ActuatorAircraftControlRotateYawParam)ActuatorAircraftControlRotateYawParam.ADAPTER.ee(waypointActionOperatorAircraftControl$Builder0.rotate_yaw_param);
            }
            if(waypointActionOperatorAircraftControl$Builder0.start_stop_fly_param != null) {
                waypointActionOperatorAircraftControl$Builder0.start_stop_fly_param = (ActuatorAircraftControlStartStopFlyParam)ActuatorAircraftControlStartStopFlyParam.ADAPTER.ee(waypointActionOperatorAircraftControl$Builder0.start_stop_fly_param);
            }
            waypointActionOperatorAircraftControl$Builder0.cFj();
            return waypointActionOperatorAircraftControl$Builder0.egZ();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final AircraftControlActionType DEFAULT_ACTION_TYPE;
    public final AircraftControlActionType action_type;
    public final ActuatorAircraftControlRotateYawParam rotate_yaw_param;
    private static final long serialVersionUID;
    public final ActuatorAircraftControlStartStopFlyParam start_stop_fly_param;

    static {
    }

    public WaypointActionOperatorAircraftControl(AircraftControlActionType aircraftControlActionType0, ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0, ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) {
        this(aircraftControlActionType0, actuatorAircraftControlRotateYawParam0, actuatorAircraftControlStartStopFlyParam0, ByteString.EMPTY);
    }

    public WaypointActionOperatorAircraftControl(AircraftControlActionType aircraftControlActionType0, ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0, ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

