package com.dji.service.areacode.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class DJIACPolygonList extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List pointList;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ccj();
        }

        public DJIACPolygonList ccj() {
            return new DJIACPolygonList(this.pointList, super.cFk());
        }

        public Builder dF(List list0) {
        }
    }

    static final class ProtoAdapter_DJIACPolygonList extends ProtoAdapter {
        public DJIACPolygonList Wwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DJIACPolygonList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACPolygonList dJIACPolygonList0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACPolygonList dJIACPolygonList0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DJIACPolygonList dJIACPolygonList0) throws IOException {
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
    public final List pointList;
    private static final long serialVersionUID;

    static {
    }

    public DJIACPolygonList(List list0) {
    }

    public DJIACPolygonList(List list0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public Builder newBuilder() {
        Builder dJIACPolygonList$Builder0 = new Builder();
        dJIACPolygonList$Builder0.pointList = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("pointList", this.pointList);
        dJIACPolygonList$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return dJIACPolygonList$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

