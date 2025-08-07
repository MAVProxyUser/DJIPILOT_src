package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorCameraFocusParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer focus_dealy_time;
        public Integer retry_times;
        public Float x_position;
        public Float y_position;

        public Builder Mmmmmmm(Float float0) {
        }

        public Builder Mmmmmmmm(Float float0) {
        }

        public Builder ab(Integer integer0) {
        }

        public Builder ac(Integer integer0) {
            this.focus_dealy_time = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorCameraFocusParam egI() {
            return new ActuatorCameraFocusParam(this.x_position, this.y_position, this.retry_times, this.focus_dealy_time, super.cFk());
        }
    }

    static final class ProtoAdapter_ActuatorCameraFocusParam extends ProtoAdapter {
        public ActuatorCameraFocusParam IIllllll(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorCameraFocusParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraFocusParam actuatorCameraFocusParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraFocusParam actuatorCameraFocusParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorCameraFocusParam actuatorCameraFocusParam0) throws IOException {
            if(actuatorCameraFocusParam0.x_position != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, actuatorCameraFocusParam0.x_position);
            }
            if(actuatorCameraFocusParam0.y_position != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, actuatorCameraFocusParam0.y_position);
            }
            if(actuatorCameraFocusParam0.retry_times != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, actuatorCameraFocusParam0.retry_times);
            }
            if(actuatorCameraFocusParam0.focus_dealy_time != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, actuatorCameraFocusParam0.focus_dealy_time);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(actuatorCameraFocusParam0.unknownFields());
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
    public static final Integer DEFAULT_FOCUS_DEALY_TIME;
    public static final Integer DEFAULT_RETRY_TIMES;
    public static final Float DEFAULT_X_POSITION;
    public static final Float DEFAULT_Y_POSITION;
    public final Integer focus_dealy_time;
    public final Integer retry_times;
    private static final long serialVersionUID;
    public final Float x_position;
    public final Float y_position;

    static {
    }

    public ActuatorCameraFocusParam(Float float0, Float float1, Integer integer0, Integer integer1) {
        this(float0, float1, integer0, integer1, ByteString.EMPTY);
    }

    public ActuatorCameraFocusParam(Float float0, Float float1, Integer integer0, Integer integer1, ByteString byteString0) {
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

