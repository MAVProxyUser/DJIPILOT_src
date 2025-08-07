package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AccurateShootPhotoTargetRect extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float angle;
        public Point position;
        public Size size;

        public Builder Mmmmmmmmmmm(Float float0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
            this.position = point0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AccurateShootPhotoTargetRect egz() {
        }
    }

    static final class ProtoAdapter_AccurateShootPhotoTargetRect extends ProtoAdapter {
        public AccurateShootPhotoTargetRect Illllll(ProtoReader protoReader0) throws IOException {
        }

        public AccurateShootPhotoTargetRect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illllll(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0) {
            int v = 0;
            int v1 = accurateShootPhotoTargetRect0.position == null ? 0 : Point.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, accurateShootPhotoTargetRect0.position);
            int v2 = accurateShootPhotoTargetRect0.size == null ? 0 : Size.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(2, accurateShootPhotoTargetRect0.size);
            if(accurateShootPhotoTargetRect0.angle != null) {
                v = ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(3, accurateShootPhotoTargetRect0.angle);
            }
            return v1 + v2 + v + accurateShootPhotoTargetRect0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0) throws IOException {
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
    public static final Float DEFAULT_ANGLE;
    public final Float angle;
    public final Point position;
    private static final long serialVersionUID;
    public final Size size;

    static {
        AccurateShootPhotoTargetRect.ADAPTER = new ProtoAdapter_AccurateShootPhotoTargetRect();
        AccurateShootPhotoTargetRect.DEFAULT_ANGLE = (float)0.0f;
    }

    public AccurateShootPhotoTargetRect(Point point0, Size size0, Float float0) {
    }

    public AccurateShootPhotoTargetRect(Point point0, Size size0, Float float0, ByteString byteString0) {
        super(AccurateShootPhotoTargetRect.ADAPTER, byteString0);
        this.position = point0;
        this.size = size0;
        this.angle = float0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.position == null ? 0 : this.position.hashCode();
            int v4 = this.size == null ? 0 : this.size.hashCode();
            Float float0 = this.angle;
            if(float0 != null) {
                v2 = float0.hashCode();
            }
            v = ((v1 + v3) * 37 + v4) * 37 + v2;
            this.hashCode = v;
        }
        return v;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder accurateShootPhotoTargetRect$Builder0 = new Builder();
        accurateShootPhotoTargetRect$Builder0.position = this.position;
        accurateShootPhotoTargetRect$Builder0.size = this.size;
        accurateShootPhotoTargetRect$Builder0.angle = this.angle;
        accurateShootPhotoTargetRect$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return accurateShootPhotoTargetRect$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

