package com.dji.service.areacode.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class DJIACCityListModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List CityList;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DJIACCityListModel ccg() {
        }

        public Builder dE(List list0) {
        }
    }

    static final class ProtoAdapter_DJIACCityListModel extends ProtoAdapter {
        public DJIACCityListModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DJIACCityListModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACCityListModel dJIACCityListModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACCityListModel dJIACCityListModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DJIACCityListModel dJIACCityListModel0) throws IOException {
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
    public final List CityList;
    private static final long serialVersionUID;

    static {
        DJIACCityListModel.ADAPTER = new ProtoAdapter_DJIACCityListModel();
    }

    public DJIACCityListModel(List list0) {
    }

    public DJIACCityListModel(List list0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.unknownFields().hashCode() * 37 + this.CityList.hashCode();
            this.hashCode = v;
        }
        return v;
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

