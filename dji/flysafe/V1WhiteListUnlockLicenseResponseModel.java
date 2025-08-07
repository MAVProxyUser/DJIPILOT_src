package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class V1WhiteListUnlockLicenseResponseModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List whiteListUnlockLicenses;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WhiteListUnlockLicenseResponseModel cSD() {
        }

        public Builder fc(List list0) {
        }
    }

    static final class ProtoAdapter_V1WhiteListUnlockLicenseResponseModel extends ProtoAdapter {
        public V1WhiteListUnlockLicenseResponseModel Kkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public V1WhiteListUnlockLicenseResponseModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListUnlockLicenseResponseModel v1WhiteListUnlockLicenseResponseModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WhiteListUnlockLicenseResponseModel v1WhiteListUnlockLicenseResponseModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WhiteListUnlockLicenseResponseModel v1WhiteListUnlockLicenseResponseModel0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((V1WhiteListUnlockLicenseResponseModel)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    private static final long serialVersionUID;
    public final List whiteListUnlockLicenses;

    static {
    }

    public V1WhiteListUnlockLicenseResponseModel(List list0) {
    }

    public V1WhiteListUnlockLicenseResponseModel(List list0, ByteString byteString0) {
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

