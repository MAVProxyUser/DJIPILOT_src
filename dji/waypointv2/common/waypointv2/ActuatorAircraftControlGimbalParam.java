package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorAircraftControlGimbalParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float gimbal_pitch;

        public Builder Mmmmmmmmmm(Float float0) {
            this.gimbal_pitch = float0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorAircraftControlGimbalParam egE() {
        }
    }

    static final class ProtoAdapter_ActuatorAircraftControlGimbalParam extends ProtoAdapter {
        public ActuatorAircraftControlGimbalParam Il(ProtoReader protoReader0) throws IOException {
            Builder actuatorAircraftControlGimbalParam$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return actuatorAircraftControlGimbalParam$Builder0.egE();
                }
                case 1: {
                    actuatorAircraftControlGimbalParam$Builder0.Mmmmmmmmmm(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    actuatorAircraftControlGimbalParam$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public ActuatorAircraftControlGimbalParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0) {
            Builder actuatorAircraftControlGimbalParam$Builder0 = actuatorAircraftControlGimbalParam0.newBuilder();
            actuatorAircraftControlGimbalParam$Builder0.cFj();
            return actuatorAircraftControlGimbalParam$Builder0.egE();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0) {
            return actuatorAircraftControlGimbalParam0.gimbal_pitch == null ? actuatorAircraftControlGimbalParam0.unknownFields().size() : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(1, actuatorAircraftControlGimbalParam0.gimbal_pitch) + actuatorAircraftControlGimbalParam0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorAircraftControlGimbalParam actuatorAircraftControlGimbalParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorAircraftControlGimbalParam)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorAircraftControlGimbalParam)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Float DEFAULT_GIMBAL_PITCH;
    public final Float gimbal_pitch;
    private static final long serialVersionUID;

    static {
        ActuatorAircraftControlGimbalParam.ADAPTER = new ProtoAdapter_ActuatorAircraftControlGimbalParam();
        ActuatorAircraftControlGimbalParam.DEFAULT_GIMBAL_PITCH = (float)0.0f;
    }

    public ActuatorAircraftControlGimbalParam(Float float0) {
    }

    public ActuatorAircraftControlGimbalParam(Float float0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ActuatorAircraftControlGimbalParam) ? false : (this.unknownFields().equals(((ActuatorAircraftControlGimbalParam)object0).unknownFields())) && (Internal.equals(this.gimbal_pitch, ((ActuatorAircraftControlGimbalParam)object0).gimbal_pitch));
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.unknownFields().hashCode() * 37 + (this.gimbal_pitch == null ? 0 : this.gimbal_pitch.hashCode());
            this.hashCode = v;
        }
        return v;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.gimbal_pitch != null) {
            stringBuilder0.append(", gimbal_pitch=");
            stringBuilder0.append(this.gimbal_pitch);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ActuatorAircraftControlGimbalParam{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

