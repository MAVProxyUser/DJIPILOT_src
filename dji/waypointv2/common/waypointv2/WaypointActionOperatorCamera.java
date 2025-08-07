package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorCamera extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public CameraActionType action_type;
        public ActuatorCameraCustomNameParam custom_name_param;
        public ActuatorCameraFocusParam focus_param;
        public ActuatorCameraShootPhotoParam shootphoto_param;
        public ActuatorCameraStartRecordVideoParam start_record_video_param;
        public ActuatorCameraStopRecordVideoParam stop_record_video_param;
        public ActuatorCameraZoomLengthParam zoom_length_param;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraFocusParam actuatorCameraFocusParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraActionType cameraActionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionOperatorCamera eha() {
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorCamera extends ProtoAdapter {
        public WaypointActionOperatorCamera OO0000000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionOperatorCamera Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorCamera waypointActionOperatorCamera0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorCamera waypointActionOperatorCamera0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.OO0000000(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorCamera waypointActionOperatorCamera0) throws IOException {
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
    public static final CameraActionType DEFAULT_ACTION_TYPE;
    public final CameraActionType action_type;
    public final ActuatorCameraCustomNameParam custom_name_param;
    public final ActuatorCameraFocusParam focus_param;
    private static final long serialVersionUID;
    public final ActuatorCameraShootPhotoParam shootphoto_param;
    public final ActuatorCameraStartRecordVideoParam start_record_video_param;
    public final ActuatorCameraStopRecordVideoParam stop_record_video_param;
    public final ActuatorCameraZoomLengthParam zoom_length_param;

    static {
    }

    public WaypointActionOperatorCamera(CameraActionType cameraActionType0, ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0, ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0, ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0, ActuatorCameraFocusParam actuatorCameraFocusParam0, ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0, ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0) {
        this(cameraActionType0, actuatorCameraShootPhotoParam0, actuatorCameraStartRecordVideoParam0, actuatorCameraStopRecordVideoParam0, actuatorCameraFocusParam0, actuatorCameraZoomLengthParam0, actuatorCameraCustomNameParam0, ByteString.EMPTY);
    }

    public WaypointActionOperatorCamera(CameraActionType cameraActionType0, ActuatorCameraShootPhotoParam actuatorCameraShootPhotoParam0, ActuatorCameraStartRecordVideoParam actuatorCameraStartRecordVideoParam0, ActuatorCameraStopRecordVideoParam actuatorCameraStopRecordVideoParam0, ActuatorCameraFocusParam actuatorCameraFocusParam0, ActuatorCameraZoomLengthParam actuatorCameraZoomLengthParam0, ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.action_type == null ? 0 : this.action_type.hashCode();
            int v4 = this.shootphoto_param == null ? 0 : this.shootphoto_param.hashCode();
            int v5 = this.start_record_video_param == null ? 0 : this.start_record_video_param.hashCode();
            int v6 = this.stop_record_video_param == null ? 0 : this.stop_record_video_param.hashCode();
            int v7 = this.focus_param == null ? 0 : this.focus_param.hashCode();
            int v8 = this.zoom_length_param == null ? 0 : this.zoom_length_param.hashCode();
            ActuatorCameraCustomNameParam actuatorCameraCustomNameParam0 = this.custom_name_param;
            if(actuatorCameraCustomNameParam0 != null) {
                v2 = actuatorCameraCustomNameParam0.hashCode();
            }
            v = ((((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v7) * 37 + v8) * 37 + v2;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.action_type != null) {
            stringBuilder0.append(", action_type=");
            stringBuilder0.append(this.action_type);
        }
        if(this.shootphoto_param != null) {
            stringBuilder0.append(", shootphoto_param=");
            stringBuilder0.append(this.shootphoto_param);
        }
        if(this.start_record_video_param != null) {
            stringBuilder0.append(", start_record_video_param=");
            stringBuilder0.append(this.start_record_video_param);
        }
        if(this.stop_record_video_param != null) {
            stringBuilder0.append(", stop_record_video_param=");
            stringBuilder0.append(this.stop_record_video_param);
        }
        if(this.focus_param != null) {
            stringBuilder0.append(", focus_param=");
            stringBuilder0.append(this.focus_param);
        }
        if(this.zoom_length_param != null) {
            stringBuilder0.append(", zoom_length_param=");
            stringBuilder0.append(this.zoom_length_param);
        }
        if(this.custom_name_param != null) {
            stringBuilder0.append(", custom_name_param=");
            stringBuilder0.append(this.custom_name_param);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointActionOperatorCamera{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

