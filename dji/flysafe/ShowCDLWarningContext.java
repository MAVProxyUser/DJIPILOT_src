package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class ShowCDLWarningContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List areas;
        public Integer countdown;
        public Double limitHeight;
        public CDLWarningEventType type;

        public Builder Ccccccccccc(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CDLWarningEventType cDLWarningEventType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowCDLWarningContext cSt() {
            return new ShowCDLWarningContext(this.type, this.areas, this.limitHeight, this.countdown, super.cFk());
        }

        public Builder eY(List list0) {
        }
    }

    static final class ProtoAdapter_ShowCDLWarningContext extends ProtoAdapter {
        ProtoAdapter_ShowCDLWarningContext() {
            super(FieldEncoding.LENGTH_DELIMITED, ShowCDLWarningContext.class);
        }

        public ShowCDLWarningContext Kkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public ShowCDLWarningContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowCDLWarningContext showCDLWarningContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowCDLWarningContext showCDLWarningContext0) {
            int v = 0;
            int v1 = (showCDLWarningContext0.type == null ? 0 : CDLWarningEventType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, showCDLWarningContext0.type)) + LimitArea.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(2, showCDLWarningContext0.areas);
            int v2 = showCDLWarningContext0.limitHeight == null ? 0 : ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwww(3, showCDLWarningContext0.limitHeight);
            if(showCDLWarningContext0.countdown != null) {
                v = ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(4, showCDLWarningContext0.countdown);
            }
            return v1 + v2 + v + showCDLWarningContext0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowCDLWarningContext showCDLWarningContext0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShowCDLWarningContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShowCDLWarningContext)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_COUNTDOWN;
    public static final Double DEFAULT_LIMITHEIGHT;
    public static final CDLWarningEventType DEFAULT_TYPE;
    public final List areas;
    public final Integer countdown;
    public final Double limitHeight;
    private static final long serialVersionUID;
    public final CDLWarningEventType type;

    static {
    }

    public ShowCDLWarningContext(CDLWarningEventType cDLWarningEventType0, List list0, Double double0, Integer integer0) {
        this(cDLWarningEventType0, list0, double0, integer0, ByteString.EMPTY);
    }

    public ShowCDLWarningContext(CDLWarningEventType cDLWarningEventType0, List list0, Double double0, Integer integer0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = 0;
            int v2 = ((this.unknownFields().hashCode() * 37 + (this.type == null ? 0 : this.type.hashCode())) * 37 + this.areas.hashCode()) * 37;
            int v3 = this.limitHeight == null ? 0 : this.limitHeight.hashCode();
            Integer integer0 = this.countdown;
            if(integer0 != null) {
                v1 = integer0.hashCode();
            }
            v = (v2 + v3) * 37 + v1;
            this.hashCode = v;
        }
        return v;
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

