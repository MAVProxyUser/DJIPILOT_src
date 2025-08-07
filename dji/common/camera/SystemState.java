package dji.common.camera;

public class SystemState {
    public static final class Builder {
        private int currentPanoramaPhotoCount;
        private int currentVideoRecordingTimeInSeconds;
        private FlatCameraMode flatCameraMode;
        private boolean hasError;
        private boolean isInPlayback;
        private boolean isOverHeating;
        private boolean isPhotoStoring;
        private boolean isRecording;
        private boolean isShootingBurstPhoto;
        private boolean isShootingIntervalPhoto;
        private boolean isShootingPanoramaPhoto;
        private boolean isShootingRAWBurstPhoto;
        private boolean isShootingRawPhoto;
        private boolean isShootingShallowFocusPhoto;
        private boolean isShootingSinglePhoto;
        private CameraMode mode;
        private int panoramaProgress;

        static boolean access$000(Builder systemState$Builder0) {
        }

        static int access$100(Builder systemState$Builder0) {
        }

        static boolean access$1000(Builder systemState$Builder0) {
        }

        static boolean access$1100(Builder systemState$Builder0) {
            return systemState$Builder0.isShootingShallowFocusPhoto;
        }

        static boolean access$1200(Builder systemState$Builder0) {
            return systemState$Builder0.isShootingPanoramaPhoto;
        }

        static int access$1300(Builder systemState$Builder0) {
        }

        static int access$1400(Builder systemState$Builder0) {
        }

        static FlatCameraMode access$1500(Builder systemState$Builder0) {
        }

        static boolean access$1600(Builder systemState$Builder0) {
        }

        static CameraMode access$200(Builder systemState$Builder0) {
        }

        static boolean access$300(Builder systemState$Builder0) {
        }

        static boolean access$400(Builder systemState$Builder0) {
        }

        static boolean access$500(Builder systemState$Builder0) {
            return systemState$Builder0.isShootingSinglePhoto;
        }

        static boolean access$600(Builder systemState$Builder0) {
        }

        static boolean access$700(Builder systemState$Builder0) {
        }

        static boolean access$800(Builder systemState$Builder0) {
        }

        static boolean access$900(Builder systemState$Builder0) {
        }

        public SystemState build() {
            return new SystemState(this, null);
        }

        public Builder currentPanoramaPhotoCount(int v) {
            this.currentPanoramaPhotoCount = v;
            return this;
        }

        public Builder currentVideoRecordingTimeInSeconds(int v) {
        }

        public Builder flatMode(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
            this.flatCameraMode = settingsDefinitions$FlatCameraMode0;
            return this;
        }

        public Builder hasError(boolean z) {
        }

        public Builder isInPlayback(boolean z) {
        }

        public Builder isOverHeating(boolean z) {
        }

        public Builder isPhotoStoring(boolean z) {
        }

        public Builder isRecording(boolean z) {
        }

        public Builder isShootingBurstPhoto(boolean z) {
        }

        public Builder isShootingIntervalPhoto(boolean z) {
            this.isShootingIntervalPhoto = z;
            return this;
        }

        public Builder isShootingPanoramaPhoto(boolean z) {
        }

        public Builder isShootingRAWBurstPhoto(boolean z) {
        }

        public Builder isShootingRawPhoto(boolean z) {
        }

        public Builder isShootingShallowFocusPhoto(boolean z) {
        }

        public Builder isShootingSinglePhoto(boolean z) {
        }

        public Builder mode(CameraMode settingsDefinitions$CameraMode0) {
            this.mode = settingsDefinitions$CameraMode0;
            return this;
        }

        public Builder panoramaProgress(int v) {
            this.panoramaProgress = v;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(SystemState arg1);
    }

    private int currentPanoramaPhotoCount;
    private int currentVideoRecordingTimeInSeconds;
    private FlatCameraMode flatCameraMode;
    private boolean hasError;
    private boolean isInPlayback;
    private boolean isOverHeating;
    private boolean isPhotoStoring;
    private boolean isRecording;
    private boolean isShootingBurstPhoto;
    private boolean isShootingIntervalPhoto;
    private boolean isShootingPanoramaPhoto;
    private boolean isShootingRAWBurstPhoto;
    private boolean isShootingRawPhoto;
    private boolean isShootingShallowFocusPhoto;
    private boolean isShootingSinglePhoto;
    private CameraMode mode;
    private int panoramaProgress;

    private SystemState(Builder systemState$Builder0) {
    }

    SystemState(Builder systemState$Builder0, dji.common.camera.SystemState.1 systemState$10) {
        this(systemState$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCurrentPanoramaPhotoCount() {
    }

    public int getCurrentVideoRecordingTimeInSeconds() {
    }

    public FlatCameraMode getFlatMode() {
    }

    public CameraMode getMode() {
    }

    public int getPanoramaProgress() {
    }

    public boolean hasError() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isInPlayback() {
    }

    public boolean isOverheating() {
    }

    public boolean isRecording() {
    }

    public boolean isShootingBurstPhoto() {
    }

    public boolean isShootingIntervalPhoto() {
    }

    public boolean isShootingPanoramaPhoto() {
    }

    public boolean isShootingRAWBurstPhoto() {
    }

    public boolean isShootingShallowFocusPhoto() {
    }

    public boolean isShootingSinglePhoto() {
    }

    public boolean isShootingSinglePhotoInRAWFormat() {
    }

    public boolean isStoringPhoto() {
    }

    class dji.common.camera.SystemState.1 {
    }

}

