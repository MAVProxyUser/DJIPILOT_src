package dji.logic.album.manager.litchis;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIFileResolution extends Enum {
    public static final enum DJIFileResolution R_2688x1512p;
    public static final enum DJIFileResolution R_2720x1530p;
    public static final enum DJIFileResolution R_3840x1572p;
    public static final enum DJIFileResolution R_5280x2160p;
    public static final enum DJIFileResolution R_5280x2970p;
    public static final enum DJIFileResolution R_MAX;
    public static final enum DJIFileResolution Size_1280_640i;
    public static final enum DJIFileResolution Size_1280_640p;
    public static final enum DJIFileResolution Size_1280_720i;
    public static final enum DJIFileResolution Size_1280_720p;
    public static final enum DJIFileResolution Size_1280_960i;
    public static final enum DJIFileResolution Size_1280_960p;
    public static final enum DJIFileResolution Size_1920_1080i;
    public static final enum DJIFileResolution Size_1920_1080p;
    public static final enum DJIFileResolution Size_1920_1440i;
    public static final enum DJIFileResolution Size_1920_1440p;
    public static final enum DJIFileResolution Size_1920_960i;
    public static final enum DJIFileResolution Size_1920_960p;
    public static final enum DJIFileResolution Size_2704_1520i;
    public static final enum DJIFileResolution Size_2704_1520p;
    public static final enum DJIFileResolution Size_2720_1530p;
    public static final enum DJIFileResolution Size_336_256p;
    public static final enum DJIFileResolution Size_3840_1920i;
    public static final enum DJIFileResolution Size_3840_1920p;
    public static final enum DJIFileResolution Size_3840_2160i;
    public static final enum DJIFileResolution Size_3840_2160p;
    public static final enum DJIFileResolution Size_3840_2880i;
    public static final enum DJIFileResolution Size_3840_2880p;
    public static final enum DJIFileResolution Size_4096_2048i;
    public static final enum DJIFileResolution Size_4096_2048p;
    public static final enum DJIFileResolution Size_4096_2160i;
    public static final enum DJIFileResolution Size_4096_2160p;
    public static final enum DJIFileResolution Size_4608_2160p;
    public static final enum DJIFileResolution Size_4608_2592p;
    public static final enum DJIFileResolution Size_5280_2160p;
    public static final enum DJIFileResolution Size_5280_2970p;
    public static final enum DJIFileResolution Size_640_360p;
    public static final enum DJIFileResolution Size_640_480i;
    public static final enum DJIFileResolution Size_640_480p;
    public static final enum DJIFileResolution Size_640_512p;
    public static final enum DJIFileResolution Size_720_576p;
    public static final enum DJIFileResolution Size_848_480i;
    public static final enum DJIFileResolution Size_848_480p;
    public static final enum DJIFileResolution UNDEFINED;
    public static final enum DJIFileResolution UNKNOWN;
    public static final enum DJIFileResolution UNSET;
    private int data;
    private int height;
    private static final DJIFileResolution[] jQJ;
    private int relValue;
    private int width;

    static {
    }

    private DJIFileResolution(String s, int v, int v1) {
    }

    private DJIFileResolution(String s, int v, int v1, int v2, int v3) {
    }

    private void HK(int v) {
    }

    public boolean _equals(int v) {
    }

    public static DJIFileResolution find(int v) {
        DJIFileResolution dJIFileResolution0 = DJIFileResolution.UNDEFINED;
        for(int v1 = 0; v1 < DJIFileResolution.values().length; ++v1) {
            if(DJIFileResolution.values()[v1]._equals(v)) {
                dJIFileResolution0 = DJIFileResolution.values()[v1];
                break;
            }
        }
        dJIFileResolution0.HK(v);
        return dJIFileResolution0;
    }

    public static DJIFileResolution find(String s) {
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean is4K() {
        return this.width > DJIFileResolution.Size_1920_1440i.getWidth() && this.height > DJIFileResolution.Size_1920_1440i.getHeight();
    }

    public boolean isLowerThan(DJIFileResolution dJIFileResolution0) {
    }

    public int relValue() {
    }

    public int value() {
    }

    public static DJIFileResolution valueOf(String s) {
    }

    public static DJIFileResolution[] values() {
        return (DJIFileResolution[])DJIFileResolution.jQJ.clone();
    }
}

