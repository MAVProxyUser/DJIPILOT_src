package dji.sdk.media.order;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MediaSizeOrder extends Enum {
    public static final enum MediaSizeOrder LARGE;
    public static final enum MediaSizeOrder SMALL;
    private static final MediaSizeOrder[] lIH;
    int value;

    static {
    }

    private MediaSizeOrder(String s, int v, int v1) {
    }

    public int value() {
        return this.value;
    }

    public static MediaSizeOrder valueOf(String s) {
        return (MediaSizeOrder)Enum.valueOf(MediaSizeOrder.class, s);
    }

    public static MediaSizeOrder[] values() {
    }
}

