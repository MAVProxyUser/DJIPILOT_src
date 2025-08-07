package dji.sdk.media;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FetchMediaTaskContent extends Enum {
    public static final enum FetchMediaTaskContent CUSTOM_INFORMATION;
    public static final enum FetchMediaTaskContent NONE;
    public static final enum FetchMediaTaskContent PREVIEW;
    public static final enum FetchMediaTaskContent PREVIEW_WITH_PATH;
    public static final enum FetchMediaTaskContent THUMBNAIL;
    public static final enum FetchMediaTaskContent THUMBNAIL_WITH_PATH;
    private static final FetchMediaTaskContent[] lHi;

    static {
        FetchMediaTaskContent.NONE = new FetchMediaTaskContent("NONE", 0);
        FetchMediaTaskContent.THUMBNAIL = new FetchMediaTaskContent("THUMBNAIL", 1);
        FetchMediaTaskContent.PREVIEW = new FetchMediaTaskContent("PREVIEW", 2);
        FetchMediaTaskContent.CUSTOM_INFORMATION = new FetchMediaTaskContent("CUSTOM_INFORMATION", 3);
        FetchMediaTaskContent.THUMBNAIL_WITH_PATH = new FetchMediaTaskContent("THUMBNAIL_WITH_PATH", 4);
        FetchMediaTaskContent.PREVIEW_WITH_PATH = new FetchMediaTaskContent("PREVIEW_WITH_PATH", 5);
        FetchMediaTaskContent.lHi = new FetchMediaTaskContent[]{FetchMediaTaskContent.NONE, FetchMediaTaskContent.THUMBNAIL, FetchMediaTaskContent.PREVIEW, FetchMediaTaskContent.CUSTOM_INFORMATION, FetchMediaTaskContent.THUMBNAIL_WITH_PATH, FetchMediaTaskContent.PREVIEW_WITH_PATH};
    }

    private FetchMediaTaskContent(String s, int v) {
    }

    public static FetchMediaTaskContent valueOf(String s) {
    }

    public static FetchMediaTaskContent[] values() {
    }
}

