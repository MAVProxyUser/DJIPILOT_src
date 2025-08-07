package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraCustomNameParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public CameraCustomNameCmdType cmd_type;
        public Integer data_size;
        public String name;
        public Integer retry_times;

        public Builder CA(String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCustomNameCmdType cameraCustomNameCmdType0) {
        }

        public Builder Z(Integer integer0) {
        }

        public Builder aa(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egH();
        }

        public ActuatorCameraCustomNameParam egH() {
            return new ActuatorCameraCustomNameParam(this.cmd_type, this.retry_times, this.data_size, this.name, super.cFk());
        }
    }

    static final class ProtoAdapter_ActuatorCameraCustomNameParam extends ProtoAdapter {
        public ActuatorCameraCustomNameParam IIlllllll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorCameraCustomNameParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) throws IOException {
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
    public static final CameraCustomNameCmdType DEFAULT_CMD_TYPE;
    public static final Integer DEFAULT_DATA_SIZE;
    public static final String DEFAULT_NAME;
    public static final Integer DEFAULT_RETRY_TIMES;
    public final CameraCustomNameCmdType cmd_type;
    public final Integer data_size;
    public final String name;
    public final Integer retry_times;
    private static final long serialVersionUID;

    static {
    }

    public ActuatorCameraCustomNameParam(CameraCustomNameCmdType cameraCustomNameCmdType0, Integer integer0, Integer integer1, String s) {
        this(cameraCustomNameCmdType0, integer0, integer1, s, ByteString.EMPTY);
    }

    public ActuatorCameraCustomNameParam(CameraCustomNameCmdType cameraCustomNameCmdType0, Integer integer0, Integer integer1, String s, ByteString byteString0) {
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

