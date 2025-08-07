package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionAssociateTriggerParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer associate_action_id;
        public AssociateType associate_type;
        public Float waiting_time;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssociateType associateType0) {
            this.associate_type = associateType0;
            return this;
        }

        public Builder au(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionAssociateTriggerParam egX() {
        }

        public Builder sometimesNaive(Float float0) {
        }
    }

    static final class ProtoAdapter_WaypointActionAssociateTriggerParam extends ProtoAdapter {
        ProtoAdapter_WaypointActionAssociateTriggerParam() {
            super(FieldEncoding.LENGTH_DELIMITED, WaypointActionAssociateTriggerParam.class);
        }

        public WaypointActionAssociateTriggerParam O0(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionAssociateTriggerParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0) throws IOException {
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
    public static final Integer DEFAULT_ASSOCIATE_ACTION_ID;
    public static final AssociateType DEFAULT_ASSOCIATE_TYPE;
    public static final Float DEFAULT_WAITING_TIME;
    public final Integer associate_action_id;
    public final AssociateType associate_type;
    private static final long serialVersionUID;
    public final Float waiting_time;

    static {
        WaypointActionAssociateTriggerParam.ADAPTER = new ProtoAdapter_WaypointActionAssociateTriggerParam();
        WaypointActionAssociateTriggerParam.DEFAULT_ASSOCIATE_TYPE = AssociateType.AssociateTypeUnknown;
        WaypointActionAssociateTriggerParam.DEFAULT_WAITING_TIME = (float)0.0f;
        WaypointActionAssociateTriggerParam.DEFAULT_ASSOCIATE_ACTION_ID = (int)0;
    }

    public WaypointActionAssociateTriggerParam(AssociateType associateType0, Float float0, Integer integer0) {
    }

    public WaypointActionAssociateTriggerParam(AssociateType associateType0, Float float0, Integer integer0, ByteString byteString0) {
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

