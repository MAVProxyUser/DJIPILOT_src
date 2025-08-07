package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class GPSPoint extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float lat;
        public Float lng;

        public Builder Zzzzz(Float float0) {
            this.lng = float0;
            return this;
        }

        public Builder Zzzzzz(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public GPSPoint cSE() {
        }
    }

    static final class ProtoAdapter_GPSPoint extends ProtoAdapter {
        public GPSPoint Kkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public GPSPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPoint gPSPoint0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPoint gPSPoint0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, GPSPoint gPSPoint0) throws IOException {
            if(gPSPoint0.lat != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, gPSPoint0.lat);
            }
            if(gPSPoint0.lng != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, gPSPoint0.lng);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(gPSPoint0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GPSPoint)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Float DEFAULT_LAT;
    public static final Float DEFAULT_LNG;
    public final Float lat;
    public final Float lng;
    private static final long serialVersionUID;

    static {
    }

    public GPSPoint(Float float0, Float float1) {
    }

    public GPSPoint(Float float0, Float float1, ByteString byteString0) {
        super(GPSPoint.ADAPTER, byteString0);
        this.lat = float0;
        this.lng = float1;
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

