package dji.common.camera;

public class MultispectralStoragePhotoSettings {
    public static final class StoragePhotoCamerasParamBuilder {
        private boolean isStorageBlueCamera;
        private boolean isStorageGreenCamera;
        private boolean isStorageNearInfraredCamera;
        private boolean isStorageRedCamera;
        private boolean isStorageRedEdgeCamera;
        private boolean isStorageRgbCamera;

        public MultispectralStoragePhotoSettings build() {
            MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0 = new MultispectralStoragePhotoSettings();
            MultispectralStoragePhotoSettings.access$002(multispectralStoragePhotoSettings0, this.isStorageRedEdgeCamera);
            MultispectralStoragePhotoSettings.access$102(multispectralStoragePhotoSettings0, this.isStorageGreenCamera);
            MultispectralStoragePhotoSettings.access$202(multispectralStoragePhotoSettings0, this.isStorageNearInfraredCamera);
            MultispectralStoragePhotoSettings.access$302(multispectralStoragePhotoSettings0, this.isStorageBlueCamera);
            MultispectralStoragePhotoSettings.access$402(multispectralStoragePhotoSettings0, this.isStorageRgbCamera);
            MultispectralStoragePhotoSettings.access$502(multispectralStoragePhotoSettings0, this.isStorageRedCamera);
            return multispectralStoragePhotoSettings0;
        }

        public static StoragePhotoCamerasParamBuilder create() {
        }

        public StoragePhotoCamerasParamBuilder setIsStorageBlueCamera(boolean z) {
            this.isStorageBlueCamera = z;
            return this;
        }

        public StoragePhotoCamerasParamBuilder setIsStorageGreenCamera(boolean z) {
        }

        public StoragePhotoCamerasParamBuilder setIsStorageNearInfraredCamera(boolean z) {
            this.isStorageNearInfraredCamera = z;
            return this;
        }

        public StoragePhotoCamerasParamBuilder setIsStorageRedCamera(boolean z) {
        }

        public StoragePhotoCamerasParamBuilder setIsStorageRedEdgeCamera(boolean z) {
            this.isStorageRedEdgeCamera = z;
            return this;
        }

        public StoragePhotoCamerasParamBuilder setIsStorageRgbCamera(boolean z) {
        }
    }

    private boolean isStorageBlueCamera;
    private boolean isStorageGreenCamera;
    private boolean isStorageNearInfraredCamera;
    private boolean isStorageRedCamera;
    private boolean isStorageRedEdgeCamera;
    private boolean isStorageRgbCamera;

    static boolean access$002(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
    }

    static boolean access$102(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
    }

    static boolean access$202(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
    }

    static boolean access$302(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
    }

    static boolean access$402(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
        multispectralStoragePhotoSettings0.isStorageRgbCamera = z;
        return z;
    }

    static boolean access$502(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, boolean z) {
    }

    public boolean isStorageBlueCamera() {
    }

    public boolean isStorageGreenCamera() {
        return this.isStorageGreenCamera;
    }

    public boolean isStorageNearInfraredCamera() {
    }

    public boolean isStorageRedCamera() {
    }

    public boolean isStorageRedEdgeCamera() {
    }

    public boolean isStorageRgbCamera() {
        return this.isStorageRgbCamera;
    }
}

