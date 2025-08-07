package com.dji.industry.pilot.playback.data.model.album;

public class AlbumConnectionState {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Reason extends Enum {
        public static final enum Reason CAMERA_DISCONNECTION;
        public static final enum Reason INTERNAL_STORAGE_UNAVAILABLE;
        public static final enum Reason PRODUCT_DISCONNECTED;
        public static final enum Reason SDCARD_UNAVAILABLE;
        private static final Reason[] gfw;

        static {
        }

        private Reason(String s, int v) {
        }

        public static Reason valueOf(String s) {
        }

        public static Reason[] values() {
            return (Reason[])Reason.gfw.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State CONNECTION_BROKEN;
        public static final enum State CONNECTION_OK;
        private static final State[] gfx;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private State gfu;
    private Reason gfv;

    public AlbumConnectionState(State albumConnectionState$State0, Reason albumConnectionState$Reason0) {
    }

    public static AlbumConnectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reason albumConnectionState$Reason0) {
        return new AlbumConnectionState(State.CONNECTION_BROKEN, albumConnectionState$Reason0);
    }

    public State bAt() {
    }

    public Reason bAu() {
    }

    public static AlbumConnectionState bAv() {
    }
}

