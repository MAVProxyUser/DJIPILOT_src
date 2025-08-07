package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraStartRecordVideoParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer retry_times;

        public Builder ae(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorCameraStartRecordVideoParam egK() {
        }
    }

    static final class ProtoAdapter_ActuatorCameraStartRecordVideoParam extends ProtoAdapter {
        ProtoAdapter_ActuatorCameraStartRecordVideoParam() {
            super(FieldEncoding.LENGTH_DELIMITED, ActuatorCameraStartRecordVideoParam.class);
        }

        public ActuatorCameraStartRecordVideoParam IIllll(ProtoReader protoReader0) throws IOException {
            Builder actuatorCameraStartRecordVideoParam$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return actuatorCameraStartRecordVideoParam$Builder0.egK();
                }
                case 1: {
                    actuatorCameraStartRecordVideoParam$Builder0.ae(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    actuatorCameraStartRecordVideoParam$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public ActuatorCameraStartRecordVideoParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0) {
            Builder actuatorCameraStartRecordVideoParam$Builder0 = actuatorCameraStartRecordVideoParam0.newBuilder();
            actuatorCameraStartRecordVideoParam$Builder0.cFj();
            return actuatorCameraStartRecordVideoParam$Builder0.egK();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorCameraStartRecordVideoParam)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_RETRY_TIMES;
    public final Integer retry_times;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorCameraStartRecordVideoParam(Integer integer0) {
    }

    public ActuatorCameraStartRecordVideoParam(Integer integer0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.unknownFields().hashCode() * 37 + (this.retry_times == null ? 0 : this.retry_times.hashCode());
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

