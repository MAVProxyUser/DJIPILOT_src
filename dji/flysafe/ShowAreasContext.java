package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class ShowAreasContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List areas;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowAreasContext cSs() {
        }

        public Builder eX(List list0) {
        }
    }

    static final class ProtoAdapter_ShowAreasContext extends ProtoAdapter {
        public ShowAreasContext Kkkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
            Builder showAreasContext$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return showAreasContext$Builder0.cSs();
                }
                case 2: {
                    showAreasContext$Builder0.areas.add(LimitArea.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    showAreasContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public ShowAreasContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowAreasContext showAreasContext0) {
            Builder showAreasContext$Builder0 = showAreasContext0.newBuilder();
            Internal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(showAreasContext$Builder0.areas, LimitArea.ADAPTER);
            showAreasContext$Builder0.cFj();
            return showAreasContext$Builder0.cSs();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkkkkkkkkkkkkkkkkkkkkk(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowAreasContext showAreasContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowAreasContext showAreasContext0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((ShowAreasContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShowAreasContext)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public final List areas;
    private static final long serialVersionUID;

    static {
    }

    public ShowAreasContext(List list0) {
        this(list0, ByteString.EMPTY);
    }

    public ShowAreasContext(List list0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.unknownFields().hashCode() * 37 + this.areas.hashCode();
            this.hashCode = v;
        }
        return v;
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

