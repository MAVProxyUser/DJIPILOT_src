package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class LicenseDataPolygon extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer height_limit;
        public List points;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseDataPolygon cSL() {
        }

        public Builder fe(List list0) {
        }

        public Builder tooSimple(Integer integer0) {
        }
    }

    static final class ProtoAdapter_LicenseDataPolygon extends ProtoAdapter {
        public LicenseDataPolygon Kkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseDataPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataPolygon licenseDataPolygon0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataPolygon licenseDataPolygon0) {
            int v = GPSPoint.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(1, licenseDataPolygon0.points);
            return licenseDataPolygon0.height_limit == null ? v + licenseDataPolygon0.unknownFields().size() : v + ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(2, licenseDataPolygon0.height_limit) + licenseDataPolygon0.unknownFields().size();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkk(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseDataPolygon licenseDataPolygon0) throws IOException {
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
    public static final Integer DEFAULT_HEIGHT_LIMIT;
    public final Integer height_limit;
    public final List points;
    private static final long serialVersionUID;

    static {
    }

    public LicenseDataPolygon(List list0, Integer integer0) {
    }

    public LicenseDataPolygon(List list0, Integer integer0, ByteString byteString0) {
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
        Builder licenseDataPolygon$Builder0 = new Builder();
        licenseDataPolygon$Builder0.points = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("points", this.points);
        licenseDataPolygon$Builder0.height_limit = this.height_limit;
        licenseDataPolygon$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return licenseDataPolygon$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

