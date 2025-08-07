package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class ShowRTHTipsContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public RTHTipsEventType type;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTHTipsEventType rTHTipsEventType0) {
            this.type = rTHTipsEventType0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowRTHTipsContext cSu() {
            return new ShowRTHTipsContext(this.type, super.cFk());
        }
    }

    static final class ProtoAdapter_ShowRTHTipsContext extends ProtoAdapter {
        public ShowRTHTipsContext Kkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public ShowRTHTipsContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowRTHTipsContext showRTHTipsContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkkkkkkkkkkkkkkkkkkk(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowRTHTipsContext showRTHTipsContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowRTHTipsContext showRTHTipsContext0) throws IOException {
            if(showRTHTipsContext0.type != null) {
                RTHTipsEventType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, showRTHTipsContext0.type);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(showRTHTipsContext0.unknownFields());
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
    public static final RTHTipsEventType DEFAULT_TYPE;
    private static final long serialVersionUID;
    public final RTHTipsEventType type;

    static {
    }

    public ShowRTHTipsContext(RTHTipsEventType rTHTipsEventType0) {
    }

    public ShowRTHTipsContext(RTHTipsEventType rTHTipsEventType0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ShowRTHTipsContext) ? false : (this.unknownFields().equals(((ShowRTHTipsContext)object0).unknownFields())) && (Internal.equals(this.type, ((ShowRTHTipsContext)object0).type));
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder showRTHTipsContext$Builder0 = new Builder();
        showRTHTipsContext$Builder0.type = this.type;
        showRTHTipsContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return showRTHTipsContext$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

