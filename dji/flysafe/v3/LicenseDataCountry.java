package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseDataCountry extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer country_number;
        public Integer height_limit;

        public Builder Mm(Integer integer0) {
        }

        public Builder Mmm(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseDataCountry cSJ() {
        }
    }

    static final class ProtoAdapter_LicenseDataCountry extends ProtoAdapter {
        public LicenseDataCountry Kkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseDataCountry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCountry licenseDataCountry0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataCountry licenseDataCountry0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseDataCountry licenseDataCountry0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((LicenseDataCountry)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_COUNTRY_NUMBER;
    public static final Integer DEFAULT_HEIGHT_LIMIT;
    public final Integer country_number;
    public final Integer height_limit;
    private static final long serialVersionUID;

    static {
        LicenseDataCountry.ADAPTER = new ProtoAdapter_LicenseDataCountry();
        Integer integer0 = (int)0;
        LicenseDataCountry.DEFAULT_COUNTRY_NUMBER = integer0;
        LicenseDataCountry.DEFAULT_HEIGHT_LIMIT = integer0;
    }

    public LicenseDataCountry(Integer integer0, Integer integer1) {
    }

    public LicenseDataCountry(Integer integer0, Integer integer1, ByteString byteString0) {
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
        if(this.country_number != null) {
            stringBuilder0.append(", country_number=");
            stringBuilder0.append(this.country_number);
        }
        if(this.height_limit != null) {
            stringBuilder0.append(", height_limit=");
            stringBuilder0.append(this.height_limit);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LicenseDataCountry{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

