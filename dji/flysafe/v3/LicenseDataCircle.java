package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseDataCircle extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer height_limit;
        public GPSPoint point;
        public Integer radius;

        public Builder Mmmm(Integer integer0) {
        }

        public Builder Mmmmm(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPoint gPSPoint0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSI();
        }

        public LicenseDataCircle cSI() {
            return new LicenseDataCircle(this.point, this.radius, this.height_limit, super.cFk());
        }
    }

    static final class ProtoAdapter_LicenseDataCircle extends ProtoAdapter {
        public LicenseDataCircle Kkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseDataCircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCircle licenseDataCircle0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCircle licenseDataCircle0) {
            int v = 0;
            int v1 = licenseDataCircle0.point == null ? 0 : GPSPoint.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, licenseDataCircle0.point);
            int v2 = licenseDataCircle0.radius == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(2, licenseDataCircle0.radius);
            if(licenseDataCircle0.height_limit != null) {
                v = ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(3, licenseDataCircle0.height_limit);
            }
            return v1 + v2 + v + licenseDataCircle0.unknownFields().size();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseDataCircle licenseDataCircle0) throws IOException {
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
    public static final Integer DEFAULT_RADIUS;
    public final Integer height_limit;
    public final GPSPoint point;
    public final Integer radius;
    private static final long serialVersionUID;

    static {
    }

    public LicenseDataCircle(GPSPoint gPSPoint0, Integer integer0, Integer integer1) {
    }

    public LicenseDataCircle(GPSPoint gPSPoint0, Integer integer0, Integer integer1, ByteString byteString0) {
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

