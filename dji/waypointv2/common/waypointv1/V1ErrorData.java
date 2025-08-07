package dji.waypointv2.common.waypointv1;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class V1ErrorData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1ErrorData ego() {
        }

        public Builder z(Integer integer0) {
            this.error_code = integer0;
            return this;
        }
    }

    static final class ProtoAdapter_V1ErrorData extends ProtoAdapter {
        public V1ErrorData Illlllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public V1ErrorData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ErrorData v1ErrorData0) {
            Builder v1ErrorData$Builder0 = v1ErrorData0.newBuilder();
            v1ErrorData$Builder0.cFj();
            return v1ErrorData$Builder0.ego();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ErrorData v1ErrorData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1ErrorData v1ErrorData0) throws IOException {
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
    public static final Integer DEFAULT_ERROR_CODE;
    public final Integer error_code;
    private static final long serialVersionUID;

    static {
    }

    public V1ErrorData(Integer integer0) {
    }

    public V1ErrorData(Integer integer0, ByteString byteString0) {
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

