package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorSpray extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public SprayActionType action_type;
        public Float flow_speed;
        public Float flow_speed_per_mu;
        public Integer flow_speed_valid_float;
        public Integer spray_mode;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SprayActionType sprayActionType0) {
        }

        public Builder aw(Integer integer0) {
        }

        public Builder ax(Integer integer0) {
        }

        public Builder b(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder c(Float float0) {
        }

        public WaypointActionOperatorSpray ehe() {
            return new WaypointActionOperatorSpray(this.action_type, this.spray_mode, this.flow_speed_valid_float, this.flow_speed, this.flow_speed_per_mu, super.cFk());
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorSpray extends ProtoAdapter {
        public WaypointActionOperatorSpray OO000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionOperatorSpray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorSpray waypointActionOperatorSpray0) {
            Builder waypointActionOperatorSpray$Builder0 = waypointActionOperatorSpray0.newBuilder();
            waypointActionOperatorSpray$Builder0.cFj();
            return waypointActionOperatorSpray$Builder0.ehe();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorSpray waypointActionOperatorSpray0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.OO000(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorSpray waypointActionOperatorSpray0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointActionOperatorSpray)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final SprayActionType DEFAULT_ACTION_TYPE;
    public static final Float DEFAULT_FLOW_SPEED;
    public static final Float DEFAULT_FLOW_SPEED_PER_MU;
    public static final Integer DEFAULT_FLOW_SPEED_VALID_FLOAT;
    public static final Integer DEFAULT_SPRAY_MODE;
    public final SprayActionType action_type;
    public final Float flow_speed;
    public final Float flow_speed_per_mu;
    public final Integer flow_speed_valid_float;
    private static final long serialVersionUID;
    public final Integer spray_mode;

    static {
    }

    public WaypointActionOperatorSpray(SprayActionType sprayActionType0, Integer integer0, Integer integer1, Float float0, Float float1) {
    }

    public WaypointActionOperatorSpray(SprayActionType sprayActionType0, Integer integer0, Integer integer1, Float float0, Float float1, ByteString byteString0) {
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
        if(this.action_type != null) {
            stringBuilder0.append(", action_type=");
            stringBuilder0.append(this.action_type);
        }
        if(this.spray_mode != null) {
            stringBuilder0.append(", spray_mode=");
            stringBuilder0.append(this.spray_mode);
        }
        if(this.flow_speed_valid_float != null) {
            stringBuilder0.append(", flow_speed_valid_float=");
            stringBuilder0.append(this.flow_speed_valid_float);
        }
        if(this.flow_speed != null) {
            stringBuilder0.append(", flow_speed=");
            stringBuilder0.append(this.flow_speed);
        }
        if(this.flow_speed_per_mu != null) {
            stringBuilder0.append(", flow_speed_per_mu=");
            stringBuilder0.append(this.flow_speed_per_mu);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointActionOperatorSpray{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

