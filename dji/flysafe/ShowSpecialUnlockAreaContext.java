package dji.flysafe;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class ShowSpecialUnlockAreaContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public LocationCoordinate circle_center;
        public Integer circle_radius;
        public Integer end_date;
        public Boolean is_special_unlock_valid;
        public List polygon_points;
        public Integer start_date;
        public SpecialUnlockType unlock_type;

        public Builder() {
            this.polygon_points = Internal.cFx();
        }

        public Builder Cccccccc(Integer integer0) {
        }

        public Builder Ccccccccc(Integer integer0) {
        }

        public Builder Cccccccccc(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialUnlockType specialUnlockType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ShowSpecialUnlockAreaContext cSv() {
        }

        public Builder eZ(List list0) {
        }

        public Builder ea(Boolean boolean0) {
            this.is_special_unlock_valid = boolean0;
            return this;
        }
    }

    static final class ProtoAdapter_ShowSpecialUnlockAreaContext extends ProtoAdapter {
        public ShowSpecialUnlockAreaContext Kkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
            Builder showSpecialUnlockAreaContext$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 2: {
                        showSpecialUnlockAreaContext$Builder0.ea(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 3: {
                        goto label_10;
                    }
                    case 4: {
                        showSpecialUnlockAreaContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate)LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 5: {
                        showSpecialUnlockAreaContext$Builder0.Cccccccccc(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 6: {
                        showSpecialUnlockAreaContext$Builder0.polygon_points.add(LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                        goto label_2;
                    }
                    case 7: {
                        showSpecialUnlockAreaContext$Builder0.Ccccccccc(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 8: {
                        goto label_24;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                showSpecialUnlockAreaContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
                try {
                label_10:
                    showSpecialUnlockAreaContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SpecialUnlockType)SpecialUnlockType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                    showSpecialUnlockAreaContext$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                }
                goto label_2;
            label_24:
                showSpecialUnlockAreaContext$Builder0.Cccccccc(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
            }
            protoReader0.Mmmmm(v);
            return showSpecialUnlockAreaContext$Builder0.cSv();
        }

        public ShowSpecialUnlockAreaContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowSpecialUnlockAreaContext showSpecialUnlockAreaContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowSpecialUnlockAreaContext showSpecialUnlockAreaContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ShowSpecialUnlockAreaContext showSpecialUnlockAreaContext0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShowSpecialUnlockAreaContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_CIRCLE_RADIUS;
    public static final Integer DEFAULT_END_DATE;
    public static final Boolean DEFAULT_IS_SPECIAL_UNLOCK_VALID;
    public static final Integer DEFAULT_START_DATE;
    public static final SpecialUnlockType DEFAULT_UNLOCK_TYPE;
    public final LocationCoordinate circle_center;
    public final Integer circle_radius;
    public final Integer end_date;
    public final Boolean is_special_unlock_valid;
    public final List polygon_points;
    private static final long serialVersionUID;
    public final Integer start_date;
    public final SpecialUnlockType unlock_type;

    static {
    }

    public ShowSpecialUnlockAreaContext(Boolean boolean0, SpecialUnlockType specialUnlockType0, LocationCoordinate locationCoordinate0, Integer integer0, List list0, Integer integer1, Integer integer2) {
        this(boolean0, specialUnlockType0, locationCoordinate0, integer0, list0, integer1, integer2, ByteString.EMPTY);
    }

    public ShowSpecialUnlockAreaContext(Boolean boolean0, SpecialUnlockType specialUnlockType0, LocationCoordinate locationCoordinate0, Integer integer0, List list0, Integer integer1, Integer integer2, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ShowSpecialUnlockAreaContext) ? false : (this.unknownFields().equals(((ShowSpecialUnlockAreaContext)object0).unknownFields())) && (Internal.equals(this.is_special_unlock_valid, ((ShowSpecialUnlockAreaContext)object0).is_special_unlock_valid)) && (Internal.equals(this.unlock_type, ((ShowSpecialUnlockAreaContext)object0).unlock_type)) && (Internal.equals(this.circle_center, ((ShowSpecialUnlockAreaContext)object0).circle_center)) && (Internal.equals(this.circle_radius, ((ShowSpecialUnlockAreaContext)object0).circle_radius)) && (this.polygon_points.equals(((ShowSpecialUnlockAreaContext)object0).polygon_points)) && (Internal.equals(this.start_date, ((ShowSpecialUnlockAreaContext)object0).start_date)) && (Internal.equals(this.end_date, ((ShowSpecialUnlockAreaContext)object0).end_date));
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

