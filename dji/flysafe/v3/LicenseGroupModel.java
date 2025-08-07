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

public final class LicenseGroupModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer create_at;
        public LicenseGroupInfo group_info;
        public List license_models;
        public Integer version;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupInfo licenseGroupInfo0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LicenseGroupModel cSO() {
        }

        public Builder fg(List list0) {
        }

        public Builder h(Integer integer0) {
        }

        public Builder i(Integer integer0) {
        }
    }

    static final class ProtoAdapter_LicenseGroupModel extends ProtoAdapter {
        public LicenseGroupModel Illlllllllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
            Builder licenseGroupModel$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return licenseGroupModel$Builder0.cSO();
                }
                case 1: {
                    licenseGroupModel$Builder0.h(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    licenseGroupModel$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LicenseGroupInfo)LicenseGroupInfo.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 3: {
                    licenseGroupModel$Builder0.i(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 4: {
                    licenseGroupModel$Builder0.license_models.add(LicenseModel.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    licenseGroupModel$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public LicenseGroupModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupModel licenseGroupModel0) {
            Builder licenseGroupModel$Builder0 = licenseGroupModel0.newBuilder();
            if(licenseGroupModel$Builder0.group_info != null) {
                licenseGroupModel$Builder0.group_info = (LicenseGroupInfo)LicenseGroupInfo.ADAPTER.ee(licenseGroupModel$Builder0.group_info);
            }
            Internal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(licenseGroupModel$Builder0.license_models, LicenseModel.ADAPTER);
            licenseGroupModel$Builder0.cFj();
            return licenseGroupModel$Builder0.cSO();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illlllllllllllllllllllllllll(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseGroupModel licenseGroupModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LicenseGroupModel licenseGroupModel0) throws IOException {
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
    public static final Integer DEFAULT_CREATE_AT;
    public static final Integer DEFAULT_VERSION;
    public final Integer create_at;
    public final LicenseGroupInfo group_info;
    public final List license_models;
    private static final long serialVersionUID;
    public final Integer version;

    static {
        LicenseGroupModel.ADAPTER = new ProtoAdapter_LicenseGroupModel();
        Integer integer0 = (int)0;
        LicenseGroupModel.DEFAULT_VERSION = integer0;
        LicenseGroupModel.DEFAULT_CREATE_AT = integer0;
    }

    public LicenseGroupModel(Integer integer0, LicenseGroupInfo licenseGroupInfo0, Integer integer1, List list0) {
    }

    public LicenseGroupModel(Integer integer0, LicenseGroupInfo licenseGroupInfo0, Integer integer1, List list0, ByteString byteString0) {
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
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

