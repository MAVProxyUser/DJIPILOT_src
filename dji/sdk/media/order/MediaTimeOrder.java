package dji.sdk.media.order;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MediaTimeOrder extends Enum {
    public static final enum MediaTimeOrder NEW;
    public static final enum MediaTimeOrder OLD;
    private static final MediaTimeOrder[] lII;
    int value;

    static {
    }

    private MediaTimeOrder(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public int value() {
    }

    public static MediaTimeOrder valueOf(String s) {
    }

    public static MediaTimeOrder[] values() {
    }
}

