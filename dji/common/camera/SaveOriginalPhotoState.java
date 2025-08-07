package dji.common.camera;

public class SaveOriginalPhotoState {
    public static class Builder {
        private SaveOriginalPhotoState mSaveOriginalPhotoState;

        public Builder() {
        }

        public Builder(SaveOriginalPhotoState saveOriginalPhotoState0) {
        }

        public SaveOriginalPhotoState build() {
        }

        public Builder setHyperLapseFileType(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
        }

        public Builder setHyperLapseState(boolean z) {
        }

        public Builder setPanoFileType(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
            SaveOriginalPhotoState.access$502(this.mSaveOriginalPhotoState, settingsDefinitions$PhotoFileFormat0);
            return this;
        }

        public Builder setPanoState(boolean z) {
        }
    }

    private PhotoFileFormat hyperLapseFileType;
    private boolean hyperLapseState;
    private PhotoFileFormat panoFileType;
    private boolean panoState;

    private SaveOriginalPhotoState() {
        this.hyperLapseFileType = PhotoFileFormat.JPEG;
        this.panoFileType = PhotoFileFormat.JPEG;
    }

    SaveOriginalPhotoState(dji.common.camera.SaveOriginalPhotoState.1 saveOriginalPhotoState$10) {
    }

    private SaveOriginalPhotoState(SaveOriginalPhotoState saveOriginalPhotoState0) {
    }

    SaveOriginalPhotoState(SaveOriginalPhotoState saveOriginalPhotoState0, dji.common.camera.SaveOriginalPhotoState.1 saveOriginalPhotoState$10) {
    }

    private SaveOriginalPhotoState(boolean z, PhotoFileFormat settingsDefinitions$PhotoFileFormat0, boolean z1, PhotoFileFormat settingsDefinitions$PhotoFileFormat1) {
    }

    static boolean access$202(SaveOriginalPhotoState saveOriginalPhotoState0, boolean z) {
        saveOriginalPhotoState0.hyperLapseState = z;
        return z;
    }

    static boolean access$302(SaveOriginalPhotoState saveOriginalPhotoState0, boolean z) {
    }

    static PhotoFileFormat access$402(SaveOriginalPhotoState saveOriginalPhotoState0, PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    static PhotoFileFormat access$502(SaveOriginalPhotoState saveOriginalPhotoState0, PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof SaveOriginalPhotoState))) {
            return this == object0 ? true : this.hyperLapseState == ((SaveOriginalPhotoState)object0).hyperLapseState && this.panoState == ((SaveOriginalPhotoState)object0).panoState && this.hyperLapseFileType.value() == ((SaveOriginalPhotoState)object0).hyperLapseFileType.value() && this.panoFileType.value() == ((SaveOriginalPhotoState)object0).panoFileType.value();
        }
        return false;
    }

    public PhotoFileFormat getHyperLapseFileType() {
    }

    public PhotoFileFormat getPanoFileType() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isHyperLapseState() {
        return this.hyperLapseState;
    }

    public boolean isPanoState() {
    }

    @Override
    public String toString() {
        return "{hyper=" + this.hyperLapseState + " pano=" + this.panoState + "}";
    }

    class dji.common.camera.SaveOriginalPhotoState.1 {
    }

}

