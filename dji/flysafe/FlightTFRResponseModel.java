package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class FlightTFRResponseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String amba_tfrs_data;
        public String amba_uid;
        public String tfrs_data;
        public List tfrs_infos;
        public String uid;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.cSn();
        }

        public FlightTFRResponseModel cSn() {
        }

        public Builder eU(List list0) {
        }

        public Builder uu(String s) {
        }

        public Builder uv(String s) {
        }

        public Builder uw(String s) {
        }

        public Builder ux(String s) {
        }
    }

    static final class ProtoAdapter_FlightTFRResponseModel extends ProtoAdapter {
        ProtoAdapter_FlightTFRResponseModel() {
            super(FieldEncoding.LENGTH_DELIMITED, FlightTFRResponseModel.class);
        }

        public FlightTFRResponseModel Www(ProtoReader protoReader0) throws IOException {
        }

        public FlightTFRResponseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightTFRResponseModel flightTFRResponseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightTFRResponseModel flightTFRResponseModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, FlightTFRResponseModel flightTFRResponseModel0) throws IOException {
            if(flightTFRResponseModel0.tfrs_data != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, flightTFRResponseModel0.tfrs_data);
            }
            if(flightTFRResponseModel0.uid != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, flightTFRResponseModel0.uid);
            }
            LimitArea.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, flightTFRResponseModel0.tfrs_infos);
            if(flightTFRResponseModel0.amba_uid != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, flightTFRResponseModel0.amba_uid);
            }
            if(flightTFRResponseModel0.amba_tfrs_data != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 5, flightTFRResponseModel0.amba_tfrs_data);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(flightTFRResponseModel0.unknownFields());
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
    public static final String DEFAULT_AMBA_TFRS_DATA;
    public static final String DEFAULT_AMBA_UID;
    public static final String DEFAULT_TFRS_DATA;
    public static final String DEFAULT_UID;
    public final String amba_tfrs_data;
    public final String amba_uid;
    private static final long serialVersionUID;
    public final String tfrs_data;
    public final List tfrs_infos;
    public final String uid;

    static {
        FlightTFRResponseModel.ADAPTER = new ProtoAdapter_FlightTFRResponseModel();
    }

    public FlightTFRResponseModel(String s, String s1, List list0, String s2, String s3) {
    }

    public FlightTFRResponseModel(String s, String s1, List list0, String s2, String s3, ByteString byteString0) {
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

