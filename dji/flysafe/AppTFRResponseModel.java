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

public final class AppTFRResponseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List tfrs_infos;
        public Integer time_stamp;
        public String uid;

        public Builder Xxxxxxxxxxx(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppTFRResponseModel cSd() {
        }

        public Builder eR(List list0) {
        }

        public Builder tI(String s) {
        }
    }

    static final class ProtoAdapter_AppTFRResponseModel extends ProtoAdapter {
        ProtoAdapter_AppTFRResponseModel() {
            super(FieldEncoding.LENGTH_DELIMITED, AppTFRResponseModel.class);
        }

        public AppTFRResponseModel Wwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppTFRResponseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppTFRResponseModel appTFRResponseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppTFRResponseModel appTFRResponseModel0) {
            int v = 0;
            int v1 = appTFRResponseModel0.time_stamp == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(1, appTFRResponseModel0.time_stamp);
            if(appTFRResponseModel0.uid != null) {
                v = ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(2, appTFRResponseModel0.uid);
            }
            return v1 + v + LimitArea.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(3, appTFRResponseModel0.tfrs_infos) + appTFRResponseModel0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppTFRResponseModel appTFRResponseModel0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AppTFRResponseModel)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_TIME_STAMP;
    public static final String DEFAULT_UID;
    private static final long serialVersionUID;
    public final List tfrs_infos;
    public final Integer time_stamp;
    public final String uid;

    static {
    }

    public AppTFRResponseModel(Integer integer0, String s, List list0) {
    }

    public AppTFRResponseModel(Integer integer0, String s, List list0, ByteString byteString0) {
        super(AppTFRResponseModel.ADAPTER, byteString0);
        this.time_stamp = integer0;
        this.uid = s;
        this.tfrs_infos = Internal.Wwwwwwwwwwwwwwwwwwwwwwwww("tfrs_infos", list0);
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
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

