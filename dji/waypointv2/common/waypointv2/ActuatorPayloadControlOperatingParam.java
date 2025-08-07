package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorPayloadControlOperatingParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer controller_index;
        public Integer controller_type;
        public Integer controller_value;

        public Builder al(Integer integer0) {
        }

        public Builder am(Integer integer0) {
        }

        public Builder an(Integer integer0) {
            this.controller_value = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorPayloadControlOperatingParam egP() {
        }
    }

    static final class ProtoAdapter_ActuatorPayloadControlOperatingParam extends ProtoAdapter {
        public ActuatorPayloadControlOperatingParam O000000000(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorPayloadControlOperatingParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorPayloadControlOperatingParam actuatorPayloadControlOperatingParam0) throws IOException {
            if(actuatorPayloadControlOperatingParam0.controller_type != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, actuatorPayloadControlOperatingParam0.controller_type);
            }
            if(actuatorPayloadControlOperatingParam0.controller_index != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, actuatorPayloadControlOperatingParam0.controller_index);
            }
            if(actuatorPayloadControlOperatingParam0.controller_value != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, actuatorPayloadControlOperatingParam0.controller_value);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(actuatorPayloadControlOperatingParam0.unknownFields());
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
    public static final Integer DEFAULT_CONTROLLER_INDEX;
    public static final Integer DEFAULT_CONTROLLER_TYPE;
    public static final Integer DEFAULT_CONTROLLER_VALUE;
    public final Integer controller_index;
    public final Integer controller_type;
    public final Integer controller_value;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorPayloadControlOperatingParam(Integer integer0, Integer integer1, Integer integer2) {
    }

    public ActuatorPayloadControlOperatingParam(Integer integer0, Integer integer1, Integer integer2, ByteString byteString0) {
        super(ActuatorPayloadControlOperatingParam.ADAPTER, byteString0);
        this.controller_type = integer0;
        this.controller_index = integer1;
        this.controller_value = integer2;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.controller_type != null) {
            stringBuilder0.append(", controller_type=");
            stringBuilder0.append(this.controller_type);
        }
        if(this.controller_index != null) {
            stringBuilder0.append(", controller_index=");
            stringBuilder0.append(this.controller_index);
        }
        if(this.controller_value != null) {
            stringBuilder0.append(", controller_value=");
            stringBuilder0.append(this.controller_value);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ActuatorPayloadControlOperatingParam{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

