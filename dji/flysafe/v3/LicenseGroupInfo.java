package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class LicenseGroupInfo extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer id;
        public Integer licenses_count;
        public ByteString sn;
        public Integer timestamp;
        public Long user_id;

        public Builder OO0(Long long0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseGroupInfo cSN() {
            return new LicenseGroupInfo(this.id, this.timestamp, this.sn, this.user_id, this.licenses_count, super.cFk());
        }

        public Builder e(Integer integer0) {
        }

        public Builder f(Integer integer0) {
        }

        public Builder g(Integer integer0) {
        }
    }

    static final class ProtoAdapter_LicenseGroupInfo extends ProtoAdapter {
        public LicenseGroupInfo Illllllllllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public LicenseGroupInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupInfo licenseGroupInfo0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupInfo licenseGroupInfo0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illllllllllllllllllllllllllll(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseGroupInfo licenseGroupInfo0) throws IOException {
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
    public static final Integer DEFAULT_ID;
    public static final Integer DEFAULT_LICENSES_COUNT;
    public static final ByteString DEFAULT_SN;
    public static final Integer DEFAULT_TIMESTAMP;
    public static final Long DEFAULT_USER_ID;
    public final Integer id;
    public final Integer licenses_count;
    private static final long serialVersionUID;
    public final ByteString sn;
    public final Integer timestamp;
    public final Long user_id;

    static {
        LicenseGroupInfo.ADAPTER = new ProtoAdapter_LicenseGroupInfo();
        Integer integer0 = (int)0;
        LicenseGroupInfo.DEFAULT_ID = integer0;
        LicenseGroupInfo.DEFAULT_TIMESTAMP = integer0;
        LicenseGroupInfo.DEFAULT_SN = ByteString.EMPTY;
        LicenseGroupInfo.DEFAULT_USER_ID = (long)0L;
        LicenseGroupInfo.DEFAULT_LICENSES_COUNT = integer0;
    }

    public LicenseGroupInfo(Integer integer0, Integer integer1, ByteString byteString0, Long long0, Integer integer2) {
    }

    public LicenseGroupInfo(Integer integer0, Integer integer1, ByteString byteString0, Long long0, Integer integer2, ByteString byteString1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

