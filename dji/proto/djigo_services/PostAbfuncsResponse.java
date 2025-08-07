package dji.proto.djigo_services;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class PostAbfuncsResponse extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean ab_funcs_result;
        public String aes_result;

        public Builder Ae(String s) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public PostAbfuncsResponse dMm() {
            return new PostAbfuncsResponse(this.ab_funcs_result, this.aes_result, super.cFk());
        }

        public Builder el(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_PostAbfuncsResponse extends ProtoAdapter {
        public PostAbfuncsResponse Illllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public PostAbfuncsResponse Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PostAbfuncsResponse postAbfuncsResponse0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PostAbfuncsResponse postAbfuncsResponse0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, PostAbfuncsResponse postAbfuncsResponse0) throws IOException {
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
    public static final Boolean DEFAULT_AB_FUNCS_RESULT;
    public static final String DEFAULT_AES_RESULT;
    public final Boolean ab_funcs_result;
    public final String aes_result;
    private static final long serialVersionUID;

    static {
    }

    public PostAbfuncsResponse(Boolean boolean0, String s) {
        this(boolean0, s, ByteString.EMPTY);
    }

    public PostAbfuncsResponse(Boolean boolean0, String s, ByteString byteString0) {
        super(PostAbfuncsResponse.ADAPTER, byteString0);
        this.ab_funcs_result = boolean0;
        this.aes_result = s;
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

