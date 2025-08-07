package com.dji.industry.pilot.playback.ui.video.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PlayState extends Enum {
    public static final enum PlayState PAUSED;
    public static final enum PlayState PLAYING;
    public static final enum PlayState STOPPED;
    private static final PlayState[] gkI;

    static {
    }

    private PlayState(String s, int v) {
    }

    public static PlayState valueOf(String s) {
    }

    public static PlayState[] values() {
    }
}

