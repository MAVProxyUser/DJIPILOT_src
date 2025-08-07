package dji.internal.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SSDFileSystem extends Enum {
    public static final enum SSDFileSystem EXFAT;
    public static final enum SSDFileSystem FAT32;
    public static final enum SSDFileSystem UNKNOWN;
    private int data;
    private static final SSDFileSystem[] jsB;

    static {
    }

    private SSDFileSystem(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    private boolean _equals(int v) {
    }

    public static SSDFileSystem find(int v) {
    }

    public int value() {
    }

    public static SSDFileSystem valueOf(String s) {
        return (SSDFileSystem)Enum.valueOf(SSDFileSystem.class, s);
    }

    public static SSDFileSystem[] values() {
    }
}

