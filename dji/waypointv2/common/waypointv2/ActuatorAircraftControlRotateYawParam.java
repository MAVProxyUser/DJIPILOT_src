package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorAircraftControlRotateYawParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean is_clockwise;
        public Boolean is_relative;
        public Float yaw_angle;

        public Builder Mmmmmmmmm(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorAircraftControlRotateYawParam egF() {
        }

        public Builder ex(Boolean boolean0) {
        }

        public Builder ey(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_ActuatorAircraftControlRotateYawParam extends ProtoAdapter {
        public ActuatorAircraftControlRotateYawParam IIlllllllll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorAircraftControlRotateYawParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0) {
            int v = 0;
            int v1 = actuatorAircraftControlRotateYawParam0.is_relative == null ? 0 : ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwww(1, actuatorAircraftControlRotateYawParam0.is_relative);
            int v2 = actuatorAircraftControlRotateYawParam0.is_clockwise == null ? 0 : ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwww(2, actuatorAircraftControlRotateYawParam0.is_clockwise);
            if(actuatorAircraftControlRotateYawParam0.yaw_angle != null) {
                v = ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(3, actuatorAircraftControlRotateYawParam0.yaw_angle);
            }
            return v1 + v2 + v + actuatorAircraftControlRotateYawParam0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorAircraftControlRotateYawParam actuatorAircraftControlRotateYawParam0) throws IOException {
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
    public static final Boolean DEFAULT_IS_CLOCKWISE;
    public static final Boolean DEFAULT_IS_RELATIVE;
    public static final Float DEFAULT_YAW_ANGLE;
    public final Boolean is_clockwise;
    public final Boolean is_relative;
    private static final long serialVersionUID;
    public final Float yaw_angle;

    static {
    }

    public ActuatorAircraftControlRotateYawParam(Boolean boolean0, Boolean boolean1, Float float0) {
    }

    public ActuatorAircraftControlRotateYawParam(Boolean boolean0, Boolean boolean1, Float float0, ByteString byteString0) {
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

