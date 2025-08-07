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

public final class AppUnlockSpacesResponseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public AppUnlockSapceExtraData extraData;
        public String signature;
        public AppUnlockSpaceDataStatus status;
        public Integer time;
        public List unlockSpaceItems;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSapceExtraData appUnlockSapceExtraData0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpaceDataStatus appUnlockSpaceDataStatus0) {
        }

        public Builder Zzzzzzzzzzz(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSh();
        }

        public AppUnlockSpacesResponseModel cSh() {
            return new AppUnlockSpacesResponseModel(this.time, this.signature, this.status, this.extraData, this.unlockSpaceItems, super.cFk());
        }

        public Builder eS(List list0) {
            Internal.ef(list0);
            this.unlockSpaceItems = list0;
            return this;
        }

        public Builder ua(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockSpacesResponseModel extends ProtoAdapter {
        ProtoAdapter_AppUnlockSpacesResponseModel() {
            super(FieldEncoding.LENGTH_DELIMITED, AppUnlockSpacesResponseModel.class);
        }

        public AppUnlockSpacesResponseModel Wwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockSpacesResponseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpacesResponseModel appUnlockSpacesResponseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpacesResponseModel appUnlockSpacesResponseModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockSpacesResponseModel appUnlockSpacesResponseModel0) throws IOException {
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
    public static final String DEFAULT_SIGNATURE;
    public static final AppUnlockSpaceDataStatus DEFAULT_STATUS;
    public static final Integer DEFAULT_TIME;
    public final AppUnlockSapceExtraData extraData;
    private static final long serialVersionUID;
    public final String signature;
    public final AppUnlockSpaceDataStatus status;
    public final Integer time;
    public final List unlockSpaceItems;

    static {
        AppUnlockSpacesResponseModel.ADAPTER = new ProtoAdapter_AppUnlockSpacesResponseModel();
        AppUnlockSpacesResponseModel.DEFAULT_TIME = (int)0;
        AppUnlockSpacesResponseModel.DEFAULT_STATUS = AppUnlockSpaceDataStatus.Inactivate;
    }

    public AppUnlockSpacesResponseModel(Integer integer0, String s, AppUnlockSpaceDataStatus appUnlockSpaceDataStatus0, AppUnlockSapceExtraData appUnlockSapceExtraData0, List list0) {
    }

    public AppUnlockSpacesResponseModel(Integer integer0, String s, AppUnlockSpaceDataStatus appUnlockSpaceDataStatus0, AppUnlockSapceExtraData appUnlockSapceExtraData0, List list0, ByteString byteString0) {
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

