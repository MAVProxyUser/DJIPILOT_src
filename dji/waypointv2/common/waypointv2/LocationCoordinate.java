package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LocationCoordinate extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Double altitude;
        public Double latitude;
        public Double longitude;

        public Builder Wwwwwwwwwwwwww(Double double0) {
            this.altitude = double0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwww(Double double0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LocationCoordinate egR() {
        }
    }

    static final class ProtoAdapter_LocationCoordinate extends ProtoAdapter {
        public LocationCoordinate O0000000(ProtoReader protoReader0) throws IOException {
        }

        public LocationCoordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.O0000000(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
            int v = 0;
            int v1 = locationCoordinate0.latitude == null ? 0 : ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwww(1, locationCoordinate0.latitude);
            int v2 = locationCoordinate0.longitude == null ? 0 : ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwww(2, locationCoordinate0.longitude);
            if(locationCoordinate0.altitude != null) {
                v = ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwww(3, locationCoordinate0.altitude);
            }
            return v1 + v2 + v + locationCoordinate0.unknownFields().size();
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
    public static final Double DEFAULT_ALTITUDE;
    public static final Double DEFAULT_LATITUDE;
    public static final Double DEFAULT_LONGITUDE;
    public final Double altitude;
    public final Double latitude;
    public final Double longitude;
    private static final long serialVersionUID;

    static {
    }

    public LocationCoordinate(Double double0, Double double1, Double double2) {
        this(double0, double1, double2, ByteString.EMPTY);
    }

    public LocationCoordinate(Double double0, Double double1, Double double2, ByteString byteString0) {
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
        if(this.latitude != null) {
            stringBuilder0.append(", latitude=");
            stringBuilder0.append(this.latitude);
        }
        if(this.longitude != null) {
            stringBuilder0.append(", longitude=");
            stringBuilder0.append(this.longitude);
        }
        if(this.altitude != null) {
            stringBuilder0.append(", altitude=");
            stringBuilder0.append(this.altitude);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LocationCoordinate{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

