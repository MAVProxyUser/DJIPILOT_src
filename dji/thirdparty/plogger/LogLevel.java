package dji.thirdparty.plogger;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LogLevel extends Enum {
    private static final LogLevel[] $VALUES;
    public static final enum LogLevel FULL;
    public static final enum LogLevel NONE;

    static {
    }

    private LogLevel(String s, int v) {
    }

    public static LogLevel valueOf(String s) {
    }

    public static LogLevel[] values() {
    }
}

