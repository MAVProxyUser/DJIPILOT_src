package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public License license;
        public LicenseStatus license_status;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(License license0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseStatus licenseStatus0) {
            this.license_status = licenseStatus0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSP();
        }

        public LicenseModel cSP() {
        }
    }

    static final class ProtoAdapter_LicenseModel extends ProtoAdapter {
        public LicenseModel Illllllllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public LicenseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseModel licenseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseModel licenseModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseModel licenseModel0) throws IOException {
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
    public final License license;
    public final LicenseStatus license_status;
    private static final long serialVersionUID;

    static {
    }

    public LicenseModel(License license0, LicenseStatus licenseStatus0) {
    }

    public LicenseModel(License license0, LicenseStatus licenseStatus0, ByteString byteString0) {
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
        Builder licenseModel$Builder0 = new Builder();
        licenseModel$Builder0.license = this.license;
        licenseModel$Builder0.license_status = this.license_status;
        licenseModel$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return licenseModel$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.license != null) {
            stringBuilder0.append(", license=");
            stringBuilder0.append(this.license);
        }
        if(this.license_status != null) {
            stringBuilder0.append(", license_status=");
            stringBuilder0.append(this.license_status);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LicenseModel{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

