package dji.logic.album.manager.litchis;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIFileType extends Enum {
    public static final enum DJIFileType AUDIO;
    public static final enum DJIFileType BOKEH;
    public static final enum DJIFileType DNG;
    public static final enum DJIFileType JPG;
    public static final enum DJIFileType JSON;
    public static final enum DJIFileType MOV;
    public static final enum DJIFileType MP4;
    public static final enum DJIFileType PANO;
    public static final enum DJIFileType PHOTO_FOLDER;
    public static final enum DJIFileType SEQ;
    public static final enum DJIFileType TIF;
    public static final enum DJIFileType TIFF_SEQ;
    public static final enum DJIFileType UNDEFINED;
    public static final enum DJIFileType VIDEO_FOLDER;
    private int data;
    private static final DJIFileType[] jQT;

    static {
    }

    private DJIFileType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public boolean canDownload() {
    }

    public static DJIFileType find(int v) {
        DJIFileType dJIFileType0 = DJIFileType.UNDEFINED;
        for(int v1 = 0; v1 < DJIFileType.values().length; ++v1) {
            if(DJIFileType.values()[v1]._equals(v)) {
                return DJIFileType.values()[v1];
            }
        }
        return dJIFileType0;
    }

    public static DJIFileType find(String s) {
    }

    public boolean isPano() {
    }

    public boolean isPicture() {
    }

    public boolean isRawImage() {
    }

    public boolean isVideo() {
        return this == DJIFileType.MOV || this == DJIFileType.MP4;
    }

    public boolean panoCanDownload() {
    }

    public int value() {
    }

    public static DJIFileType valueOf(String s) {
    }

    public static DJIFileType[] values() {
        return (DJIFileType[])DJIFileType.jQT.clone();
    }
}

