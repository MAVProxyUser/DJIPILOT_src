package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class Point extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float x;
        public Float y;

        public Builder Mm(Float float0) {
            this.y = float0;
            return this;
        }

        public Builder Mmm(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Point egS() {
        }
    }

    static final class ProtoAdapter_Point extends ProtoAdapter {
        public Point O000000(ProtoReader protoReader0) throws IOException {
            Builder point$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return point$Builder0.egS();
                }
                case 1: {
                    point$Builder0.Mmm(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    point$Builder0.Mm(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    point$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.O000000(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Point point0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Point)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Float DEFAULT_X;
    public static final Float DEFAULT_Y;
    private static final long serialVersionUID;
    public final Float x;
    public final Float y;

    static {
    }

    public Point(Float float0, Float float1) {
        this(float0, float1, ByteString.EMPTY);
    }

    public Point(Float float0, Float float1, ByteString byteString0) {
        super(Point.ADAPTER, byteString0);
        this.x = float0;
        this.y = float1;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.x != null) {
            stringBuilder0.append(", x=");
            stringBuilder0.append(this.x);
        }
        if(this.y != null) {
            stringBuilder0.append(", y=");
            stringBuilder0.append(this.y);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "Point{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

