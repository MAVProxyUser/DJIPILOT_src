package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIVisionTrackHeadingMode extends Enum {
    private static final DJIVisionTrackHeadingMode[] $VALUES;
    public static final enum DJIVisionTrackHeadingMode FOLLOW;
    public static final enum DJIVisionTrackHeadingMode FORWARD;
    public static final enum DJIVisionTrackHeadingMode OTHER;
    private final int data;

    static {
        DJIVisionTrackHeadingMode.FOLLOW = new DJIVisionTrackHeadingMode("FOLLOW", 0, 0);
        DJIVisionTrackHeadingMode.FORWARD = new DJIVisionTrackHeadingMode("FORWARD", 1, 1);
        DJIVisionTrackHeadingMode.OTHER = new DJIVisionTrackHeadingMode("OTHER", 2, 100);
        DJIVisionTrackHeadingMode.$VALUES = new DJIVisionTrackHeadingMode[]{DJIVisionTrackHeadingMode.FOLLOW, DJIVisionTrackHeadingMode.FORWARD, DJIVisionTrackHeadingMode.OTHER};
    }

    private DJIVisionTrackHeadingMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static DJIVisionTrackHeadingMode find(int v) {
    }

    public int value() {
    }

    public static DJIVisionTrackHeadingMode valueOf(String s) {
    }

    public static DJIVisionTrackHeadingMode[] values() {
    }
}

