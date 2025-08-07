package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class SpeicalAreaTermsInfo extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String MCSN;
        public Integer areaID;
        public Integer beginTime;
        public Integer endTime;

        public Builder Ccccc(Integer integer0) {
            this.areaID = integer0;
            return this;
        }

        public Builder Cccccc(Integer integer0) {
        }

        public Builder Ccccccc(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public SpeicalAreaTermsInfo cSy() {
        }

        public Builder uH(String s) {
        }
    }

    static final class ProtoAdapter_SpeicalAreaTermsInfo extends ProtoAdapter {
        public SpeicalAreaTermsInfo Kkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public SpeicalAreaTermsInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeicalAreaTermsInfo speicalAreaTermsInfo0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkkkkkkkkkkkkkkk(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeicalAreaTermsInfo speicalAreaTermsInfo0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, SpeicalAreaTermsInfo speicalAreaTermsInfo0) throws IOException {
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
    public static final Integer DEFAULT_AREAID;
    public static final Integer DEFAULT_BEGINTIME;
    public static final Integer DEFAULT_ENDTIME;
    public static final String DEFAULT_MCSN;
    public final String MCSN;
    public final Integer areaID;
    public final Integer beginTime;
    public final Integer endTime;
    private static final long serialVersionUID;

    static {
    }

    public SpeicalAreaTermsInfo(Integer integer0, Integer integer1, Integer integer2, String s) {
        this(integer0, integer1, integer2, s, ByteString.EMPTY);
    }

    public SpeicalAreaTermsInfo(Integer integer0, Integer integer1, Integer integer2, String s, ByteString byteString0) {
        super(SpeicalAreaTermsInfo.ADAPTER, byteString0);
        this.beginTime = integer0;
        this.endTime = integer1;
        this.areaID = integer2;
        this.MCSN = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof SpeicalAreaTermsInfo) ? false : (this.unknownFields().equals(((SpeicalAreaTermsInfo)object0).unknownFields())) && (Internal.equals(this.beginTime, ((SpeicalAreaTermsInfo)object0).beginTime)) && (Internal.equals(this.endTime, ((SpeicalAreaTermsInfo)object0).endTime)) && (Internal.equals(this.areaID, ((SpeicalAreaTermsInfo)object0).areaID)) && (Internal.equals(this.MCSN, ((SpeicalAreaTermsInfo)object0).MCSN));
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

