package dji.proto.djigo_services;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class PostAbFuncsRequest extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String app_uuid;
        public String func_uuid;
        public Integer product_type;

        public Builder Ac(String s) {
        }

        public Builder Ad(String s) {
            this.func_uuid = s;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public PostAbFuncsRequest dMl() {
            return new PostAbFuncsRequest(this.app_uuid, this.func_uuid, this.product_type, super.cFk());
        }

        public Builder v(Integer integer0) {
        }
    }

    static final class ProtoAdapter_PostAbFuncsRequest extends ProtoAdapter {
        public PostAbFuncsRequest Illlllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public PostAbFuncsRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PostAbFuncsRequest postAbFuncsRequest0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PostAbFuncsRequest postAbFuncsRequest0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, PostAbFuncsRequest postAbFuncsRequest0) throws IOException {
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
    public static final String DEFAULT_APP_UUID;
    public static final String DEFAULT_FUNC_UUID;
    public static final Integer DEFAULT_PRODUCT_TYPE;
    public final String app_uuid;
    public final String func_uuid;
    public final Integer product_type;
    private static final long serialVersionUID;

    static {
    }

    public PostAbFuncsRequest(String s, String s1, Integer integer0) {
        this(s, s1, integer0, ByteString.EMPTY);
    }

    public PostAbFuncsRequest(String s, String s1, Integer integer0, ByteString byteString0) {
        super(PostAbFuncsRequest.ADAPTER, byteString0);
        this.app_uuid = s;
        this.func_uuid = s1;
        this.product_type = integer0;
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

