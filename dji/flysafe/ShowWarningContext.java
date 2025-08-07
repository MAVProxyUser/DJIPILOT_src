package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class ShowWarningContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List areas;
        public Double limitHeight;
        public WarningEventType type;

        public Builder Wwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningEventType warningEventType0) {
            this.type = warningEventType0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowWarningContext cSx() {
        }

        public Builder fb(List list0) {
        }
    }

    static final class ProtoAdapter_ShowWarningContext extends ProtoAdapter {
        public ShowWarningContext Kkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public ShowWarningContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowWarningContext showWarningContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowWarningContext showWarningContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowWarningContext showWarningContext0) throws IOException {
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
    public static final Double DEFAULT_LIMITHEIGHT;
    public static final WarningEventType DEFAULT_TYPE;
    public final List areas;
    public final Double limitHeight;
    private static final long serialVersionUID;
    public final WarningEventType type;

    static {
    }

    public ShowWarningContext(WarningEventType warningEventType0, List list0, Double double0) {
    }

    public ShowWarningContext(WarningEventType warningEventType0, List list0, Double double0, ByteString byteString0) {
        super(ShowWarningContext.ADAPTER, byteString0);
        this.type = warningEventType0;
        this.areas = Internal.Wwwwwwwwwwwwwwwwwwwwwwwww("areas", list0);
        this.limitHeight = double0;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.type != null) {
            stringBuilder0.append(", type=");
            stringBuilder0.append(this.type);
        }
        if(!this.areas.isEmpty()) {
            stringBuilder0.append(", areas=");
            stringBuilder0.append(this.areas);
        }
        if(this.limitHeight != null) {
            stringBuilder0.append(", limitHeight=");
            stringBuilder0.append(this.limitHeight);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ShowWarningContext{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

