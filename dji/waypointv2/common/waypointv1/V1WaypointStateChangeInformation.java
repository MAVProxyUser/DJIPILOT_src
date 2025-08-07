package dji.waypointv2.common.waypointv1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class V1WaypointStateChangeInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public V1AbstractionState cur_state;
        public ByteString data;
        public V1AbstractionEvent event;
        public V1AbstractionState pre_state;

        public Builder Wwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1AbstractionState v1AbstractionState0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1AbstractionEvent v1AbstractionEvent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1AbstractionState v1AbstractionState0) {
            this.pre_state = v1AbstractionState0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WaypointStateChangeInformation egt() {
        }
    }

    static final class ProtoAdapter_V1WaypointStateChangeInformation extends ProtoAdapter {
        public V1WaypointStateChangeInformation Illllllllllll(ProtoReader protoReader0) throws IOException {
            Builder v1WaypointStateChangeInformation$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return v1WaypointStateChangeInformation$Builder0.egt();
                }
                case 1: {
                    try {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1AbstractionState)V1AbstractionState.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    }
                    catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                    }
                    goto label_2;
                }
                case 2: {
                    try {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1AbstractionState)V1AbstractionState.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    }
                    catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException1) {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException1.value));
                    }
                    goto label_2;
                }
                case 3: {
                    try {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1AbstractionEvent)V1AbstractionEvent.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    }
                    catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException2) {
                        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException2.value));
                    }
                    goto label_2;
                }
                case 4: {
                    v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwww(((ByteString)ProtoAdapter.iAy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public V1WaypointStateChangeInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointStateChangeInformation v1WaypointStateChangeInformation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointStateChangeInformation v1WaypointStateChangeInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WaypointStateChangeInformation v1WaypointStateChangeInformation0) throws IOException {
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
    public static final V1AbstractionState DEFAULT_CUR_STATE;
    public static final ByteString DEFAULT_DATA;
    public static final V1AbstractionEvent DEFAULT_EVENT;
    public static final V1AbstractionState DEFAULT_PRE_STATE;
    public final V1AbstractionState cur_state;
    public final ByteString data;
    public final V1AbstractionEvent event;
    public final V1AbstractionState pre_state;
    private static final long serialVersionUID;

    static {
    }

    public V1WaypointStateChangeInformation(V1AbstractionState v1AbstractionState0, V1AbstractionState v1AbstractionState1, V1AbstractionEvent v1AbstractionEvent0, ByteString byteString0) {
    }

    public V1WaypointStateChangeInformation(V1AbstractionState v1AbstractionState0, V1AbstractionState v1AbstractionState1, V1AbstractionEvent v1AbstractionEvent0, ByteString byteString0, ByteString byteString1) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof V1WaypointStateChangeInformation) ? false : (this.unknownFields().equals(((V1WaypointStateChangeInformation)object0).unknownFields())) && (Internal.equals(this.pre_state, ((V1WaypointStateChangeInformation)object0).pre_state)) && (Internal.equals(this.cur_state, ((V1WaypointStateChangeInformation)object0).cur_state)) && (Internal.equals(this.event, ((V1WaypointStateChangeInformation)object0).event)) && (Internal.equals(this.data, ((V1WaypointStateChangeInformation)object0).data));
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder v1WaypointStateChangeInformation$Builder0 = new Builder();
        v1WaypointStateChangeInformation$Builder0.pre_state = this.pre_state;
        v1WaypointStateChangeInformation$Builder0.cur_state = this.cur_state;
        v1WaypointStateChangeInformation$Builder0.event = this.event;
        v1WaypointStateChangeInformation$Builder0.data = this.data;
        v1WaypointStateChangeInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return v1WaypointStateChangeInformation$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

