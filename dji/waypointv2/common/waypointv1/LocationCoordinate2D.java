package dji.waypointv2.common.waypointv1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LocationCoordinate2D extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Double latitude;
        public Double longitude;

        public Builder Wwwwwwwwwwwwwwwww(Double double0) {
            this.longitude = double0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwww(Double double0) {
            this.latitude = double0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egm();
        }

        public LocationCoordinate2D egm() {
        }
    }

    static final class ProtoAdapter_LocationCoordinate2D extends ProtoAdapter {
        public LocationCoordinate2D Illlllllllllllllllll(ProtoReader protoReader0) throws IOException {
            Builder locationCoordinate2D$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return locationCoordinate2D$Builder0.egm();
                }
                case 1: {
                    locationCoordinate2D$Builder0.Wwwwwwwwwwwwwwwwww(((Double)ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    locationCoordinate2D$Builder0.Wwwwwwwwwwwwwwwww(((Double)ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    locationCoordinate2D$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public LocationCoordinate2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
            Builder locationCoordinate2D$Builder0 = locationCoordinate2D0.newBuilder();
            locationCoordinate2D$Builder0.cFj();
            return locationCoordinate2D$Builder0.egm();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LocationCoordinate2D locationCoordinate2D0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate2D)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate2D)object0));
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

    public LocationCoordinate2D(Double double0, Double double1) {
    }

    public LocationCoordinate2D(Double double0, Double double1, ByteString byteString0) {
        super(LocationCoordinate2D.ADAPTER, byteString0);
        this.latitude = double0;
        this.longitude = double1;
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

