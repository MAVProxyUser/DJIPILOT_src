package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorAircraftControlStartStopFlyParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean is_start;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorAircraftControlStartStopFlyParam egG() {
        }

        public Builder ez(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_ActuatorAircraftControlStartStopFlyParam extends ProtoAdapter {
        ProtoAdapter_ActuatorAircraftControlStartStopFlyParam() {
            super(FieldEncoding.LENGTH_DELIMITED, ActuatorAircraftControlStartStopFlyParam.class);
        }

        public ActuatorAircraftControlStartStopFlyParam IIllllllll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorAircraftControlStartStopFlyParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorAircraftControlStartStopFlyParam actuatorAircraftControlStartStopFlyParam0) throws IOException {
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
    public static final Boolean DEFAULT_IS_START;
    public final Boolean is_start;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorAircraftControlStartStopFlyParam(Boolean boolean0) {
        this(boolean0, ByteString.EMPTY);
    }

    public ActuatorAircraftControlStartStopFlyParam(Boolean boolean0, ByteString byteString0) {
        super(ActuatorAircraftControlStartStopFlyParam.ADAPTER, byteString0);
        this.is_start = boolean0;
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
        Builder actuatorAircraftControlStartStopFlyParam$Builder0 = new Builder();
        actuatorAircraftControlStartStopFlyParam$Builder0.is_start = this.is_start;
        actuatorAircraftControlStartStopFlyParam$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return actuatorAircraftControlStartStopFlyParam$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

