package dji.common.mission.waypointv2.Action;

public class NavigationAccurateShootPhotoOperationParam {
    public static class AccurateShootPhotoCameraStateInfo {
        public static final class Builder {
            private int AFPosition;
            private int focalDistance;

            public Builder AFPosition(int v) {
            }

            static int access$1500(Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo$Builder0) {
            }

            static int access$1600(Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo$Builder0) {
            }

            public AccurateShootPhotoCameraStateInfo build() {
            }

            public Builder focalDistance(int v) {
                this.focalDistance = v;
                return this;
            }
        }

        private int AFPosition;
        private int focalDistance;

        private AccurateShootPhotoCameraStateInfo(Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo$Builder0) {
        }

        AccurateShootPhotoCameraStateInfo(Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
        }

        public int getAFPosition() {
            return this.AFPosition;
        }

        public int getFocalDistance() {
        }
    }

    public static class AccurateShootPhotoDeviceInfo {
        public static final class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder {
            private int cameraType;
            private int gimbalPort;

            static int access$2200(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo$Builder0) {
            }

            static int access$2300(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo$Builder0) {
            }

            public AccurateShootPhotoDeviceInfo build() {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder cameraType(int v) {
                this.cameraType = v;
                return this;
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder gimbalPort(int v) {
            }
        }

        private int cameraType;
        private int gimbalPort;

        private AccurateShootPhotoDeviceInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo$Builder0) {
        }

        AccurateShootPhotoDeviceInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
            this(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo$Builder0);
        }

        public int getCameraType() {
        }

        public int getGimbalPort() {
        }
    }

    public static class AccurateShootPhotoFileInfo {
        public static final class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder {
            private String fileMd5;
            private String fileName;
            private int fileNameLength;
            private int fileSize;

            static int access$2500(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0) {
            }

            static int access$2600(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0) {
            }

            static String access$2700(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0) {
            }

            static String access$2800(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0) {
            }

            public AccurateShootPhotoFileInfo build() {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder fileMd5(String s) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder fileName(String s) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder fileNameLength(int v) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder fileSize(int v) {
            }
        }

        private String fileMd5;
        private String fileName;
        private int fileNameLength;
        private int fileSize;

        private AccurateShootPhotoFileInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0) {
        }

        AccurateShootPhotoFileInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
            this(navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo$Builder0);
        }

        public String getFileMd5() {
            return this.fileMd5;
        }

        public String getFileName() {
        }

        public int getFileNameLength() {
        }

