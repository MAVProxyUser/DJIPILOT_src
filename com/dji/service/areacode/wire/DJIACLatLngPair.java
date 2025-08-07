package com.dji.service.areacode.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class DJIACLatLngPair extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer lat;
        public Integer lng;

        public Builder Uuuuuuuuu(Integer integer0) {
            this.lng = integer0;
            return this;
        }

        public Builder Uuuuuuuuuu(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DJIACLatLngPair cci() {
        }
    }

    static final class ProtoAdapter_DJIACLatLngPair extends ProtoAdapter {
        public DJIACLatLngPair Wwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DJIACLatLngPair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACLatLngPair dJIACLatLngPair0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACLatLngPair dJIACLatLngPair0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DJIACLatLngPair dJIACLatLngPair0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIACLatLngPair)object0));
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

    public DJIACLatLngPair(Integer integer0, Integer integer1) {
    }

    public DJIACLatLngPair(Integer integer0, Integer integer1, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof DJIACLatLngPair) ? false : (this.unknownFields().equals(((DJIACLatLngPair)object0).unknownFields())) && (this.lat.equals(((DJIACLatLngPair)object0).lat)) && (this.lng.equals(((DJIACLatLngPair)object0).lng));
    }

    @Override
    public int hashCode() {
    }

    public Builder newBuilder() {
        Builder dJIACLatLngPair$Builder0 = new Builder();
        dJIACLatLngPair$Builder0.lat = this.lat;
        dJIACLatLngPair$Builder0.lng = this.lng;
        dJIACLatLngPair$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return dJIACLatLngPair$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(", lat=");
        stringBuilder0.append(this.lat);
        stringBuilder0.append(", lng=");
        stringBuilder0.append(this.lng);
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "DJIACLatLngPair{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

