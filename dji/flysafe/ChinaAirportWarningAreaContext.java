package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ChinaAirportWarningAreaContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean isInChinaAirportWarningArea;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ChinaAirportWarningAreaContext cSm() {
        }

        public Builder dV(Boolean boolean0) {
            this.isInChinaAirportWarningArea = boolean0;
            return this;
        }
    }

    static final class ProtoAdapter_ChinaAirportWarningAreaContext extends ProtoAdapter {
        public ChinaAirportWarningAreaContext Wwww(ProtoReader protoReader0) throws IOException {
        }

        public ChinaAirportWarningAreaContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChinaAirportWarningAreaContext chinaAirportWarningAreaContext0) {
            Builder chinaAirportWarningAreaContext$Builder0 = chinaAirportWarningAreaContext0.newBuilder();
            chinaAirportWarningAreaContext$Builder0.cFj();
            return chinaAirportWarningAreaContext$Builder0.cSm();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Wwww(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChinaAirportWarningAreaContext chinaAirportWarningAreaContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ChinaAirportWarningAreaContext chinaAirportWarningAreaContext0) throws IOException {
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
    public static final Boolean DEFAULT_ISINCHINAAIRPORTWARNINGAREA;
    public final Boolean isInChinaAirportWarningArea;
    private static final long serialVersionUID;

    static {
        ChinaAirportWarningAreaContext.ADAPTER = new ProtoAdapter_ChinaAirportWarningAreaContext();
        ChinaAirportWarningAreaContext.DEFAULT_ISINCHINAAIRPORTWARNINGAREA = Boolean.valueOf(false);
    }

    public ChinaAirportWarningAreaContext(Boolean boolean0) {
        this(boolean0, ByteString.EMPTY);
    }

    public ChinaAirportWarningAreaContext(Boolean boolean0, ByteString byteString0) {
        super(ChinaAirportWarningAreaContext.ADAPTER, byteString0);
        this.isInChinaAirportWarningArea = boolean0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.unknownFields().hashCode() * 37 + (this.isInChinaAirportWarningArea == null ? 0 : this.isInChinaAirportWarningArea.hashCode());
            this.hashCode = v;
        }
        return v;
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

