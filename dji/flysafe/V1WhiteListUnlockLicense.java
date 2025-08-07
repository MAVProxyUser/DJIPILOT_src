package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class V1WhiteListUnlockLicense extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer ID;
        public String MCSN;
        public String account;
        public String createTime;
        public Boolean disable;
        public String licenseKey;
        public String name;
        public String register_phone;
        public String updateTime;
        public String userID;
        public Integer userUnlockID;

        public Builder Mmmmmmmmmm(Integer integer0) {
        }

        public Builder Mmmmmmmmmmm(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WhiteListUnlockLicense cSC() {
        }

        public Builder eb(Boolean boolean0) {
        }

        public Builder uQ(String s) {
        }

        public Builder uR(String s) {
        }

        public Builder uS(String s) {
            this.MCSN = s;
            return this;
        }

        public Builder uT(String s) {
        }

        public Builder uU(String s) {
        }

        public Builder uV(String s) {
            this.createTime = s;
            return this;
        }

        public Builder uW(String s) {
        }

        public Builder uX(String s) {
        }
    }

    static final class ProtoAdapter_V1WhiteListUnlockLicense extends ProtoAdapter {
        public V1WhiteListUnlockLicense Kkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public V1WhiteListUnlockLicense Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListUnlockLicense v1WhiteListUnlockLicense0) {
            Builder v1WhiteListUnlockLicense$Builder0 = v1WhiteListUnlockLicense0.newBuilder();
            v1WhiteListUnlockLicense$Builder0.cFj();
            return v1WhiteListUnlockLicense$Builder0.cSC();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkkkkkkkkkkk(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListUnlockLicense v1WhiteListUnlockLicense0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WhiteListUnlockLicense v1WhiteListUnlockLicense0) throws IOException {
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
    public static final String DEFAULT_ACCOUNT;
    public static final String DEFAULT_CREATETIME;
    public static final Boolean DEFAULT_DISABLE;
    public static final Integer DEFAULT_ID;
    public static final String DEFAULT_LICENSEKEY;
    public static final String DEFAULT_MCSN;
    public static final String DEFAULT_NAME;
    public static final String DEFAULT_REGISTER_PHONE;
    public static final String DEFAULT_UPDATETIME;
    public static final String DEFAULT_USERID;
    public static final Integer DEFAULT_USERUNLOCKID;
    public final Integer ID;
    public final String MCSN;
    public final String account;
    public final String createTime;
    public final Boolean disable;
    public final String licenseKey;
    public final String name;
    public final String register_phone;
    private static final long serialVersionUID;
    public final String updateTime;
    public final String userID;
    public final Integer userUnlockID;

    static {
    }

    public V1WhiteListUnlockLicense(String s, Boolean boolean0, String s1, Integer integer0, Integer integer1, String s2, String s3, String s4, String s5, String s6, String s7) {
        this(s, boolean0, s1, integer0, integer1, s2, s3, s4, s5, s6, s7, ByteString.EMPTY);
    }

    public V1WhiteListUnlockLicense(String s, Boolean boolean0, String s1, Integer integer0, Integer integer1, String s2, String s3, String s4, String s5, String s6, String s7, ByteString byteString0) {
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.account != null) {
            stringBuilder0.append(", account=");
            stringBuilder0.append(this.account);
        }
        if(this.disable != null) {
            stringBuilder0.append(", disable=");
            stringBuilder0.append(this.disable);
        }
        if(this.register_phone != null) {
            stringBuilder0.append(", register_phone=");
            stringBuilder0.append(this.register_phone);
        }
        if(this.ID != null) {
            stringBuilder0.append(", ID=");
            stringBuilder0.append(this.ID);
        }
        if(this.userUnlockID != null) {
            stringBuilder0.append(", userUnlockID=");
            stringBuilder0.append(this.userUnlockID);
        }
        if(this.MCSN != null) {
            stringBuilder0.append(", MCSN=");
            stringBuilder0.append(this.MCSN);
        }
        if(this.licenseKey != null) {
            stringBuilder0.append(", licenseKey=");
            stringBuilder0.append(this.licenseKey);
        }
        if(this.updateTime != null) {
            stringBuilder0.append(", updateTime=");
            stringBuilder0.append(this.updateTime);
        }
        if(this.createTime != null) {
            stringBuilder0.append(", createTime=");
            stringBuilder0.append(this.createTime);
        }
        if(this.name != null) {
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
        }
        if(this.userID != null) {
            stringBuilder0.append(", userID=");
            stringBuilder0.append(this.userID);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "V1WhiteListUnlockLicense{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

