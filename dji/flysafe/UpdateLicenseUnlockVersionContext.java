package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class UpdateLicenseUnlockVersionContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public LicenseUnlockVersion unlock_version;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseUnlockVersion licenseUnlockVersion0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSA();
        }

        public UpdateLicenseUnlockVersionContext cSA() {
            return new UpdateLicenseUnlockVersionContext(this.unlock_version, super.cFk());
        }
    }

    static final class ProtoAdapter_UpdateLicenseUnlockVersionContext extends ProtoAdapter {
        ProtoAdapter_UpdateLicenseUnlockVersionContext() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateLicenseUnlockVersionContext.class);
        }

        public UpdateLicenseUnlockVersionContext Kkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public UpdateLicenseUnlockVersionContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateLicenseUnlockVersionContext updateLicenseUnlockVersionContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateLicenseUnlockVersionContext updateLicenseUnlockVersionContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, UpdateLicenseUnlockVersionContext updateLicenseUnlockVersionContext0) throws IOException {
            if(updateLicenseUnlockVersionContext0.unlock_version != null) {
                LicenseUnlockVersion.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, updateLicenseUnlockVersionContext0.unlock_version);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(updateLicenseUnlockVersionContext0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UpdateLicenseUnlockVersionContext)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final LicenseUnlockVersion DEFAULT_UNLOCK_VERSION;
    private static final long serialVersionUID;
    public final LicenseUnlockVersion unlock_version;

    static {
    }

    public UpdateLicenseUnlockVersionContext(LicenseUnlockVersion licenseUnlockVersion0) {
    }

    public UpdateLicenseUnlockVersionContext(LicenseUnlockVersion licenseUnlockVersion0, ByteString byteString0) {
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
        Builder updateLicenseUnlockVersionContext$Builder0 = new Builder();
        updateLicenseUnlockVersionContext$Builder0.unlock_version = this.unlock_version;
        updateLicenseUnlockVersionContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return updateLicenseUnlockVersionContext$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

