package com.dji.industry.pilot.domain.model;

import com.dji.industry.pilot.domain.model.media.Media;

public class RemoteVideoPlayState {
    public static final class Builder {
        private int dod;
        private int doe;
        private Media dof;
        private RemoteVideoPlayStatus dog;
        private float position;

        public Builder Lllllllll(float f) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder remoteVideoPlayState$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder remoteVideoPlayState$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder remoteVideoPlayState$Builder0) {
        }

        static RemoteVideoPlayStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder remoteVideoPlayState$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
        }

        static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder remoteVideoPlayState$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayStatus remoteVideoPlayState$RemoteVideoPlayStatus0) {
        }

        int aqL() {
        }

        int aqM() {
            return this.doe;
        }

        public RemoteVideoPlayState aqN() {
        }

        RemoteVideoPlayStatus aqO() {
            return this.dog;
        }

        Media aqP() {
        }

        float ky() {
            return this.position;
        }

        public Builder mu(int v) {
        }

        public Builder mv(int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RemoteVideoPlayStatus extends Enum {
        public static final enum RemoteVideoPlayStatus PAUSED;
        public static final enum RemoteVideoPlayStatus PLAYING;
        public static final enum RemoteVideoPlayStatus STOPPED;
        public static final enum RemoteVideoPlayStatus UNKNOWN;
        private static final RemoteVideoPlayStatus[] doh;

        static {
        }

        private RemoteVideoPlayStatus(String s, int v) {
        }

        public static RemoteVideoPlayStatus find(int v) {
            switch(v) {
                case 0: {
                    return RemoteVideoPlayStatus.STOPPED;
                }
                case 1: {
                    return RemoteVideoPlayStatus.PLAYING;
                }
                case 2: {
                    return RemoteVideoPlayStatus.PAUSED;
                }
                default: {
                    return RemoteVideoPlayStatus.UNKNOWN;
                }
            }
        }

        public static RemoteVideoPlayStatus valueOf(String s) {
        }

        public static RemoteVideoPlayStatus[] values() {
            return (RemoteVideoPlayStatus[])RemoteVideoPlayStatus.doh.clone();
        }
    }

    private Media dnZ;
    private RemoteVideoPlayStatus doa;
    private float dob;
    private int dod;
    private int doe;

    private RemoteVideoPlayState(Builder remoteVideoPlayState$Builder0) {
    }

    RemoteVideoPlayState(Builder remoteVideoPlayState$Builder0, com.dji.industry.pilot.domain.model.RemoteVideoPlayState.1 remoteVideoPlayState$10) {
    }

    public RemoteVideoPlayState(Media media0, RemoteVideoPlayStatus remoteVideoPlayState$RemoteVideoPlayStatus0, float f) {
        this.dnZ = media0;
        this.doa = remoteVideoPlayState$RemoteVideoPlayStatus0;
        this.dob = f;
    }

    private RemoteVideoPlayState(Media media0, RemoteVideoPlayStatus remoteVideoPlayState$RemoteVideoPlayStatus0, float f, int v, int v1) {
    }

    public RemoteVideoPlayState Zzzzz(int v, int v1) {
    }

    public Media aqI() {
        return this.dnZ;
    }

    public RemoteVideoPlayStatus aqJ() {
    }

    public float aqK() {
    }

    public int aqL() {
    }

    public int aqM() {
    }

    public RemoteVideoPlayState mt(int v) {
        return new RemoteVideoPlayState(this.dnZ, this.doa, this.dob, v, this.doe);
    }

    @Override
    public String toString() {
    }

    class com.dji.industry.pilot.domain.model.RemoteVideoPlayState.1 {
    }

}

