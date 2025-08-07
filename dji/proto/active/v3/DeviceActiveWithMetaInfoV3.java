package dji.proto.active.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class DeviceActiveWithMetaInfoV3 extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String app_version;
        public List contents;
        public String firmware_version;
        public String gps;
        public Integer product_type;
        public Integer sub_product_type;
        public String uid;

        public Builder Aa(String s) {
            this.gps = s;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DeviceActiveWithMetaInfoV3 dMf() {
        }

        public Builder gg(List list0) {
        }

        public Builder t(Integer integer0) {
        }

        public Builder u(Integer integer0) {
        }

        public Builder zX(String s) {
        }

        public Builder zY(String s) {
            this.firmware_version = s;
            return this;
        }

        public Builder zZ(String s) {
        }
    }

    static final class ProtoAdapter_DeviceActiveWithMetaInfoV3 extends ProtoAdapter {
        public DeviceActiveWithMetaInfoV3 Illllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public DeviceActiveWithMetaInfoV3 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceActiveWithMetaInfoV3 deviceActiveWithMetaInfoV30) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illllllllllllllllllllll(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceActiveWithMetaInfoV3 deviceActiveWithMetaInfoV30) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DeviceActiveWithMetaInfoV3 deviceActiveWithMetaInfoV30) throws IOException {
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
    public static final String DEFAULT_APP_VERSION;
    public static final String DEFAULT_FIRMWARE_VERSION;
    public static final Integer DEFAULT_PRODUCT_TYPE;
    public static final Integer DEFAULT_SUB_PRODUCT_TYPE;
    public static final String DEFAULT_UID;
    public final String app_version;
    public final List contents;
    public final String firmware_version;
    public final String gps;
    public final Integer product_type;
    private static final long serialVersionUID;
    public final Integer sub_product_type;
    public final String uid;

    static {
        DeviceActiveWithMetaInfoV3.ADAPTER = new ProtoAdapter_DeviceActiveWithMetaInfoV3();
        Integer integer0 = (int)0;
        DeviceActiveWithMetaInfoV3.DEFAULT_PRODUCT_TYPE = integer0;
        DeviceActiveWithMetaInfoV3.DEFAULT_SUB_PRODUCT_TYPE = integer0;
    }

    public DeviceActiveWithMetaInfoV3(List list0, String s, Integer integer0, Integer integer1, String s1, String s2, String s3) {
        this(list0, s, integer0, integer1, s1, s2, s3, ByteString.EMPTY);
    }

    public DeviceActiveWithMetaInfoV3(List list0, String s, Integer integer0, Integer integer1, String s1, String s2, String s3, ByteString byteString0) {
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

