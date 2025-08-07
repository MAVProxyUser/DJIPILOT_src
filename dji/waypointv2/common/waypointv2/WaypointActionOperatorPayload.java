package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorPayload extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public PayloadControlActionType action_type;
        public ActuatorPayloadControlOperatingParam operating_param;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadControlActionType payloadControlActionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ehd();
        }

        public WaypointActionOperatorPayload ehd() {
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorPayload extends ProtoAdapter {
        ProtoAdapter_WaypointActionOperatorPayload() {
            super(FieldEncoding.LENGTH_DELIMITED, WaypointActionOperatorPayload.class);
        }

        public WaypointActionOperatorPayload OO0000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionOperatorPayload Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorPayload waypointActionOperatorPayload0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorPayload waypointActionOperatorPayload0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorPayload waypointActionOperatorPayload0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((WaypointActionOperatorPayload)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final PayloadControlActionType DEFAULT_ACTION_TYPE;
    public final PayloadControlActionType action_type;
    public final ActuatorPayloadControlOperatingParam operating_param;
    private static final long serialVersionUID;

    static {
    }

    public WaypointActionOperatorPayload(PayloadControlActionType payloadControlActionType0, ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) {
    }

    public WaypointActionOperatorPayload(PayloadControlActionType payloadControlActionType0, ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof WaypointActionOperatorPayload) ? false : (this.unknownFields().equals(((WaypointActionOperatorPayload)object0).unknownFields())) && (Internal.equals(this.action_type, ((WaypointActionOperatorPayload)object0).action_type)) && (Internal.equals(this.operating_param, ((WaypointActionOperatorPayload)object0).operating_param));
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

