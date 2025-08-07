package com.dji.industry.pilot.pano.object;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PanoramaViewerMode extends Enum {
    public static final enum PanoramaViewerMode INSIDE;
    public static final enum PanoramaViewerMode OUTSIDE;
    private static final PanoramaViewerMode[] gaO;

    static {
        PanoramaViewerMode.INSIDE = new PanoramaViewerMode("INSIDE", 0);
        PanoramaViewerMode.OUTSIDE = new PanoramaViewerMode("OUTSIDE", 1);
        PanoramaViewerMode.gaO = new PanoramaViewerMode[]{PanoramaViewerMode.INSIDE, PanoramaViewerMode.OUTSIDE};
    }

    private PanoramaViewerMode(String s, int v) {
    }

    public static PanoramaViewerMode valueOf(String s) {
    }

    public static PanoramaViewerMode[] values() {
        return (PanoramaViewerMode[])PanoramaViewerMode.gaO.clone();
    }
}

