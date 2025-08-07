package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class FlySafeLimitInfoRecordContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public ByteString info;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public FlySafeLimitInfoRecordContext cSo() {
        }
    }

    static final class ProtoAdapter_FlySafeLimitInfoRecordContext extends ProtoAdapter {
        public FlySafeLimitInfoRecordContext Kkkkkkkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public FlySafeLimitInfoRecordContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlySafeLimitInfoRecordContext flySafeLimitInfoRecordContext0) {
            Builder flySafeLimitInfoRecordContext$Builder0 = flySafeLimitInfoRecordContext0.newBuilder();
            flySafeLimitInfoRecordContext$Builder0.cFj();
            return flySafeLimitInfoRecordContext$Builder0.cSo();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlySafeLimitInfoRecordContext flySafeLimitInfoRecordContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, FlySafeLimitInfoRecordContext flySafeLimitInfoRecordContext0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((FlySafeLimitInfoRecordContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlySafeLimitInfoRecordContext)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final ByteString DEFAULT_INFO;
    public final ByteString info;
    private static final long serialVersionUID;

    static {
    }

    public FlySafeLimitInfoRecordContext(ByteString byteString0) {
    }

    public FlySafeLimitInfoRecordContext(ByteString byteString0, ByteString byteString1) {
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

