package dji.common.log;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FTPStatus extends Enum {
    private static final FTPStatus[] $VALUES;
    public static final enum FTPStatus CLOSE;
    public static final enum FTPStatus OPEN;
    public static final enum FTPStatus PAUSE;
    private int status;

    static {
    }

    private FTPStatus(String s, int v, int v1) {
        super(s, v);
        this.status = v1;
    }

    public int value() {
    }

    public static FTPStatus valueOf(String s) {
    }

    public static FTPStatus[] values() {
    }
}

