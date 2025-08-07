package com.dji.service.areacode.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class DJIACCityModel extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String ac;
        public Integer lat;
        public Integer lng;

        public Builder Uuuuuuuuuuu(Integer integer0) {
            this.lng = integer0;
            return this;
        }

        public Builder Uuuuuuuuuuuu(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public DJIACCityModel cch() {
            String s = this.ac;
            if(s != null) {
                Integer integer0 = this.lat;
                if(integer0 != null) {
                    Integer integer1 = this.lng;
                    if(integer1 != null) {
                        return new DJIACCityModel(s, integer0, integer1, super.cFk());
                    }
                }
            }
            throw Internal.Wwwww(new Object[]{this.ac, "ac", this.lat, "lat", this.lng, "lng"});
        }

        public Builder pg(String s) {
        }
    }

    static final class ProtoAdapter_DJIACCityModel extends ProtoAdapter {
        public DJIACCityModel Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public DJIACCityModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACCityModel dJIACCityModel0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIACCityModel dJIACCityModel0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, DJIACCityModel dJIACCityModel0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((DJIACCityModel)object0));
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
    public static final Integer DEFAULT_LAT;
    public static final Integer DEFAULT_LNG;
    public final String ac;
    public final Integer lat;
    public final Integer lng;
    private static final long serialVersionUID;

    static {
    }

    public DJIACCityModel(String s, Integer integer0, Integer integer1) {
    }

    public DJIACCityModel(String s, Integer integer0, Integer integer1, ByteString byteString0) {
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

