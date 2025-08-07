package dji.common.mission.waypointv2.Action;

public class WaypointCameraActuatorParam {
    public static final class Builder {
        private CameraOperationType cameraOperationType;
        WaypointCameraCustomNameParam customNameParam;
        WaypointCameraFocusParam focusParam;
        private int retryTime;
        WaypointCameraZoomParam zoomParam;

        static CameraOperationType access$000(Builder waypointCameraActuatorParam$Builder0) {
        }

        static int access$100(Builder waypointCameraActuatorParam$Builder0) {
        }

        public WaypointCameraActuatorParam build() {
        }

        public Builder setCameraOperationType(CameraOperationType actionTypes$CameraOperationType0) {
        }

        public Builder setCustomNameParam(WaypointCameraCustomNameParam waypointCameraCustomNameParam0) {
        }

        public Builder setFocusParam(WaypointCameraFocusParam waypointCameraFocusParam0) {
        }

        public Builder setRetryTime(int v) {
        }

        public Builder setZoomParam(WaypointCameraZoomParam waypointCameraZoomParam0) {
        }
    }

    private final CameraOperationType cameraOperationType;
    private final WaypointCameraCustomNameParam customNameParam;
    private final WaypointCameraFocusParam focusParam;
    private final int retryTimes;
    private final WaypointCameraZoomParam zoomParam;

    public WaypointCameraActuatorParam(Builder waypointCameraActuatorParam$Builder0) {
        this.cameraOperationType = Builder.access$000(waypointCameraActuatorParam$Builder0);
        this.retryTimes = Builder.access$100(waypointCameraActuatorParam$Builder0);
        this.focusParam = waypointCameraActuatorParam$Builder0.focusParam;
        this.zoomParam = waypointCameraActuatorParam$Builder0.zoomParam;
        this.customNameParam = waypointCameraActuatorParam$Builder0.customNameParam;
    }

    public CameraOperationType getCameraOperationType() {
    }

    public WaypointCameraCustomNameParam getCustomNameParam() {
        return this.customNameParam;
    }

    public WaypointCameraFocusParam getFocusParam() {
    }

    public int getRetryTimes() {
    }

    public WaypointCameraZoomParam getZoomParam() {
    }
}

