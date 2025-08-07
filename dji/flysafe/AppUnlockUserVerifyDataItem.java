package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AppUnlockUserVerifyDataItem extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String account;
        public String address;
        public Integer agreed;
        public String company;
        public String createData;
        public String date;
        public String ext1;
        public String ext2;
        public String name;
        public String title;
        public String updateDate;
        public Integer verifyDataID;

        public Builder Zzzzzzzzz(Integer integer0) {
        }

        public Builder Zzzzzzzzzz(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockUserVerifyDataItem cSi() {
        }

        public Builder ub(String s) {
            this.account = s;
            return this;
        }

        public Builder uc(String s) {
        }

        public Builder ud(String s) {
        }

        public Builder ue(String s) {
        }

        public Builder uf(String s) {
        }

        public Builder ug(String s) {
        }

        public Builder uh(String s) {
        }

        public Builder ui(String s) {
        }

        public Builder uj(String s) {
        }

        public Builder uk(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockUserVerifyDataItem extends ProtoAdapter {
        ProtoAdapter_AppUnlockUserVerifyDataItem() {
            super(FieldEncoding.LENGTH_DELIMITED, AppUnlockUserVerifyDataItem.class);
        }

        public AppUnlockUserVerifyDataItem Wwwwwwww(ProtoReader protoReader0) throws IOException {
            Builder appUnlockUserVerifyDataItem$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 1: {
                        appUnlockUserVerifyDataItem$Builder0.Zzzzzzzzzz(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 2: {
                        appUnlockUserVerifyDataItem$Builder0.ub(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 3: {
                        appUnlockUserVerifyDataItem$Builder0.uc(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 4: {
                        appUnlockUserVerifyDataItem$Builder0.ud(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 5: {
                        appUnlockUserVerifyDataItem$Builder0.Zzzzzzzzz(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 6: {
                        appUnlockUserVerifyDataItem$Builder0.ue(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 7: {
                        appUnlockUserVerifyDataItem$Builder0.uf(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 8: {
                        appUnlockUserVerifyDataItem$Builder0.ug(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 9: {
                        appUnlockUserVerifyDataItem$Builder0.uh(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 10: {
                        appUnlockUserVerifyDataItem$Builder0.ui(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 11: {
                        appUnlockUserVerifyDataItem$Builder0.uj(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 12: {
                        goto label_30;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                appUnlockUserVerifyDataItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
            label_30:
                appUnlockUserVerifyDataItem$Builder0.uk(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
            }
            protoReader0.Mmmmm(v);
            return appUnlockUserVerifyDataItem$Builder0.cSi();
        }

        public AppUnlockUserVerifyDataItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockUserVerifyDataItem appUnlockUserVerifyDataItem0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockUserVerifyDataItem appUnlockUserVerifyDataItem0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockUserVerifyDataItem appUnlockUserVerifyDataItem0) throws IOException {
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
    public static final String DEFAULT_ADDRESS;
    public static final Integer DEFAULT_AGREED;
    public static final String DEFAULT_COMPANY;
    public static final String DEFAULT_CREATEDATA;
    public static final String DEFAULT_DATE;
    public static final String DEFAULT_EXT1;
    public static final String DEFAULT_EXT2;
    public static final String DEFAULT_NAME;
    public static final String DEFAULT_TITLE;
    public static final String DEFAULT_UPDATEDATE;
    public static final Integer DEFAULT_VERIFYDATAID;
    public final String account;
    public final String address;
    public final Integer agreed;
    public final String company;
    public final String createData;
    public final String date;
    public final String ext1;
    public final String ext2;
    public final String name;
    private static final long serialVersionUID;
    public final String title;
    public final String updateDate;
    public final Integer verifyDataID;

    static {
    }

    public AppUnlockUserVerifyDataItem(Integer integer0, String s, String s1, String s2, Integer integer1, String s3, String s4, String s5, String s6, String s7, String s8, String s9) {
    }

    public AppUnlockUserVerifyDataItem(Integer integer0, String s, String s1, String s2, Integer integer1, String s3, String s4, String s5, String s6, String s7, String s8, String s9, ByteString byteString0) {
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
            int v3 = this.verifyDataID == null ? 0 : this.verifyDataID.hashCode();
            int v4 = this.account == null ? 0 : this.account.hashCode();
            int v5 = this.name == null ? 0 : this.name.hashCode();
            int v6 = this.date == null ? 0 : this.date.hashCode();
            int v7 = this.agreed == null ? 0 : this.agreed.hashCode();
            int v8 = this.company == null ? 0 : this.company.hashCode();
            int v9 = this.title == null ? 0 : this.title.hashCode();
            int v10 = this.address == null ? 0 : this.address.hashCode();
            int v11 = this.ext1 == null ? 0 : this.ext1.hashCode();
            int v12 = this.ext2 == null ? 0 : this.ext2.hashCode();
            int v13 = this.updateDate == null ? 0 : this.updateDate.hashCode();
            String s = this.createData;
            if(s != null) {
                v2 = s.hashCode();
            }
            v = (((((((((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v7) * 37 + v8) * 37 + v9) * 37 + v10) * 37 + v11) * 37 + v12) * 37 + v13) * 37 + v2;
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