        public int getFileSize() {
        }
    }

    public static class AccurateShootPhotoGimbalStateInfo {
        public static final class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder {
            private float pitch;
            private float roll;
            private float yaw;

            static float access$1800(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0) {
                return navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0.pitch;
            }

            static float access$1900(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0) {
            }

            static float access$2000(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0) {
            }

            public AccurateShootPhotoGimbalStateInfo build() {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder pitch(float f) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder roll(float f) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder yaw(float f) {
            }
        }

        private float pitch;
        private float roll;
        private float yaw;

        private AccurateShootPhotoGimbalStateInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0) {
        }

        AccurateShootPhotoGimbalStateInfo(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
        }

        public float getPitch() {
        }

        public float getRoll() {
        }

        public float getYaw() {
            return this.yaw;
        }
    }

    public static class AccurateShootPhotoTargetRect {
        public static final class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder {
            private float angle;
            private float height;
            private float positionX;
            private float positionY;
            private float width;

            static float access$1000(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
            }

            static float access$1100(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
            }

            static float access$1200(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
            }

            static float access$1300(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
            }

            static float access$900(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder angle(float f) {
            }

            public AccurateShootPhotoTargetRect build() {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder height(float f) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder positionX(float f) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder positionY(float f) {
            }

            public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder width(float f) {
            }
        }

        private float angle;
        private float height;
        private float positionX;
        private float positionY;
        private float width;

        private AccurateShootPhotoTargetRect(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0) {
        }

        AccurateShootPhotoTargetRect(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
        }

        public float getAngle() {
        }

        public float getHeight() {
        }

        public float getPositionX() {
        }

        public float getPositionY() {
        }

        public float getWidth() {
        }
    }

    public static final class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder {
        private int actionID;
        private AccurateShootPhotoCameraStateInfo cameraStateInfo;
        private AccurateShootPhotoDeviceInfo deviceInfo;
        private AccurateShootPhotoFileInfo fileInfo;
        private AccurateShootPhotoGimbalStateInfo gimbalStateInfo;
        private float imageHeight;
        private float imageWidth;
        private int retryTimes;
        private AccurateShootPhotoTargetRect targetRect;

        static int access$000(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
            return navigationAccurateShootPhotoOperationParam$Builder0.actionID;
        }

        static int access$100(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static float access$200(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static float access$300(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static AccurateShootPhotoTargetRect access$400(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static AccurateShootPhotoCameraStateInfo access$500(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static AccurateShootPhotoGimbalStateInfo access$600(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static AccurateShootPhotoDeviceInfo access$700(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        static AccurateShootPhotoFileInfo access$800(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder actionID(int v) {
        }

        public NavigationAccurateShootPhotoOperationParam build() {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder cameraStateInfo(AccurateShootPhotoCameraStateInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoCameraStateInfo0) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder deviceInfo(AccurateShootPhotoDeviceInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo0) {
            this.deviceInfo = navigationAccurateShootPhotoOperationParam$AccurateShootPhotoDeviceInfo0;
            return this;
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder fileInfo(AccurateShootPhotoFileInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoFileInfo0) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder gimbalStateInfo(AccurateShootPhotoGimbalStateInfo navigationAccurateShootPhotoOperationParam$AccurateShootPhotoGimbalStateInfo0) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder imageHeight(float f) {
            this.imageHeight = f;
            return this;
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder imageWidth(float f) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder retryTimes(int v) {
        }

        public dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder targetRect(AccurateShootPhotoTargetRect navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect0) {
            this.targetRect = navigationAccurateShootPhotoOperationParam$AccurateShootPhotoTargetRect0;
            return this;
        }
    }

    private int actionID;
    private AccurateShootPhotoCameraStateInfo cameraStateInfo;
    private AccurateShootPhotoDeviceInfo deviceInfo;
    private AccurateShootPhotoFileInfo fileInfo;
    private AccurateShootPhotoGimbalStateInfo gimbalStateInfo;
    private float imageHeight;
    private float imageWidth;
    private int retryTimes;
    private AccurateShootPhotoTargetRect targetRect;

    private NavigationAccurateShootPhotoOperationParam(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0) {
        this.actionID = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$000(navigationAccurateShootPhotoOperationParam$Builder0);
        this.retryTimes = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$100(navigationAccurateShootPhotoOperationParam$Builder0);
        this.imageWidth = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$200(navigationAccurateShootPhotoOperationParam$Builder0);
        this.imageHeight = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$300(navigationAccurateShootPhotoOperationParam$Builder0);
        this.targetRect = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$400(navigationAccurateShootPhotoOperationParam$Builder0);
        this.cameraStateInfo = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$500(navigationAccurateShootPhotoOperationParam$Builder0);
        this.gimbalStateInfo = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$600(navigationAccurateShootPhotoOperationParam$Builder0);
        this.deviceInfo = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$700(navigationAccurateShootPhotoOperationParam$Builder0);
        this.fileInfo = dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder.access$800(navigationAccurateShootPhotoOperationParam$Builder0);
    }

    NavigationAccurateShootPhotoOperationParam(dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder navigationAccurateShootPhotoOperationParam$Builder0, dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 navigationAccurateShootPhotoOperationParam$10) {
        this(navigationAccurateShootPhotoOperationParam$Builder0);
    }

    public int getActionID() {
    }

    public AccurateShootPhotoCameraStateInfo getCameraStateInfo() {
        return this.cameraStateInfo;
    }

    public AccurateShootPhotoDeviceInfo getDeviceInfo() {
    }

    public AccurateShootPhotoFileInfo getFileInfo() {
    }

    public AccurateShootPhotoGimbalStateInfo getGimbalStateInfo() {
    }

    public float getImageHeight() {
    }

    public float getImageWidth() {
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public AccurateShootPhotoTargetRect getTargetRect() {
        return this.targetRect;
    }

    class dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.1 {
    }

}

