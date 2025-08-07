package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorGimbal extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public GimbalActionType action_type;
        public ActuatorAircraftControlGimbalParam aircraft_control_gimbal_param;
        public ActuatorGimbalRotateParam rotate_param;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorGimbalRotateParam actuatorGimbalRotateParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalActionType gimbalActionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionOperatorGimbal ehb() {
            return new WaypointActionOperatorGimbal(this.action_type, this.rotate_param, this.aircraft_control_gimbal_param, super.cFk());
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorGimbal extends ProtoAdapter {
        public WaypointActionOperatorGimbal OO000000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionOperatorGimbal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorGimbal waypointActionOperatorGimbal0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorGimbal waypointActionOperatorGimbal0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.OO000000(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorGimbal waypointActionOperatorGimbal0) throws IOException {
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
    public static final GimbalActionType DEFAULT_ACTION_TYPE;
    public final GimbalActionType action_type;
    public final ActuatorAircraftControlGimbalParam aircraft_control_gimbal_param;
    public final ActuatorGimbalRotateParam rotate_param;
    private static final long serialVersionUID;

    static {
    }

    public WaypointActionOperatorGimbal(GimbalActionType gimbalActionType0, ActuatorGimbalRotateParam actuatorGimbalRotateParam0, ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0) {
    }

    public WaypointActionOperatorGimbal(GimbalActionType gimbalActionType0, ActuatorGimbalRotateParam actuatorGimbalRotateParam0, ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

