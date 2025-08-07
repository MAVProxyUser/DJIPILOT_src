package kotlin.io;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FileWalkDirection extends Enum {
    public static final enum FileWalkDirection BOTTOM_UP;
    public static final enum FileWalkDirection TOP_DOWN;
    private static final FileWalkDirection[] nyJ;

    static {
    }

    private FileWalkDirection(String s, int v) {
    }

    public static FileWalkDirection valueOf(String s) {
    }

    public static FileWalkDirection[] values() {
    }
}

