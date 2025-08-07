package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraShootPhotoParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer retry_times;

        public Builder ad(Integer integer0) {
            this.retry_times = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorCameraShootPhotoParam egJ() {
        }
    }

    static final class ProtoAdapter_ActuatorCameraShootPhotoParam extends ProtoAdapter {
        public ActuatorCameraShootPhotoParam IIlllll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorCameraShootPhotoParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0) throws IOException {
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
    public static final Integer DEFAULT_RETRY_TIMES;
    public final Integer retry_times;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorCameraShootPhotoParam(Integer integer0) {
    }

    public ActuatorCameraShootPhotoParam(Integer integer0, ByteString byteString0) {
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

