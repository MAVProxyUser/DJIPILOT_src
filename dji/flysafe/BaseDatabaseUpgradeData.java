package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class BaseDatabaseUpgradeData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer fileSize;
        public Integer status;
        public Integer upgradeState;
        public String upgradeURL;
        public String version;

        public Builder Zzzzz(Integer integer0) {
        }

        public Builder Zzzzzz(Integer integer0) {
        }

        public Builder Zzzzzzz(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public BaseDatabaseUpgradeData cSl() {
        }

        public Builder us(String s) {
        }

        public Builder ut(String s) {
        }
    }

    static final class ProtoAdapter_BaseDatabaseUpgradeData extends ProtoAdapter {
        public BaseDatabaseUpgradeData Wwwww(ProtoReader protoReader0) throws IOException {
        }

        public BaseDatabaseUpgradeData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseDatabaseUpgradeData baseDatabaseUpgradeData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseDatabaseUpgradeData baseDatabaseUpgradeData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, BaseDatabaseUpgradeData baseDatabaseUpgradeData0) throws IOException {
            if(baseDatabaseUpgradeData0.version != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, baseDatabaseUpgradeData0.version);
            }
            if(baseDatabaseUpgradeData0.fileSize != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, baseDatabaseUpgradeData0.fileSize);
            }
            if(baseDatabaseUpgradeData0.upgradeURL != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, baseDatabaseUpgradeData0.upgradeURL);
            }
            if(baseDatabaseUpgradeData0.upgradeState != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, baseDatabaseUpgradeData0.upgradeState);
            }
            if(baseDatabaseUpgradeData0.status != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 5, baseDatabaseUpgradeData0.status);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(baseDatabaseUpgradeData0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseDatabaseUpgradeData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseDatabaseUpgradeData)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_FILESIZE;
    public static final Integer DEFAULT_STATUS;
    public static final Integer DEFAULT_UPGRADESTATE;
    public static final String DEFAULT_UPGRADEURL;
    public static final String DEFAULT_VERSION;
    public final Integer fileSize;
    private static final long serialVersionUID;
    public final Integer status;
    public final Integer upgradeState;
    public final String upgradeURL;
    public final String version;

    static {
    }

    public BaseDatabaseUpgradeData(String s, Integer integer0, String s1, Integer integer1, Integer integer2) {
        this(s, integer0, s1, integer1, integer2, ByteString.EMPTY);
    }

    public BaseDatabaseUpgradeData(String s, Integer integer0, String s1, Integer integer1, Integer integer2, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof BaseDatabaseUpgradeData) ? false : (this.unknownFields().equals(((BaseDatabaseUpgradeData)object0).unknownFields())) && (Internal.equals(this.version, ((BaseDatabaseUpgradeData)object0).version)) && (Internal.equals(this.fileSize, ((BaseDatabaseUpgradeData)object0).fileSize)) && (Internal.equals(this.upgradeURL, ((BaseDatabaseUpgradeData)object0).upgradeURL)) && (Internal.equals(this.upgradeState, ((BaseDatabaseUpgradeData)object0).upgradeState)) && (Internal.equals(this.status, ((BaseDatabaseUpgradeData)object0).status));
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.version == null ? 0 : this.version.hashCode();
            int v4 = this.fileSize == null ? 0 : this.fileSize.hashCode();
            int v5 = this.upgradeURL == null ? 0 : this.upgradeURL.hashCode();
            int v6 = this.upgradeState == null ? 0 : this.upgradeState.hashCode();
            Integer integer0 = this.status;
            if(integer0 != null) {
                v2 = integer0.hashCode();
            }
            v = ((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v2;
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

