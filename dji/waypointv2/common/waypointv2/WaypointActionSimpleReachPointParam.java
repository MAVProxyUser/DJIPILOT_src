package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionSimpleReachPointParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer auto_exit_count;
        public Integer start_index;

        public Builder aD(Integer integer0) {
        }

        public Builder aE(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionSimpleReachPointParam ehh() {
        }
    }

    static final class ProtoAdapter_WaypointActionSimpleReachPointParam extends ProtoAdapter {
        public WaypointActionSimpleReachPointParam QQOOOOOOOOO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionSimpleReachPointParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((WaypointActionSimpleReachPointParam)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_AUTO_EXIT_COUNT;
    public static final Integer DEFAULT_START_INDEX;
    public final Integer auto_exit_count;
    private static final long serialVersionUID;
    public final Integer start_index;

    static {
    }

    public WaypointActionSimpleReachPointParam(Integer integer0, Integer integer1) {
    }

    public WaypointActionSimpleReachPointParam(Integer integer0, Integer integer1, ByteString byteString0) {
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
    }
}

