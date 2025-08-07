package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LocationCoordinate extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Double latitude;
        public Double longitude;

        public Builder Wwwwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LocationCoordinate cSq() {
        }
    }

    static final class ProtoAdapter_LocationCoordinate extends ProtoAdapter {
        ProtoAdapter_LocationCoordinate() {
            super(FieldEncoding.LENGTH_DELIMITED, LocationCoordinate.class);
        }

        public LocationCoordinate Kkkkkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LocationCoordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LocationCoordinate locationCoordinate0) throws IOException {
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
    public static final Double DEFAULT_LATITUDE;
    public static final Double DEFAULT_LONGITUDE;
    public final Double latitude;
    public final Double longitude;
    private static final long serialVersionUID;

    static {
    }

    public LocationCoordinate(Double double0, Double double1) {
    }

    public LocationCoordinate(Double double0, Double double1, ByteString byteString0) {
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.latitude != null) {
            stringBuilder0.append(", latitude=");
            stringBuilder0.append(this.latitude);
        }
        if(this.longitude != null) {
            stringBuilder0.append(", longitude=");
            stringBuilder0.append(this.longitude);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LocationCoordinate{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

