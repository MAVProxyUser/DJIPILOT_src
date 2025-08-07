package dji.common.camera;

public class OriginalPhotoSettings {
    private final PhotoFileFormat format;
    private final boolean shouldSaveOriginalPhotos;

    public OriginalPhotoSettings(boolean z) {
        this.shouldSaveOriginalPhotos = z;
        this.format = PhotoFileFormat.JPEG;
    }

    public OriginalPhotoSettings(boolean z, PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public PhotoFileFormat getFormat() {
    }

    @Override
    public int hashCode() {
    }

    public boolean shouldSaveOriginalPhotos() {
        return this.shouldSaveOriginalPhotos;
    }
}

