package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class License extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public LicenseData data;
        public ByteString desc_java;
        public String description;
        public Integer end_at;
        public Integer id;
        public Integer start_at;
        public Boolean user_only;

        public Builder Mmmmmmm(Integer integer0) {
        }

        public Builder Mmmmmmmm(Integer integer0) {
        }

        public Builder Mmmmmmmmm(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseData licenseData0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public License cSF() {
            return new License(this.id, this.description, this.start_at, this.end_at, this.user_only, this.data, this.desc_java, super.cFk());
        }

        public Builder ec(Boolean boolean0) {
        }

        public Builder uY(String s) {
        }
    }

    static final class ProtoAdapter_License extends ProtoAdapter {
        public License Kkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public License Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(License license0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(License license0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, License license0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((License)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_DESCRIPTION;
    public static final ByteString DEFAULT_DESC_JAVA;
    public static final Integer DEFAULT_END_AT;
    public static final Integer DEFAULT_ID;
    public static final Integer DEFAULT_START_AT;
    public static final Boolean DEFAULT_USER_ONLY;
    public final LicenseData data;
    public final ByteString desc_java;
    public final String description;
    public final Integer end_at;
    public final Integer id;
    private static final long serialVersionUID;
    public final Integer start_at;
    public final Boolean user_only;

    static {
    }

    public License(Integer integer0, String s, Integer integer1, Integer integer2, Boolean boolean0, LicenseData licenseData0, ByteString byteString0) {
    }

    public License(Integer integer0, String s, Integer integer1, Integer integer2, Boolean boolean0, LicenseData licenseData0, ByteString byteString0, ByteString byteString1) {
        super(License.ADAPTER, byteString1);
        this.id = integer0;
        this.description = s;
        this.start_at = integer1;
        this.end_at = integer2;
        this.user_only = boolean0;
        this.data = licenseData0;
        this.desc_java = byteString0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof License) ? false : (this.unknownFields().equals(((License)object0).unknownFields())) && (Internal.equals(this.id, ((License)object0).id)) && (Internal.equals(this.description, ((License)object0).description)) && (Internal.equals(this.start_at, ((License)object0).start_at)) && (Internal.equals(this.end_at, ((License)object0).end_at)) && (Internal.equals(this.user_only, ((License)object0).user_only)) && (Internal.equals(this.data, ((License)object0).data)) && (Internal.equals(this.desc_java, ((License)object0).desc_java));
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

