package com.dji.proto;

import com.squareup.wire.Message;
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
        public EncryptionType encryption;
        public Integer plaintext_len;
        public PlatformType platform;
        public String signature;
        public Integer timestamp;
        public Integer version;

        public Builder Llll(Integer integer0) {
            this.timestamp = integer0;
            return this;
        }

        public Builder Lllll(Integer integer0) {
        }

        public Builder Llllll(Integer integer0) {
        }

        public Builder Lllllll(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EncryptionType rootData$EncryptionType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType rootData$PlatformType0) {
        }

        public RootData bZe() {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder oE(String s) {
            this.app_key = s;
            return this;
        }

        public Builder oF(String s) {
        }

        public Builder oG(String s) {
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
        private static final EncryptionType[] hgW;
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
            return (EncryptionType)Enum.valueOf(EncryptionType.class, s);
        }

        public static EncryptionType[] values() {
            return (EncryptionType[])EncryptionType.hgW.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlatformType extends Enum implements WireEnum {
        public static final ProtoAdapter ADAPTER;
        public static final enum PlatformType ANDROID;
        public static final enum PlatformType IOS;
        public static final enum PlatformType PC;
        public static final enum PlatformType SERVER;
        private static final PlatformType[] hgX;
        private final int value;

        static {
        }

        private PlatformType(String s, int v, int v1) {
        }

        public static PlatformType fromValue(int v) {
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
        public RootData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RootData rootData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RootData rootData0) {
            int v = 0;
            int v1 = rootData0.version == null ? 0 : ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwww(1, rootData0.version);
            int v2 = rootData0.encryption == null ? 0 : EncryptionType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(2, rootData0.encryption);
            int v3 = rootData0.platform == null ? 0 : PlatformType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(3, rootData0.platform);
            int v4 = rootData0.app_key == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(4, rootData0.app_key);
            int v5 = rootData0.app_version == null ? 0 : ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwww(5, rootData0.app_version);
            int v6 = rootData0.plaintext_len == null ? 0 : ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwww(6, rootData0.plaintext_len);
            int v7 = rootData0.content == null ? 0 : ProtoAdapter.iAy.Wwwwwwwwwwwwwwwwwwwwwwwww(7, rootData0.content);
            int v8 = rootData0.cmd == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(8, rootData0.cmd);
            int v9 = rootData0.timestamp == null ? 0 : ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwww(9, rootData0.timestamp);
            if(rootData0.signature != null) {
                v = ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(10, rootData0.signature);
            }
            return v1 + v2 + v3 + v4 + v5 + v6 + v7 + v8 + v9 + v + rootData0.unknownFields().size();
        }

        public RootData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, RootData rootData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((RootData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_APP_KEY;
    public static final Integer DEFAULT_APP_VERSION;
    public static final String DEFAULT_CMD;
    public static final ByteString DEFAULT_CONTENT;
    public static final EncryptionType DEFAULT_ENCRYPTION;
    public static final Integer DEFAULT_PLAINTEXT_LEN;
    public static final PlatformType DEFAULT_PLATFORM;
    public static final String DEFAULT_SIGNATURE;
    public static final Integer DEFAULT_TIMESTAMP;
    public static final Integer DEFAULT_VERSION;
    public final String app_key;
    public final Integer app_version;
    public final String cmd;
    public final ByteString content;
    public final EncryptionType encryption;
    public final Integer plaintext_len;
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
            int v8 = this.plaintext_len == null ? 0 : this.plaintext_len.hashCode();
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

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

