package dji.waypointv2.common.waypointv1;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointAction extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer action_param;
        public ActionType action_type;

        public Builder K(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionType actionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointAction egu() {
        }
    }

    static final class ProtoAdapter_WaypointAction extends ProtoAdapter {
        public WaypointAction Illlllllllll(ProtoReader protoReader0) throws IOException {
        }

        public WaypointAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointAction waypointAction0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointAction waypointAction0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illlllllllll(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointAction waypointAction0) throws IOException {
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
    public static final Integer DEFAULT_ACTION_PARAM;
    public static final ActionType DEFAULT_ACTION_TYPE;
    public final Integer action_param;
    public final ActionType action_type;
    private static final long serialVersionUID;

    static {
    }

    public WaypointAction(ActionType actionType0, Integer integer0) {
    }

    public WaypointAction(ActionType actionType0, Integer integer0, ByteString byteString0) {
        super(WaypointAction.ADAPTER, byteString0);
        this.action_type = actionType0;
        this.action_param = integer0;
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

