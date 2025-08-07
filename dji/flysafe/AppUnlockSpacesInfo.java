package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AppUnlockSpacesInfo extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String MCSN;
        public Integer beginTime;
        public Integer endTime;
        public Integer itemID;
        public Integer spaceID;

        public Builder Xx(Integer integer0) {
        }

        public Builder Xxx(Integer integer0) {
        }

        public Builder Xxxx(Integer integer0) {
        }

        public Builder Xxxxx(Integer integer0) {
            this.beginTime = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockSpacesInfo cSg() {
        }

        public Builder tZ(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockSpacesInfo extends ProtoAdapter {
        public AppUnlockSpacesInfo Wwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockSpacesInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpacesInfo appUnlockSpacesInfo0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpacesInfo appUnlockSpacesInfo0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockSpacesInfo appUnlockSpacesInfo0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AppUnlockSpacesInfo)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_BEGINTIME;
    public static final Integer DEFAULT_ENDTIME;
    public static final Integer DEFAULT_ITEMID;
    public static final String DEFAULT_MCSN;
    public static final Integer DEFAULT_SPACEID;
    public final String MCSN;
    public final Integer beginTime;
    public final Integer endTime;
    public final Integer itemID;
    private static final long serialVersionUID;
    public final Integer spaceID;

    static {
    }

    public AppUnlockSpacesInfo(Integer integer0, Integer integer1, Integer integer2, String s, Integer integer3) {
    }

    public AppUnlockSpacesInfo(Integer integer0, Integer integer1, Integer integer2, String s, Integer integer3, ByteString byteString0) {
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
        Builder appUnlockSpacesInfo$Builder0 = new Builder();
        appUnlockSpacesInfo$Builder0.beginTime = this.beginTime;
        appUnlockSpacesInfo$Builder0.endTime = this.endTime;
        appUnlockSpacesInfo$Builder0.spaceID = this.spaceID;
        appUnlockSpacesInfo$Builder0.MCSN = this.MCSN;
        appUnlockSpacesInfo$Builder0.itemID = this.itemID;
        appUnlockSpacesInfo$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return appUnlockSpacesInfo$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

