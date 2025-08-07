package dji.common.camera;

public class ResolutionAndFrameRate implements Comparable {
    private VideoFov fov;
    private VideoFrameRate frameRate;
    private VideoResolution resolution;

    public ResolutionAndFrameRate(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    public ResolutionAndFrameRate(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0, VideoFov settingsDefinitions$VideoFov0) {
        this.resolution = VideoResolution.UNKNOWN;
        this.frameRate = VideoFrameRate.UNKNOWN;
        this.fov = VideoFov.DEFAULT;
        this.resolution = settingsDefinitions$VideoResolution0;
        this.frameRate = settingsDefinitions$VideoFrameRate0;
        this.fov = settingsDefinitions$VideoFov0;
    }

    public int compareTo(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public VideoFov getFov() {
    }

    public VideoFrameRate getFrameRate() {
        return this.frameRate;
    }

    public VideoResolution getResolution() {
    }

    @Override
    public int hashCode() {
    }

    public void setFrameRate(VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    public void setResolution(VideoResolution settingsDefinitions$VideoResolution0) {
    }

    @Override
    public String toString() {
    }
}

