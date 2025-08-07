package dji.flysafe.v3;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class LicenseGroup extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public LicenseGroupInfo info;
        public List licenses;
        public Integer version;

        public Builder() {
            this.licenses = Internal.cFx();
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupInfo licenseGroupInfo0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSM();
        }

        public LicenseGroup cSM() {
        }

        public Builder ff(List list0) {
        }

        public Builder sometimesNaive(Integer integer0) {
        }
    }

    static final class ProtoAdapter_LicenseGroup extends ProtoAdapter {
        ProtoAdapter_LicenseGroup() {
            super(FieldEncoding.LENGTH_DELIMITED, LicenseGroup.class);
        }

        public LicenseGroup Kk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseGroup Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroup licenseGroup0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroup licenseGroup0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseGroup licenseGroup0) throws IOException {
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
    public static final Integer DEFAULT_VERSION;
    public final LicenseGroupInfo info;
    public final List licenses;
    private static final long serialVersionUID;
    public final Integer version;

    static {
    }

    public LicenseGroup(Integer integer0, LicenseGroupInfo licenseGroupInfo0, List list0) {
    }

    public LicenseGroup(Integer integer0, LicenseGroupInfo licenseGroupInfo0, List list0, ByteString byteString0) {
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
        Builder licenseGroup$Builder0 = new Builder();
        licenseGroup$Builder0.version = this.version;
        licenseGroup$Builder0.info = this.info;
        licenseGroup$Builder0.licenses = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("licenses", this.licenses);
        licenseGroup$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return licenseGroup$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

