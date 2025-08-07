package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraZoomLengthParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer focal_distance;
        public Integer retry_times;

        public Builder ag(Integer integer0) {
        }

        public Builder ah(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egM();
        }

        public ActuatorCameraZoomLengthParam egM() {
            return new ActuatorCameraZoomLengthParam(this.focal_distance, this.retry_times, super.cFk());
        }
    }

    static final class ProtoAdapter_ActuatorCameraZoomLengthParam extends ProtoAdapter {
        public ActuatorCameraZoomLengthParam IIll(ProtoReader protoReader0) throws IOException {
            Builder actuatorCameraZoomLengthParam$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return actuatorCameraZoomLengthParam$Builder0.egM();
                }
                case 1: {
                    actuatorCameraZoomLengthParam$Builder0.ag(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    actuatorCameraZoomLengthParam$Builder0.ah(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    actuatorCameraZoomLengthParam$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public ActuatorCameraZoomLengthParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0) {
            Builder actuatorCameraZoomLengthParam$Builder0 = actuatorCameraZoomLengthParam0.newBuilder();
            actuatorCameraZoomLengthParam$Builder0.cFj();
            return actuatorCameraZoomLengthParam$Builder0.egM();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0) throws IOException {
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
    public static final Integer DEFAULT_FOCAL_DISTANCE;
    public static final Integer DEFAULT_RETRY_TIMES;
    public final Integer focal_distance;
    public final Integer retry_times;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorCameraZoomLengthParam(Integer integer0, Integer integer1) {
    }

    public ActuatorCameraZoomLengthParam(Integer integer0, Integer integer1, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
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

