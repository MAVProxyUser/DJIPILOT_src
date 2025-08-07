package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AppUnlockUserVerifyExtraData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String message;
        public String userID;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockUserVerifyExtraData cSj() {
        }

        public Builder ul(String s) {
        }

        public Builder um(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockUserVerifyExtraData extends ProtoAdapter {
        public AppUnlockUserVerifyExtraData Wwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockUserVerifyExtraData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockUserVerifyExtraData appUnlockUserVerifyExtraData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AppUnlockUserVerifyExtraData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_MESSAGE;
    public static final String DEFAULT_USERID;
    public final String message;
    private static final long serialVersionUID;
    public final String userID;

    static {
    }

    public AppUnlockUserVerifyExtraData(String s, String s1) {
    }

    public AppUnlockUserVerifyExtraData(String s, String s1, ByteString byteString0) {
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

