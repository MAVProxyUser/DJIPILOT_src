package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class AppUnlockVerifyResponseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String country;
        public AppUnlockUserVerifyExtraData extraData;
        public String signature;
        public Integer time;
        public String type;
        public String url;
        public String urlKey;
        public List verifyDataItems;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0) {
        }

        public Builder Zzzzzzzz(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockVerifyResponseModel cSk() {
        }

        public Builder eT(List list0) {
        }

        public Builder un(String s) {
        }

        public Builder uo(String s) {
        }

        public Builder up(String s) {
        }

        public Builder uq(String s) {
            this.url = s;
            return this;
        }

        public Builder ur(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockVerifyResponseModel extends ProtoAdapter {
        ProtoAdapter_AppUnlockVerifyResponseModel() {
            super(FieldEncoding.LENGTH_DELIMITED, AppUnlockVerifyResponseModel.class);
        }

        public AppUnlockVerifyResponseModel Wwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockVerifyResponseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockVerifyResponseModel appUnlockVerifyResponseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockVerifyResponseModel appUnlockVerifyResponseModel0) {
            int v = 0;
            int v1 = (appUnlockVerifyResponseModel0.country == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(1, appUnlockVerifyResponseModel0.country)) + (appUnlockVerifyResponseModel0.time == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(2, appUnlockVerifyResponseModel0.time)) + (appUnlockVerifyResponseModel0.signature == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(3, appUnlockVerifyResponseModel0.signature)) + (appUnlockVerifyResponseModel0.type == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(4, appUnlockVerifyResponseModel0.type)) + (appUnlockVerifyResponseModel0.url == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(5, appUnlockVerifyResponseModel0.url)) + (appUnlockVerifyResponseModel0.urlKey == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(6, appUnlockVerifyResponseModel0.urlKey)) + AppUnlockUserVerifyDataItem.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(7, appUnlockVerifyResponseModel0.verifyDataItems);
            if(appUnlockVerifyResponseModel0.extraData != null) {
                v = AppUnlockUserVerifyExtraData.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(8, appUnlockVerifyResponseModel0.extraData);
            }
            return v1 + v + appUnlockVerifyResponseModel0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockVerifyResponseModel appUnlockVerifyResponseModel0) throws IOException {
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
    public static final String DEFAULT_COUNTRY;
    public static final String DEFAULT_SIGNATURE;
    public static final Integer DEFAULT_TIME;
    public static final String DEFAULT_TYPE;
    public static final String DEFAULT_URL;
    public static final String DEFAULT_URLKEY;
    public final String country;
    public final AppUnlockUserVerifyExtraData extraData;
    private static final long serialVersionUID;
    public final String signature;
    public final Integer time;
    public final String type;
    public final String url;
    public final String urlKey;
    public final List verifyDataItems;

    static {
        AppUnlockVerifyResponseModel.ADAPTER = new ProtoAdapter_AppUnlockVerifyResponseModel();
        AppUnlockVerifyResponseModel.DEFAULT_TIME = (int)0;
    }

    public AppUnlockVerifyResponseModel(String s, Integer integer0, String s1, String s2, String s3, String s4, List list0, AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0) {
    }

    public AppUnlockVerifyResponseModel(String s, Integer integer0, String s1, String s2, String s3, String s4, List list0, AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = 0;
            int v2 = (((((((this.unknownFields().hashCode() * 37 + (this.country == null ? 0 : this.country.hashCode())) * 37 + (this.time == null ? 0 : this.time.hashCode())) * 37 + (this.signature == null ? 0 : this.signature.hashCode())) * 37 + (this.type == null ? 0 : this.type.hashCode())) * 37 + (this.url == null ? 0 : this.url.hashCode())) * 37 + (this.urlKey == null ? 0 : this.urlKey.hashCode())) * 37 + this.verifyDataItems.hashCode()) * 37;
            AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0 = this.extraData;
            if(appUnlockUserVerifyExtraData0 != null) {
                v1 = appUnlockUserVerifyExtraData0.hashCode();
            }
            v = v2 + v1;
            this.hashCode = v;
        }
        return v;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder appUnlockVerifyResponseModel$Builder0 = new Builder();
        appUnlockVerifyResponseModel$Builder0.country = this.country;
        appUnlockVerifyResponseModel$Builder0.time = this.time;
        appUnlockVerifyResponseModel$Builder0.signature = this.signature;
        appUnlockVerifyResponseModel$Builder0.type = this.type;
        appUnlockVerifyResponseModel$Builder0.url = this.url;
        appUnlockVerifyResponseModel$Builder0.urlKey = this.urlKey;
        appUnlockVerifyResponseModel$Builder0.verifyDataItems = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("verifyDataItems", this.verifyDataItems);
        appUnlockVerifyResponseModel$Builder0.extraData = this.extraData;
        appUnlockVerifyResponseModel$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return appUnlockVerifyResponseModel$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

