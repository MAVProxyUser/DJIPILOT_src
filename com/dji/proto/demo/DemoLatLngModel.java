package com.dji.proto.demo;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class DemoLatLngModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer lat;
        public Integer lng;

        public Builder Ll(Integer integer0) {
        }

        public Builder Lll(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DemoLatLngModel bZh() {
        }
    }

    static final class ProtoAdapter_DemoLatLngModel extends ProtoAdapter {
        public DemoLatLngModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DemoLatLngModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoLatLngModel demoLatLngModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoLatLngModel demoLatLngModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DemoLatLngModel demoLatLngModel0) throws IOException {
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
    public static final Integer DEFAULT_LAT;
    public static final Integer DEFAULT_LNG;
    public final Integer lat;
    public final Integer lng;
    private static final long serialVersionUID;

    static {
    }

    public DemoLatLngModel(Integer integer0, Integer integer1) {
    }

    public DemoLatLngModel(Integer integer0, Integer integer1, ByteString byteString0) {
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
            int v3 = this.lat == null ? 0 : this.lat.hashCode();
            Integer integer0 = this.lng;
            if(integer0 != null) {
                v2 = integer0.hashCode();
            }
            v = (v1 + v3) * 37 + v2;
            this.hashCode = v;
        }
        return v;
    }

    public Builder newBuilder() {
        Builder demoLatLngModel$Builder0 = new Builder();
        demoLatLngModel$Builder0.lat = this.lat;
        demoLatLngModel$Builder0.lng = this.lng;
        demoLatLngModel$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return demoLatLngModel$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

