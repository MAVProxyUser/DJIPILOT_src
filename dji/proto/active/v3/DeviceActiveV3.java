package dji.proto.active.v3;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class DeviceActiveV3 extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List contents;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DeviceActiveV3 dMe() {
        }

        public Builder gf(List list0) {
        }
    }

    static final class ProtoAdapter_DeviceActiveV3 extends ProtoAdapter {
        public DeviceActiveV3 Illlllllllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public DeviceActiveV3 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceActiveV3 deviceActiveV30) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceActiveV3 deviceActiveV30) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DeviceActiveV3 deviceActiveV30) throws IOException {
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
    public final List contents;
    private static final long serialVersionUID;

    static {
    }

    public DeviceActiveV3(List list0) {
    }

    public DeviceActiveV3(List list0, ByteString byteString0) {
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
        Builder deviceActiveV3$Builder0 = new Builder();
        deviceActiveV3$Builder0.contents = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("contents", this.contents);
        deviceActiveV3$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return deviceActiveV3$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

