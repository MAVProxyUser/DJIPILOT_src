package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class NetworkingRequestData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String request_api;
        public String request_method;
        public String request_params_string;
        public String request_signature;
        public Boolean request_used_form;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public NetworkingRequestData cSr() {
        }

        public Builder dZ(Boolean boolean0) {
        }

        public Builder uD(String s) {
        }

        public Builder uE(String s) {
        }

        public Builder uF(String s) {
        }

        public Builder uG(String s) {
        }
    }

    static final class ProtoAdapter_NetworkingRequestData extends ProtoAdapter {
        public NetworkingRequestData Kkkkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public NetworkingRequestData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkingRequestData networkingRequestData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkingRequestData networkingRequestData0) {
            int v = 0;
            int v1 = networkingRequestData0.request_params_string == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(1, networkingRequestData0.request_params_string);
            int v2 = networkingRequestData0.request_api == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(2, networkingRequestData0.request_api);
            int v3 = networkingRequestData0.request_signature == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(3, networkingRequestData0.request_signature);
            int v4 = networkingRequestData0.request_method == null ? 0 : ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwww(4, networkingRequestData0.request_method);
            if(networkingRequestData0.request_used_form != null) {
                v = ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwww(5, networkingRequestData0.request_used_form);
            }
            return v1 + v2 + v3 + v4 + v + networkingRequestData0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, NetworkingRequestData networkingRequestData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((NetworkingRequestData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_REQUEST_API;
    public static final String DEFAULT_REQUEST_METHOD;
    public static final String DEFAULT_REQUEST_PARAMS_STRING;
    public static final String DEFAULT_REQUEST_SIGNATURE;
    public static final Boolean DEFAULT_REQUEST_USED_FORM;
    public final String request_api;
    public final String request_method;
    public final String request_params_string;
    public final String request_signature;
    public final Boolean request_used_form;
    private static final long serialVersionUID;

    static {
    }

    public NetworkingRequestData(String s, String s1, String s2, String s3, Boolean boolean0) {
    }

    public NetworkingRequestData(String s, String s1, String s2, String s3, Boolean boolean0, ByteString byteString0) {
        super(NetworkingRequestData.ADAPTER, byteString0);
        this.request_params_string = s;
        this.request_api = s1;
        this.request_signature = s2;
        this.request_method = s3;
        this.request_used_form = boolean0;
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
            int v3 = this.request_params_string == null ? 0 : this.request_params_string.hashCode();
            int v4 = this.request_api == null ? 0 : this.request_api.hashCode();
            int v5 = this.request_signature == null ? 0 : this.request_signature.hashCode();
            int v6 = this.request_method == null ? 0 : this.request_method.hashCode();
            Boolean boolean0 = this.request_used_form;
            if(boolean0 != null) {
                v2 = boolean0.hashCode();
            }
            v = ((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v2;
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

