package dji.common.camera;

public class PhotoTimeLapseSettings {
    private int duration;
    private PhotoTimeLapseFileFormat fileFormat;
    private int interval;

    public PhotoTimeLapseSettings(int v, int v1, PhotoTimeLapseFileFormat settingsDefinitions$PhotoTimeLapseFileFormat0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDuration() {
    }

    public PhotoTimeLapseFileFormat getFileFormat() {
    }

    public int getInterval() {
    }

    @Override
    public int hashCode() {
        int v = (this.interval * 0x1F + this.duration) * 0x1F;
        return this.fileFormat == null ? v : v + this.fileFormat.hashCode();
    }

    public void setDuration(int v) {
    }

    public void setFileFormat(PhotoTimeLapseFileFormat settingsDefinitions$PhotoTimeLapseFileFormat0) {
        this.fileFormat = settingsDefinitions$PhotoTimeLapseFileFormat0;
    }

    public void setInterval(int v) {
    }
}

