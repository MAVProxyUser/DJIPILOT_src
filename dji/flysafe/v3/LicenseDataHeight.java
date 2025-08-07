package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseDataHeight extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer height_limit;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSK();
        }

        public LicenseDataHeight cSK() {
        }

        public Builder tooYoung(Integer integer0) {
        }
    }

    static final class ProtoAdapter_LicenseDataHeight extends ProtoAdapter {
        public LicenseDataHeight Kkkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseDataHeight Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataHeight licenseDataHeight0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataHeight licenseDataHeight0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseDataHeight licenseDataHeight0) throws IOException {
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
    private static final long serialVersionUID;

    static {
    }

    public LicenseDataHeight(Integer integer0) {
    }

    public LicenseDataHeight(Integer integer0, ByteString byteString0) {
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
        if(this.height_limit != null) {
            stringBuilder0.append(", height_limit=");
            stringBuilder0.append(this.height_limit);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LicenseDataHeight{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

