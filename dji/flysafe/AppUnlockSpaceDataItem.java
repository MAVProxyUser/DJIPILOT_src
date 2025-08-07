package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AppUnlockSpaceDataItem extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String MCSN;
        public String account;
        public String areaID;
        public String beginDataStr;
        public Integer beginTime;
        public String city;
        public String country;
        public String dataSourceType;
        public Boolean disable;
        public String endDateStr;
        public Integer endTime;
        public Integer itemID;
        public String location;
        public String osType;
        public String places;
        public String signature;
        public String statusStr;
        public String timezone;
        public String type;

        public Builder Xxxxxx(Integer integer0) {
            this.endTime = integer0;
            return this;
        }

        public Builder Xxxxxxx(Integer integer0) {
        }

        public Builder Xxxxxxxx(Integer integer0) {
            this.itemID = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AppUnlockSpaceDataItem cSf() {
        }

        public Builder dU(Boolean boolean0) {
        }

        public Builder tK(String s) {
        }

        public Builder tL(String s) {
            this.dataSourceType = s;
            return this;
        }

        public Builder tM(String s) {
            this.areaID = s;
            return this;
        }

        public Builder tN(String s) {
        }

        public Builder tO(String s) {
        }

        public Builder tP(String s) {
        }

        public Builder tQ(String s) {
            this.timezone = s;
            return this;
        }

        public Builder tR(String s) {
        }

        public Builder tS(String s) {
        }

        public Builder tT(String s) {
        }

        public Builder tU(String s) {
        }

        public Builder tV(String s) {
            this.beginDataStr = s;
            return this;
        }

        public Builder tW(String s) {
        }

        public Builder tX(String s) {
        }

        public Builder tY(String s) {
        }
    }

    static final class ProtoAdapter_AppUnlockSpaceDataItem extends ProtoAdapter {
        public AppUnlockSpaceDataItem Wwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public AppUnlockSpaceDataItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpaceDataItem appUnlockSpaceDataItem0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUnlockSpaceDataItem appUnlockSpaceDataItem0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AppUnlockSpaceDataItem appUnlockSpaceDataItem0) throws IOException {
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
    public static final String DEFAULT_ACCOUNT;
    public static final String DEFAULT_AREAID;
    public static final String DEFAULT_BEGINDATASTR;
    public static final Integer DEFAULT_BEGINTIME;
    public static final String DEFAULT_CITY;
    public static final String DEFAULT_COUNTRY;
    public static final String DEFAULT_DATASOURCETYPE;
    public static final Boolean DEFAULT_DISABLE;
    public static final String DEFAULT_ENDDATESTR;
    public static final Integer DEFAULT_ENDTIME;
    public static final Integer DEFAULT_ITEMID;
    public static final String DEFAULT_LOCATION;
    public static final String DEFAULT_MCSN;
    public static final String DEFAULT_OSTYPE;
    public static final String DEFAULT_PLACES;
    public static final String DEFAULT_SIGNATURE;
    public static final String DEFAULT_STATUSSTR;
    public static final String DEFAULT_TIMEZONE;
    public static final String DEFAULT_TYPE;
    public final String MCSN;
    public final String account;
    public final String areaID;
    public final String beginDataStr;
    public final Integer beginTime;
    public final String city;
    public final String country;
    public final String dataSourceType;
    public final Boolean disable;
    public final String endDateStr;
    public final Integer endTime;
    public final Integer itemID;
    public final String location;
    public final String osType;
    public final String places;
    private static final long serialVersionUID;
    public final String signature;
    public final String statusStr;
    public final String timezone;
    public final String type;

    static {
    }

    public AppUnlockSpaceDataItem(Integer integer0, String s, Integer integer1, Integer integer2, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, Boolean boolean0, String s13, String s14) {
    }

    public AppUnlockSpaceDataItem(Integer integer0, String s, Integer integer1, Integer integer2, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, Boolean boolean0, String s13, String s14, ByteString byteString0) {
        super(AppUnlockSpaceDataItem.ADAPTER, byteString0);
        this.itemID = integer0;
        this.account = s;
        this.beginTime = integer1;
        this.endTime = integer2;
        this.dataSourceType = s1;
        this.areaID = s2;
        this.MCSN = s3;
        this.signature = s4;
        this.places = s5;
        this.timezone = s6;
        this.location = s7;
        this.country = s8;
        this.city = s9;
        this.type = s10;
        this.beginDataStr = s11;
        this.endDateStr = s12;
        this.disable = boolean0;
        this.statusStr = s13;
        this.osType = s14;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

