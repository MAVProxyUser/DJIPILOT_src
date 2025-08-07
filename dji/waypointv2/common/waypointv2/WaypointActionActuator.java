package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionActuator extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer actuator_index;
        public WaypointActionActuatorType actuator_type;
        public WaypointActionOperatorAircraftControl aircraft_control_operator;
        public WaypointActionOperatorCamera camera_operator;
        public WaypointActionOperatorGimbal gimbal_operator;
        public WaypointActionOperatorNavigation navigation_operator;
        public WaypointActionOperatorPayload payload_control_operator;
        public WaypointActionOperatorSpray spray_operator;
        public Integer sub_actuator_index;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionActuatorType waypointActionActuatorType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorCamera waypointActionOperatorCamera0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorGimbal waypointActionOperatorGimbal0) {
            this.gimbal_operator = waypointActionOperatorGimbal0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorNavigation waypointActionOperatorNavigation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorPayload waypointActionOperatorPayload0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorSpray waypointActionOperatorSpray0) {
        }

        public Builder as(Integer integer0) {
        }

        public Builder at(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionActuator egW() {
        }
    }

    static final class ProtoAdapter_WaypointActionActuator extends ProtoAdapter {
        public WaypointActionActuator O00(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionActuator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionActuator waypointActionActuator0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionActuator waypointActionActuator0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionActuator waypointActionActuator0) throws IOException {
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
    public static final Integer DEFAULT_ACTUATOR_INDEX;
    public static final WaypointActionActuatorType DEFAULT_ACTUATOR_TYPE;
    public static final Integer DEFAULT_SUB_ACTUATOR_INDEX;
    public final Integer actuator_index;
    public final WaypointActionActuatorType actuator_type;
    public final WaypointActionOperatorAircraftControl aircraft_control_operator;
    public final WaypointActionOperatorCamera camera_operator;
    public final WaypointActionOperatorGimbal gimbal_operator;
    public final WaypointActionOperatorNavigation navigation_operator;
    public final WaypointActionOperatorPayload payload_control_operator;
    private static final long serialVersionUID;
    public final WaypointActionOperatorSpray spray_operator;
    public final Integer sub_actuator_index;

    static {
    }

    public WaypointActionActuator(WaypointActionActuatorType waypointActionActuatorType0, Integer integer0, Integer integer1, WaypointActionOperatorSpray waypointActionOperatorSpray0, WaypointActionOperatorCamera waypointActionOperatorCamera0, WaypointActionOperatorGimbal waypointActionOperatorGimbal0, WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0, WaypointActionOperatorPayload waypointActionOperatorPayload0, WaypointActionOperatorNavigation waypointActionOperatorNavigation0) {
    }

    public WaypointActionActuator(WaypointActionActuatorType waypointActionActuatorType0, Integer integer0, Integer integer1, WaypointActionOperatorSpray waypointActionOperatorSpray0, WaypointActionOperatorCamera waypointActionOperatorCamera0, WaypointActionOperatorGimbal waypointActionOperatorGimbal0, WaypointActionOperatorAircraftControl waypointActionOperatorAircraftControl0, WaypointActionOperatorPayload waypointActionOperatorPayload0, WaypointActionOperatorNavigation waypointActionOperatorNavigation0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.actuator_type == null ? 0 : this.actuator_type.hashCode();
            int v4 = this.actuator_index == null ? 0 : this.actuator_index.hashCode();
            int v5 = this.sub_actuator_index == null ? 0 : this.sub_actuator_index.hashCode();
            int v6 = this.spray_operator == null ? 0 : this.spray_operator.hashCode();
            int v7 = this.camera_operator == null ? 0 : this.camera_operator.hashCode();
            int v8 = this.gimbal_operator == null ? 0 : this.gimbal_operator.hashCode();
            int v9 = this.aircraft_control_operator == null ? 0 : this.aircraft_control_operator.hashCode();
            int v10 = this.payload_control_operator == null ? 0 : this.payload_control_operator.hashCode();
            WaypointActionOperatorNavigation waypointActionOperatorNavigation0 = this.navigation_operator;
            if(waypointActionOperatorNavigation0 != null) {
                v2 = waypointActionOperatorNavigation0.hashCode();
            }
            v = ((((((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v7) * 37 + v8) * 37 + v9) * 37 + v10) * 37 + v2;
            this.hashCode = v;
        }
        return v;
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

