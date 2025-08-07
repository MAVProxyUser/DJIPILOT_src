package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public LicenseDataArea area;
        public LicenseDataCircle circle;
        public LicenseDataCountry country;
        public LicenseDataHeight height;
        public LicenseDataPolygon polygon;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataArea licenseDataArea0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCircle licenseDataCircle0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCountry licenseDataCountry0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataHeight licenseDataHeight0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataPolygon licenseDataPolygon0) {
            this.polygon = licenseDataPolygon0;
            this.area = null;
            this.circle = null;
            this.country = null;
            this.height = null;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseData cSG() {
        }
    }

    static final class ProtoAdapter_LicenseData extends ProtoAdapter {
        public LicenseData Kkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseData licenseData0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseData licenseData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseData licenseData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((LicenseData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public final LicenseDataArea area;
    public final LicenseDataCircle circle;
    public final LicenseDataCountry country;
    public final LicenseDataHeight height;
    public final LicenseDataPolygon polygon;
    private static final long serialVersionUID;

    static {
        LicenseData.ADAPTER = new ProtoAdapter_LicenseData();
    }

    public LicenseData(LicenseDataArea licenseDataArea0, LicenseDataCircle licenseDataCircle0, LicenseDataCountry licenseDataCountry0, LicenseDataHeight licenseDataHeight0, LicenseDataPolygon licenseDataPolygon0) {
    }

    public LicenseData(LicenseDataArea licenseDataArea0, LicenseDataCircle licenseDataCircle0, LicenseDataCountry licenseDataCountry0, LicenseDataHeight licenseDataHeight0, LicenseDataPolygon licenseDataPolygon0, ByteString byteString0) {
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

