package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class AccurateShootPhotoCameraStateInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer AF_position;
        public Integer focal_distance;

        public Builder L(Integer integer0) {
        }

        public Builder M(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egv();
        }

        public AccurateShootPhotoCameraStateInformation egv() {
        }
    }

    static final class ProtoAdapter_AccurateShootPhotoCameraStateInformation extends ProtoAdapter {
        public AccurateShootPhotoCameraStateInformation Illllllllll(ProtoReader protoReader0) throws IOException {
            Builder accurateShootPhotoCameraStateInformation$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return accurateShootPhotoCameraStateInformation$Builder0.egv();
                }
                case 1: {
                    accurateShootPhotoCameraStateInformation$Builder0.L(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    accurateShootPhotoCameraStateInformation$Builder0.M(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    accurateShootPhotoCameraStateInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public AccurateShootPhotoCameraStateInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illllllllll(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AccurateShootPhotoCameraStateInformation)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AccurateShootPhotoCameraStateInformation)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public final Integer AF_position;
    public static final Integer DEFAULT_AF_POSITION;
    public static final Integer DEFAULT_FOCAL_DISTANCE;
    public final Integer focal_distance;
    private static final long serialVersionUID;

    static {
        AccurateShootPhotoCameraStateInformation.ADAPTER = new ProtoAdapter_AccurateShootPhotoCameraStateInformation();
        Integer integer0 = (int)0;
        AccurateShootPhotoCameraStateInformation.DEFAULT_FOCAL_DISTANCE = integer0;
        AccurateShootPhotoCameraStateInformation.DEFAULT_AF_POSITION = integer0;
    }

    public AccurateShootPhotoCameraStateInformation(Integer integer0, Integer integer1) {
        this(integer0, integer1, ByteString.EMPTY);
    }

    public AccurateShootPhotoCameraStateInformation(Integer integer0, Integer integer1, ByteString byteString0) {
        super(AccurateShootPhotoCameraStateInformation.ADAPTER, byteString0);
        this.focal_distance = integer0;
        this.AF_position = integer1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof AccurateShootPhotoCameraStateInformation) ? false : (this.unknownFields().equals(((AccurateShootPhotoCameraStateInformation)object0).unknownFields())) && (Internal.equals(this.focal_distance, ((AccurateShootPhotoCameraStateInformation)object0).focal_distance)) && (Internal.equals(this.AF_position, ((AccurateShootPhotoCameraStateInformation)object0).AF_position));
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

