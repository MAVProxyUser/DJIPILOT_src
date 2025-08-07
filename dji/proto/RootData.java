package dji.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireEnum;
import java.io.IOException;
import okio.ByteString;

public final class RootData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String app_key;
        public Integer app_version;
        public String cmd;
        public ByteString content;
        public Integer decrypt_len;
        public EncryptionType encryption;
        public PlatformType platform;
        public String signature;
        public Integer timestamp;
        public Integer version;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EncryptionType rootData$EncryptionType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType rootData$PlatformType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.dMd();
        }

        public RootData dMd() {
        }

        public Builder p(Integer integer0) {
        }

        public Builder q(Integer integer0) {
        }

        public Builder r(Integer integer0) {
            this.decrypt_len = integer0;
            return this;
        }

        public Builder s(Integer integer0) {
            this.timestamp = integer0;
            return this;
        }

        public Builder zU(String s) {
        }

        public Builder zV(String s) {
            this.cmd = s;
            return this;
        }

        public Builder zW(String s) {
            this.signature = s;
            return this;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EncryptionType extends Enum implements WireEnum {
        public static final ProtoAdapter ADAPTER;
        public static final enum EncryptionType AES;
        public static final enum EncryptionType CUSTOM;
        public static final enum EncryptionType NONE;
        private static final EncryptionType[] lzZ;
        private final int value;

        static {
        }

        private EncryptionType(String s, int v, int v1) {
        }

        public static EncryptionType fromValue(int v) {
        }

        @Override  // com.squareup.wire.WireEnum
        public int getValue() {
        }

        public static EncryptionType valueOf(String s) {
        }

        public static EncryptionType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlatformType extends Enum implements WireEnum {
        public static final ProtoAdapter ADAPTER;
        public static final enum PlatformType ANDROID;
        public static final enum PlatformType IOS;
        public static final enum PlatformType PC;
        private static final PlatformType[] lAa;
        private final int value;

        static {
        }

        private PlatformType(String s, int v, int v1) {
        }

        public static PlatformType fromValue(int v) {
            switch(v) {
                case 0: {
                    return PlatformType.ANDROID;
                }
                case 1: {
                    return PlatformType.IOS;
                }
                case 2: {
                    return PlatformType.PC;
                }
                default: {
                    return null;
                }
            }
        }

        @Override  // com.squareup.wire.WireEnum
        public int getValue() {
        }

        public static PlatformType valueOf(String s) {
        }

        public static PlatformType[] values() {
        }
    }

    static final class ProtoAdapter_RootData extends ProtoAdapter {
        public RootData Illllllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
            Builder rootData$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 1: {
                        rootData$Builder0.p(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 2: {
                        goto label_10;
                    }
                    case 3: {
                        goto label_16;
                    }
                    case 4: {
                        rootData$Builder0.zU(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 5: {
                        rootData$Builder0.q(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 6: {
                        rootData$Builder0.r(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 7: {
                        rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwww(((ByteString)ProtoAdapter.iAy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 8: {
                        rootData$Builder0.zV(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 9: {
                        rootData$Builder0.s(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 10: {
                        goto label_34;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
                try {
                label_10:
                    rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((EncryptionType)EncryptionType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                    rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                }
                goto label_2;
                try {
                label_16:
                    rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PlatformType)PlatformType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException1) {
                    rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException1.value));
                }
                goto label_2;
            label_34:
                rootData$Builder0.zW(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
            }
            protoReader0.Mmmmm(v);
            return rootData$Builder0.dMd();
        }

        public RootData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RootData rootData0) {
            Builder rootData$Builder0 = rootData0.newBuilder();
            rootData$Builder0.cFj();
            return rootData$Builder0.dMd();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RootData rootData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, RootData rootData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RootData)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_APP_KEY;
    public static final Integer DEFAULT_APP_VERSION;
    public static final String DEFAULT_CMD;
    public static final ByteString DEFAULT_CONTENT;
    public static final Integer DEFAULT_DECRYPT_LEN;
    public static final EncryptionType DEFAULT_ENCRYPTION;
    public static final PlatformType DEFAULT_PLATFORM;
    public static final String DEFAULT_SIGNATURE;
    public static final Integer DEFAULT_TIMESTAMP;
    public static final Integer DEFAULT_VERSION;
    public final String app_key;
    public final Integer app_version;
    public final String cmd;
    public final ByteString content;
    public final Integer decrypt_len;
    public final EncryptionType encryption;
    public final PlatformType platform;
    private static final long serialVersionUID;
    public final String signature;
    public final Integer timestamp;
    public final Integer version;

    static {
    }

    public RootData(Integer integer0, EncryptionType rootData$EncryptionType0, PlatformType rootData$PlatformType0, String s, Integer integer1, Integer integer2, ByteString byteString0, String s1, Integer integer3, String s2) {
    }

    public RootData(Integer integer0, EncryptionType rootData$EncryptionType0, PlatformType rootData$PlatformType0, String s, Integer integer1, Integer integer2, ByteString byteString0, String s1, Integer integer3, String s2, ByteString byteString1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.version == null ? 0 : this.version.hashCode();
            int v4 = this.encryption == null ? 0 : this.encryption.hashCode();
            int v5 = this.platform == null ? 0 : this.platform.hashCode();
            int v6 = this.app_key == null ? 0 : this.app_key.hashCode();
            int v7 = this.app_version == null ? 0 : this.app_version.hashCode();
            int v8 = this.decrypt_len == null ? 0 : this.decrypt_len.hashCode();
            int v9 = this.content == null ? 0 : this.content.hashCode();
            int v10 = this.cmd == null ? 0 : this.cmd.hashCode();
            int v11 = this.timestamp == null ? 0 : this.timestamp.hashCode();
            String s = this.signature;
            if(s != null) {
                v2 = s.hashCode();
            }
            v = (((((((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v7) * 37 + v8) * 37 + v9) * 37 + v10) * 37 + v11) * 37 + v2;
            this.hashCode = v;
        }
        return v;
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

