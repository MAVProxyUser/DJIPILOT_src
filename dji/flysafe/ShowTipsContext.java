package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class ShowTipsContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List areas;
        public Double limitHeight;
        public TipsEventType type;

        public Builder() {
            this.areas = Internal.cFx();
        }

        public Builder Wwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TipsEventType tipsEventType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowTipsContext cSw() {
        }

        public Builder fa(List list0) {
        }
    }

    static final class ProtoAdapter_ShowTipsContext extends ProtoAdapter {
        public ShowTipsContext Kkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public ShowTipsContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowTipsContext showTipsContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowTipsContext showTipsContext0) {
            int v = 0;
            int v1 = (showTipsContext0.type == null ? 0 : TipsEventType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, showTipsContext0.type)) + LimitArea.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(2, showTipsContext0.areas);
            if(showTipsContext0.limitHeight != null) {
                v = ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwww(3, showTipsContext0.limitHeight);
            }
            return v1 + v + showTipsContext0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowTipsContext showTipsContext0) throws IOException {
            if(showTipsContext0.type != null) {
                TipsEventType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, showTipsContext0.type);
            }
            LimitArea.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, showTipsContext0.areas);
            if(showTipsContext0.limitHeight != null) {
                ProtoAdapter.iAw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, showTipsContext0.limitHeight);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(showTipsContext0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShowTipsContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Double DEFAULT_LIMITHEIGHT;
    public static final TipsEventType DEFAULT_TYPE;
    public final List areas;
    public final Double limitHeight;
    private static final long serialVersionUID;
    public final TipsEventType type;

    static {
        ShowTipsContext.ADAPTER = new ProtoAdapter_ShowTipsContext();
        ShowTipsContext.DEFAULT_TYPE = TipsEventType.TakeOffWithLimitHeightWithoutGPS;
        ShowTipsContext.DEFAULT_LIMITHEIGHT = (double)0.0;
    }

    public ShowTipsContext(TipsEventType tipsEventType0, List list0, Double double0) {
    }

    public ShowTipsContext(TipsEventType tipsEventType0, List list0, Double double0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ShowTipsContext) ? false : (this.unknownFields().equals(((ShowTipsContext)object0).unknownFields())) && (Internal.equals(this.type, ((ShowTipsContext)object0).type)) && (this.areas.equals(((ShowTipsContext)object0).areas)) && (Internal.equals(this.limitHeight, ((ShowTipsContext)object0).limitHeight));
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
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ShowTipsContext{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

