package com.dji.industry.pandora.audio;

public class AudioRecorderOptions {
    public static class Builder {
        int cca;
        int ccb;
        int ccc;

        public Builder() {
            this.cca = 44100;
            this.ccb = 16000;
            this.ccc = 1;
        }

        public AudioRecorderOptions PQ() {
            return new AudioRecorderOptions(this, null);
        }

        public Builder fn(int v) {
        }

        public Builder fo(int v) {
        }

        public Builder fp(int v) {
        }
    }

    private Builder cbZ;

    private AudioRecorderOptions(Builder audioRecorderOptions$Builder0) {
        this.cbZ = audioRecorderOptions$Builder0;
    }

    AudioRecorderOptions(Builder audioRecorderOptions$Builder0, com.dji.industry.pandora.audio.AudioRecorderOptions.1 audioRecorderOptions$10) {
    }

    public int PN() {
    }

    public int PO() {
        return this.cbZ.ccb;
    }

    public int PP() {
    }

    class com.dji.industry.pandora.audio.AudioRecorderOptions.1 {
    }

}

