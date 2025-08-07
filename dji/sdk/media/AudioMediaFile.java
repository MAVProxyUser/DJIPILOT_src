package dji.sdk.media;

import dji.common.accessory.SettingsDefinitions.AudioSampleRateInHz;
import dji.common.accessory.SettingsDefinitions.AudioStorageLocation;
import dji.common.accessory.SettingsDefinitions.PCMEncodingBitFormat;
import dji.logic.album.model.DJIAlbumFileInfo;

public class AudioMediaFile extends MediaFile {
    public static final class Builder {
        private float durationInSeconds;
        private String fileName;
        private long fileSize;
        private int index;
        private PCMEncodingBitFormat samplingBit;
        private AudioSampleRateInHz samplingFrequency;
        private AudioStorageLocation storageLocation;
        private boolean valid;

        public Builder Ao(String s) {
        }

        public Builder SI(int v) {
            this.index = v;
            return this;
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        static AudioStorageLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        static AudioSampleRateInHz Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        static PCMEncodingBitFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
            return audioMediaFile$Builder0.samplingBit;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioSampleRateInHz settingsDefinitions$AudioSampleRateInHz0) {
            this.samplingFrequency = settingsDefinitions$AudioSampleRateInHz0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioStorageLocation settingsDefinitions$AudioStorageLocation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMEncodingBitFormat settingsDefinitions$PCMEncodingBitFormat0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder audioMediaFile$Builder0) {
        }

        public Builder av(long v) {
            this.fileSize = v;
            return this;
        }

        public AudioMediaFile dOs() {
        }

        public Builder dq(float f) {
        }

        public Builder vC(boolean z) {
        }
    }

    private AudioStorageLocation audioStorageLocation;
    private PCMEncodingBitFormat samplingBit;
    private AudioSampleRateInHz samplingFrequency;

    public AudioMediaFile(DJIAlbumFileInfo dJIAlbumFileInfo0) {
        this.albumFileInfo = dJIAlbumFileInfo0;
        int v = 0xFF;
        this.samplingBit = PCMEncodingBitFormat.find((dJIAlbumFileInfo0.samplingBit == null ? 0xFF : dJIAlbumFileInfo0.samplingBit.value()));
        if(dJIAlbumFileInfo0.samplingFrequency != null) {
            v = dJIAlbumFileInfo0.samplingFrequency.value();
        }
        this.samplingFrequency = AudioSampleRateInHz.find(v);
        this.valid = true;
        this.index = dJIAlbumFileInfo0.index;
        this.durationInSeconds = (float)dJIAlbumFileInfo0.duration;
        this.fileName = dJIAlbumFileInfo0.fileName;
        this.audioStorageLocation = AudioStorageLocation.find(dJIAlbumFileInfo0.dataSource);
        this.fileSize = dJIAlbumFileInfo0.length;
    }

    private AudioMediaFile(Builder audioMediaFile$Builder0) {
    }

    AudioMediaFile(Builder audioMediaFile$Builder0, dji.sdk.media.AudioMediaFile.1 audioMediaFile$10) {
    }

    public AudioMediaFile clone() {
    }

    @Override  // dji.sdk.media.MediaFile
    public MediaFile clone() {
        return this.clone();
    }

    @Override  // dji.sdk.media.MediaFile
    public Object clone() throws CloneNotSupportedException {
    }

    public AudioSampleRateInHz getAudioSampleRateInHz() {
    }

    public AudioStorageLocation getAudioStorageLocation() {
    }

    @Override  // dji.sdk.media.MediaFile
    public float getDurationInSeconds() {
    }

    @Override  // dji.sdk.media.MediaFile
    public String getFileName() {
        return this.fileName;
    }

    @Override  // dji.sdk.media.MediaFile
    public int getIndex() {
    }

    public PCMEncodingBitFormat getPCMEncodingBitFormat() {
    }

    @Override  // dji.sdk.media.MediaFile
    public boolean isValid() {
    }

    @Override  // dji.sdk.media.MediaFile
    public void setValid(boolean z) {
    }

    class dji.sdk.media.AudioMediaFile.1 {
    }

}

