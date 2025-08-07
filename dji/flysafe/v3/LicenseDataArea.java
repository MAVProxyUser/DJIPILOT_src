package dji.flysafe.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class LicenseDataArea extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List area_ids;
        public Integer height_limit;

        public Builder Mmmmmm(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseDataArea cSH() {
            return new LicenseDataArea(this.area_ids, this.height_limit, super.cFk());
        }

        public Builder fd(List list0) {
        }
    }

    static final class ProtoAdapter_LicenseDataArea extends ProtoAdapter {
        public LicenseDataArea Kkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LicenseDataArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataArea licenseDataArea0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseDataArea licenseDataArea0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseDataArea licenseDataArea0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LicenseDataArea)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_HEIGHT_LIMIT;
    public final List area_ids;
    public final Integer height_limit;
    private static final long serialVersionUID;

    static {
    }

    public LicenseDataArea(List list0, Integer integer0) {
        this(list0, integer0, ByteString.EMPTY);
    }

    public LicenseDataArea(List list0, Integer integer0, ByteString byteString0) {
        super(LicenseDataArea.ADAPTER, byteString0);
        this.area_ids = Internal.Wwwwwwwwwwwwwwwwwwwwwwwww("area_ids", list0);
        this.height_limit = integer0;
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
        Builder licenseDataArea$Builder0 = new Builder();
        licenseDataArea$Builder0.area_ids = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("area_ids", this.area_ids);
        licenseDataArea$Builder0.height_limit = this.height_limit;
        licenseDataArea$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return licenseDataArea$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

