package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class Size extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float height;
        public Float width;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Size egT() {
            return new Size(this.width, this.height, super.cFk());
        }

        public Builder tooSimple(Float float0) {
        }

        public Builder tooYoung(Float float0) {
            this.width = float0;
            return this;
        }
    }

    static final class ProtoAdapter_Size extends ProtoAdapter {
        public Size O00000(ProtoReader protoReader0) throws IOException {
            Builder size$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return size$Builder0.egT();
                }
                case 1: {
                    size$Builder0.tooYoung(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    size$Builder0.tooSimple(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    size$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public Size Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
            Builder size$Builder0 = size0.newBuilder();
            size$Builder0.cFj();
            return size$Builder0.egT();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Size size0) throws IOException {
            if(size0.width != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, size0.width);
            }
            if(size0.height != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, size0.height);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(size0.unknownFields());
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
    public static final Float DEFAULT_HEIGHT;
    public static final Float DEFAULT_WIDTH;
    public final Float height;
    private static final long serialVersionUID;
    public final Float width;

    static {
        Size.ADAPTER = new ProtoAdapter_Size();
        Float float0 = (float)0.0f;
        Size.DEFAULT_WIDTH = float0;
        Size.DEFAULT_HEIGHT = float0;
    }

    public Size(Float float0, Float float1) {
    }

    public Size(Float float0, Float float1, ByteString byteString0) {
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

