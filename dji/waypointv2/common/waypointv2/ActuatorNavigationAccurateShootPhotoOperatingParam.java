package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActuatorNavigationAccurateShootPhotoOperatingParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer action_id;
        public AccurateShootPhotoCameraStateInformation camera_infos;
        public AccurateShootPhotoDeviceInformation device_infos;
        public AccurateShootPhotoFileInformation file_infos;
        public AccurateShootPhotoGimbalStateInformation gimbal_infos;
        public Size image_size;
        public Integer retry_times;
        public AccurateShootPhotoTargetRect target_rect;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0) {
            this.file_infos = accurateShootPhotoFileInformation0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0) {
            this.gimbal_infos = accurateShootPhotoGimbalStateInformation0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0) {
            this.target_rect = accurateShootPhotoTargetRect0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
        }

        public Builder aj(Integer integer0) {
        }

        public Builder ak(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActuatorNavigationAccurateShootPhotoOperatingParam egO() {
        }
    }

    static final class ProtoAdapter_ActuatorNavigationAccurateShootPhotoOperatingParam extends ProtoAdapter {
        public ActuatorNavigationAccurateShootPhotoOperatingParam O0000000000(ProtoReader protoReader0) throws IOException {
        }

        public ActuatorNavigationAccurateShootPhotoOperatingParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((ActuatorNavigationAccurateShootPhotoOperatingParam)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ACTION_ID;
    public static final Integer DEFAULT_RETRY_TIMES;
    public final Integer action_id;
    public final AccurateShootPhotoCameraStateInformation camera_infos;
    public final AccurateShootPhotoDeviceInformation device_infos;
    public final AccurateShootPhotoFileInformation file_infos;
    public final AccurateShootPhotoGimbalStateInformation gimbal_infos;
    public final Size image_size;
    public final Integer retry_times;
    private static final long serialVersionUID;
    public final AccurateShootPhotoTargetRect target_rect;

    static {
        ActuatorNavigationAccurateShootPhotoOperatingParam.ADAPTER = new ProtoAdapter_ActuatorNavigationAccurateShootPhotoOperatingParam();
        Integer integer0 = (int)0;
        ActuatorNavigationAccurateShootPhotoOperatingParam.DEFAULT_ACTION_ID = integer0;
        ActuatorNavigationAccurateShootPhotoOperatingParam.DEFAULT_RETRY_TIMES = integer0;
    }

    public ActuatorNavigationAccurateShootPhotoOperatingParam(Integer integer0, Integer integer1, AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0, Size size0, AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0, AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0, AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0, AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0) {
        this(integer0, integer1, accurateShootPhotoTargetRect0, size0, accurateShootPhotoCameraStateInformation0, accurateShootPhotoGimbalStateInformation0, accurateShootPhotoDeviceInformation0, accurateShootPhotoFileInformation0, ByteString.EMPTY);
    }

    public ActuatorNavigationAccurateShootPhotoOperatingParam(Integer integer0, Integer integer1, AccurateShootPhotoTargetRect accurateShootPhotoTargetRect0, Size size0, AccurateShootPhotoCameraStateInformation accurateShootPhotoCameraStateInformation0, AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0, AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0, AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0, ByteString byteString0) {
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
        if(this.action_id != null) {
            stringBuilder0.append(", action_id=");
            stringBuilder0.append(this.action_id);
        }
        if(this.retry_times != null) {
            stringBuilder0.append(", retry_times=");
            stringBuilder0.append(this.retry_times);
        }
        if(this.target_rect != null) {
            stringBuilder0.append(", target_rect=");
            stringBuilder0.append(this.target_rect);
        }
        if(this.image_size != null) {
            stringBuilder0.append(", image_size=");
            stringBuilder0.append(this.image_size);
        }
        if(this.camera_infos != null) {
            stringBuilder0.append(", camera_infos=");
            stringBuilder0.append(this.camera_infos);
        }
        if(this.gimbal_infos != null) {
            stringBuilder0.append(", gimbal_infos=");
            stringBuilder0.append(this.gimbal_infos);
        }
        if(this.device_infos != null) {
            stringBuilder0.append(", device_infos=");
            stringBuilder0.append(this.device_infos);
        }
        if(this.file_infos != null) {
            stringBuilder0.append(", file_infos=");
            stringBuilder0.append(this.file_infos);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "ActuatorNavigationAccurateShootPhotoOperatingParam{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

