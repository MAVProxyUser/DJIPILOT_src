package com.dji.proto.demo;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class DemoCityName extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String city;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DemoCityName bZg() {
        }

        public Builder oH(String s) {
        }
    }

    static final class ProtoAdapter_DemoCityName extends ProtoAdapter {
        public DemoCityName Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DemoCityName Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoCityName demoCityName0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoCityName demoCityName0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DemoCityName demoCityName0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((DemoCityName)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_CITY;
    public final String city;
    private static final long serialVersionUID;

    static {
    }

    public DemoCityName(String s) {
        this(s, ByteString.EMPTY);
    }

    public DemoCityName(String s, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public Builder newBuilder() {
        Builder demoCityName$Builder0 = new Builder();
        demoCityName$Builder0.city = this.city;
        demoCityName$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return demoCityName$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

