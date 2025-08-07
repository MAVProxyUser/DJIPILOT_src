package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AppUnlockSapceExtraData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer count;
        public String message;
        public Integer pageNumber;

        public Builder Xxxxxxxxx(Integer integer0) {
        }

        public Builder Xxxxxxxxxx(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockSapceExtraData cSe() {
        }

        public Builder tJ(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockSapceExtraData extends ProtoAdapter {
        public AppUnlockSapceExtraData Wwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockSapceExtraData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSapceExtraData appUnlockSapceExtraData0) {
            Builder appUnlockSapceExtraData$Builder0 = appUnlockSapceExtraData0.newBuilder();
            appUnlockSapceExtraData$Builder0.cFj();
            return appUnlockSapceExtraData$Builder0.cSe();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Wwwwwwwwwwww(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSapceExtraData appUnlockSapceExtraData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockSapceExtraData appUnlockSapceExtraData0) throws IOException {
            if(appUnlockSapceExtraData0.message != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, appUnlockSapceExtraData0.message);
            }
            if(appUnlockSapceExtraData0.count != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, appUnlockSapceExtraData0.count);
            }
            if(appUnlockSapceExtraData0.pageNumber != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, appUnlockSapceExtraData0.pageNumber);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(appUnlockSapceExtraData0.unknownFields());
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
    public static final Integer DEFAULT_COUNT;
    public static final String DEFAULT_MESSAGE;
    public static final Integer DEFAULT_PAGENUMBER;
    public final Integer count;
    public final String message;
    public final Integer pageNumber;
    private static final long serialVersionUID;

    static {
    }

    public AppUnlockSapceExtraData(String s, Integer integer0, Integer integer1) {
    }

    public AppUnlockSapceExtraData(String s, Integer integer0, Integer integer1, ByteString byteString0) {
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
            int v3 = this.message == null ? 0 : this.message.hashCode();
            int v4 = this.count == null ? 0 : this.count.hashCode();
            Integer integer0 = this.pageNumber;
            if(integer0 != null) {
                v2 = integer0.hashCode();
            }
            v = ((v1 + v3) * 37 + v4) * 37 + v2;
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

