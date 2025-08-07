package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraStopRecordVideoParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer retry_times;

        public Builder af(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorCameraStopRecordVideoParam egL() {
        }
    }

    static final class ProtoAdapter_ActuatorCameraStopRecordVideoParam extends ProtoAdapter {
        public ActuatorCameraStopRecordVideoParam IIlll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorCameraStopRecordVideoParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0) {
            Builder actuatorCameraStopRecordVideoParam$Builder0 = actuatorCameraStopRecordVideoParam0.newBuilder();
            actuatorCameraStopRecordVideoParam$Builder0.cFj();
            return actuatorCameraStopRecordVideoParam$Builder0.egL();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((ActuatorCameraStopRecordVideoParam)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorCameraStopRecordVideoParam)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorCameraStopRecordVideoParam)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_RETRY_TIMES;
    public final Integer retry_times;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorCameraStopRecordVideoParam(Integer integer0) {
        this(integer0, ByteString.EMPTY);
    }

    public ActuatorCameraStopRecordVideoParam(Integer integer0, ByteString byteString0) {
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

