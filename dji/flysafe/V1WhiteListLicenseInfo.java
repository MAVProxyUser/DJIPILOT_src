package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class V1WhiteListLicenseInfo extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String contain_sns;
        public String create_time;
        public String license_data;
        public String license_key;
        public String main_key;
        public String name;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WhiteListLicenseInfo cSB() {
        }

        public Builder uK(String s) {
        }

        public Builder uL(String s) {
            this.create_time = s;
            return this;
        }

        public Builder uM(String s) {
        }

        public Builder uN(String s) {
        }

        public Builder uO(String s) {
        }

        public Builder uP(String s) {
        }
    }

    static final class ProtoAdapter_V1WhiteListLicenseInfo extends ProtoAdapter {
        public V1WhiteListLicenseInfo Kkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public V1WhiteListLicenseInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListLicenseInfo v1WhiteListLicenseInfo0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListLicenseInfo v1WhiteListLicenseInfo0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WhiteListLicenseInfo v1WhiteListLicenseInfo0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((V1WhiteListLicenseInfo)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_CONTAIN_SNS;
    public static final String DEFAULT_CREATE_TIME;
    public static final String DEFAULT_LICENSE_DATA;
    public static final String DEFAULT_LICENSE_KEY;
    public static final String DEFAULT_MAIN_KEY;
    public static final String DEFAULT_NAME;
    public final String contain_sns;
    public final String create_time;
    public final String license_data;
    public final String license_key;
    public final String main_key;
    public final String name;
    private static final long serialVersionUID;

    static {
    }

    public V1WhiteListLicenseInfo(String s, String s1, String s2, String s3, String s4, String s5) {
    }

    public V1WhiteListLicenseInfo(String s, String s1, String s2, String s3, String s4, String s5, ByteString byteString0) {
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

