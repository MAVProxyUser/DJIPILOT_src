package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class LicenseStatus extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean enable;
        public Boolean in_valid_date;
        public Boolean invalid;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseStatus cSQ() {
        }

        public Builder ed(Boolean boolean0) {
        }

        public Builder ee(Boolean boolean0) {
        }

        public Builder ef(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_LicenseStatus extends ProtoAdapter {
        public LicenseStatus Illlllllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public LicenseStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseStatus licenseStatus0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseStatus licenseStatus0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illlllllllllllllllllllllll(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseStatus licenseStatus0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((LicenseStatus)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LicenseStatus)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Boolean DEFAULT_ENABLE;
    public static final Boolean DEFAULT_INVALID;
    public static final Boolean DEFAULT_IN_VALID_DATE;
    public final Boolean enable;
    public final Boolean in_valid_date;
    public final Boolean invalid;
    private static final long serialVersionUID;

    static {
        LicenseStatus.ADAPTER = new ProtoAdapter_LicenseStatus();
        Boolean boolean0 = Boolean.valueOf(false);
        LicenseStatus.DEFAULT_ENABLE = boolean0;
        LicenseStatus.DEFAULT_IN_VALID_DATE = boolean0;
        LicenseStatus.DEFAULT_INVALID = boolean0;
    }

    public LicenseStatus(Boolean boolean0, Boolean boolean1, Boolean boolean2) {
        this(boolean0, boolean1, boolean2, ByteString.EMPTY);
    }

    public LicenseStatus(Boolean boolean0, Boolean boolean1, Boolean boolean2, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof LicenseStatus) ? false : (this.unknownFields().equals(((LicenseStatus)object0).unknownFields())) && (Internal.equals(this.enable, ((LicenseStatus)object0).enable)) && (Internal.equals(this.in_valid_date, ((LicenseStatus)object0).in_valid_date)) && (Internal.equals(this.invalid, ((LicenseStatus)object0).invalid));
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

