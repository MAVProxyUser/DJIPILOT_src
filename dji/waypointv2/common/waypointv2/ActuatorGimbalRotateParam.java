package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorGimbalRotateParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer duration_time;
        public Float gimbal_pitch;
        public Float gimbal_roll;
        public Float gimbal_yaw;
        public Boolean is_absolute;
        public Boolean is_aircraft_heading_coordinate_system;
        public Boolean pitch_ignore;
        public Boolean roll_ignore;
        public Boolean yaw_ignore;

        public Builder Mmmm(Float float0) {
        }

        public Builder Mmmmm(Float float0) {
            this.gimbal_pitch = float0;
            return this;
        }

        public Builder Mmmmmm(Float float0) {
            this.gimbal_roll = float0;
            return this;
        }

        public Builder ai(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder eA(Boolean boolean0) {
        }

        public Builder eB(Boolean boolean0) {
        }

        public Builder eC(Boolean boolean0) {
            this.pitch_ignore = boolean0;
            return this;
        }

        public Builder eD(Boolean boolean0) {
        }

        public Builder eE(Boolean boolean0) {
        }

        public ActuatorGimbalRotateParam egN() {
        }
    }

    static final class ProtoAdapter_ActuatorGimbalRotateParam extends ProtoAdapter {
        public ActuatorGimbalRotateParam IIl(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorGimbalRotateParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorGimbalRotateParam actuatorGimbalRotateParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorGimbalRotateParam actuatorGimbalRotateParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorGimbalRotateParam actuatorGimbalRotateParam0) throws IOException {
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
    public static final Integer DEFAULT_DURATION_TIME;
    public static final Float DEFAULT_GIMBAL_PITCH;
    public static final Float DEFAULT_GIMBAL_ROLL;
    public static final Float DEFAULT_GIMBAL_YAW;
    public static final Boolean DEFAULT_IS_ABSOLUTE;
    public static final Boolean DEFAULT_IS_AIRCRAFT_HEADING_COORDINATE_SYSTEM;
    public static final Boolean DEFAULT_PITCH_IGNORE;
    public static final Boolean DEFAULT_ROLL_IGNORE;
    public static final Boolean DEFAULT_YAW_IGNORE;
    public final Integer duration_time;
    public final Float gimbal_pitch;
    public final Float gimbal_roll;
    public final Float gimbal_yaw;
    public final Boolean is_absolute;
    public final Boolean is_aircraft_heading_coordinate_system;
    public final Boolean pitch_ignore;
    public final Boolean roll_ignore;
    private static final long serialVersionUID;
    public final Boolean yaw_ignore;

    static {
    }

    public ActuatorGimbalRotateParam(Float float0, Float float1, Float float2, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, Boolean boolean4, Integer integer0) {
    }

    public ActuatorGimbalRotateParam(Float float0, Float float1, Float float2, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, Boolean boolean4, Integer integer0, ByteString byteString0) {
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.gimbal_roll != null) {
            stringBuilder0.append(", gimbal_roll=");
            stringBuilder0.append(this.gimbal_roll);
        }
        if(this.gimbal_pitch != null) {
            stringBuilder0.append(", gimbal_pitch=");
            stringBuilder0.append(this.gimbal_pitch);
        }
        if(this.gimbal_yaw != null) {
            stringBuilder0.append(", gimbal_yaw=");
            stringBuilder0.append(this.gimbal_yaw);
        }
        if(this.is_absolute != null) {
            stringBuilder0.append(", is_absolute=");
            stringBuilder0.append(this.is_absolute);
        }
        if(this.roll_ignore != null) {
            stringBuilder0.append(", roll_ignore=");
            stringBuilder0.append(this.roll_ignore);
        }
        if(this.pitch_ignore != null) {
            stringBuilder0.append(", pitch_ignore=");
            stringBuilder0.append(this.pitch_ignore);
        }
        if(this.yaw_ignore != null) {
            stringBuilder0.append(", yaw_ignore=");
            stringBuilder0.append(this.yaw_ignore);
        }
        if(this.is_aircraft_heading_coordinate_system != null) {
            stringBuilder0.append(", is_aircraft_heading_coordinate_system=");
            stringBuilder0.append(this.is_aircraft_heading_coordinate_system);
        }
        if(this.duration_time != null) {
            stringBuilder0.append(", duration_time=");
            stringBuilder0.append(this.duration_time);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ActuatorGimbalRotateParam{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

