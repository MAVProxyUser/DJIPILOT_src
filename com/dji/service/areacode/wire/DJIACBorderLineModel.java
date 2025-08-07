package com.dji.service.areacode.wire;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class DJIACBorderLineModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String ac;
        public List polygonList;

        public Builder() {
            this.polygonList = Internal.cFx();
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ccf();
        }

        public DJIACBorderLineModel ccf() {
        }

        public Builder dD(List list0) {
        }

        public Builder pf(String s) {
        }
    }

    static final class ProtoAdapter_DJIACBorderLineModel extends ProtoAdapter {
        ProtoAdapter_DJIACBorderLineModel() {
            super(FieldEncoding.LENGTH_DELIMITED, DJIACBorderLineModel.class);
        }

        public DJIACBorderLineModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DJIACBorderLineModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACBorderLineModel dJIACBorderLineModel0) {
            Builder dJIACBorderLineModel$Builder0 = dJIACBorderLineModel0.newBuilder();
            Internal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIACBorderLineModel$Builder0.polygonList, DJIACPolygonList.ADAPTER);
            dJIACBorderLineModel$Builder0.cFj();
            return dJIACBorderLineModel$Builder0.ccf();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACBorderLineModel dJIACBorderLineModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DJIACBorderLineModel dJIACBorderLineModel0) throws IOException {
            ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, dJIACBorderLineModel0.ac);
            DJIACPolygonList.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, dJIACBorderLineModel0.polygonList);
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIACBorderLineModel0.unknownFields());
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
    public static final String DEFAULT_AC;
    public final String ac;
    public final List polygonList;
    private static final long serialVersionUID;

    static {
        DJIACBorderLineModel.ADAPTER = new ProtoAdapter_DJIACBorderLineModel();
    }

    public DJIACBorderLineModel(String s, List list0) {
    }

    public DJIACBorderLineModel(String s, List list0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

