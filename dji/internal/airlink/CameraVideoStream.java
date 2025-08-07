package dji.internal.airlink;

import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.midware.liveview.DataStreamSource;

public class CameraVideoStream {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoStreamIndex extends Enum {
        public static final enum VideoStreamIndex FIRST_STREAM;
        public static final enum VideoStreamIndex PLAYBACK;
        public static final enum VideoStreamIndex SECOND_STREAM;
        public static final enum VideoStreamIndex UNKNOWN;
        private static final VideoStreamIndex[] jme;
        private int value;

        static {
        }

        private VideoStreamIndex(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static VideoStreamIndex find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static VideoStreamIndex valueOf(String s) {
            return (VideoStreamIndex)Enum.valueOf(VideoStreamIndex.class, s);
        }

        public static VideoStreamIndex[] values() {
        }
    }

    private CameraType jgb;
    private VideoStreamIndex jmc;
    private PhysicalSource jmd;

    public CameraVideoStream(CameraType settingsDefinitions$CameraType0) {
    }

    public CameraVideoStream(CameraType settingsDefinitions$CameraType0, int v) {
    }

    public CameraVideoStream(CameraType settingsDefinitions$CameraType0, VideoStreamIndex cameraVideoStream$VideoStreamIndex0) {
    }

    public CameraVideoStream(CameraType settingsDefinitions$CameraType0, VideoStreamIndex cameraVideoStream$VideoStreamIndex0, PhysicalSource physicalSource0) {
    }

    public CameraVideoStream(DataStreamSource dataStreamSource0) {
    }

    public static PhysicalSource Gf(int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    public CameraType cWo() {
        return this.jgb;
    }

    public VideoStreamIndex cWp() {
    }

    public int cWq() {
    }

    public PhysicalSource cWr() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

