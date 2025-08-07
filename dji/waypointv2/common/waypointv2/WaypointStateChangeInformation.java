package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointStateChangeInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public AbstractionState cur_state;
        public ByteString data;
        public AbstractionEvent event;
        public AbstractionState pre_state;

        public Builder Wwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
            this.data = byteString0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionState abstractionState0) {
            this.cur_state = abstractionState0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionEvent abstractionEvent0) {
            this.event = abstractionEvent0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionState abstractionState0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointStateChangeInformation eho() {
        }
    }

    static final class ProtoAdapter_WaypointStateChangeInformation extends ProtoAdapter {
        public WaypointStateChangeInformation QQOO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointStateChangeInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointStateChangeInformation waypointStateChangeInformation0) {
            Builder waypointStateChangeInformation$Builder0 = waypointStateChangeInformation0.newBuilder();
            waypointStateChangeInformation$Builder0.cFj();
            return waypointStateChangeInformation$Builder0.eho();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointStateChangeInformation waypointStateChangeInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointStateChangeInformation waypointStateChangeInformation0) throws IOException {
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
    public static final AbstractionState DEFAULT_CUR_STATE;
    public static final ByteString DEFAULT_DATA;
    public static final AbstractionEvent DEFAULT_EVENT;
    public static final AbstractionState DEFAULT_PRE_STATE;
    public final AbstractionState cur_state;
    public final ByteString data;
    public final AbstractionEvent event;
    public final AbstractionState pre_state;
    private static final long serialVersionUID;

    static {
        WaypointStateChangeInformation.ADAPTER = new ProtoAdapter_WaypointStateChangeInformation();
        WaypointStateChangeInformation.DEFAULT_PRE_STATE = AbstractionState.AbstractionStateUnknown;
        WaypointStateChangeInformation.DEFAULT_CUR_STATE = AbstractionState.AbstractionStateUnknown;
        WaypointStateChangeInformation.DEFAULT_EVENT = AbstractionEvent.Initialized;
        WaypointStateChangeInformation.DEFAULT_DATA = ByteString.EMPTY;
    }

    public WaypointStateChangeInformation(AbstractionState abstractionState0, AbstractionState abstractionState1, AbstractionEvent abstractionEvent0, ByteString byteString0) {
        this(abstractionState0, abstractionState1, abstractionEvent0, byteString0, ByteString.EMPTY);
    }

    public WaypointStateChangeInformation(AbstractionState abstractionState0, AbstractionState abstractionState1, AbstractionEvent abstractionEvent0, ByteString byteString0, ByteString byteString1) {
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.pre_state != null) {
            stringBuilder0.append(", pre_state=");
            stringBuilder0.append(this.pre_state);
        }
        if(this.cur_state != null) {
            stringBuilder0.append(", cur_state=");
            stringBuilder0.append(this.cur_state);
        }
        if(this.event != null) {
            stringBuilder0.append(", event=");
            stringBuilder0.append(this.event);
        }
        if(this.data != null) {
            stringBuilder0.append(", data=");
            stringBuilder0.append(this.data);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointStateChangeInformation{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

