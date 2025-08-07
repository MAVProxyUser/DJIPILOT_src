package io.reactivex.internal.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ErrorMode extends Enum {
    public static final enum ErrorMode BOUNDARY;
    public static final enum ErrorMode END;
    public static final enum ErrorMode IMMEDIATE;
    private static final ErrorMode[] noC;

    static {
        ErrorMode.IMMEDIATE = new ErrorMode("IMMEDIATE", 0);
        ErrorMode.BOUNDARY = new ErrorMode("BOUNDARY", 1);
        ErrorMode.END = new ErrorMode("END", 2);
        ErrorMode.noC = new ErrorMode[]{ErrorMode.IMMEDIATE, ErrorMode.BOUNDARY, ErrorMode.END};
    }

    private ErrorMode(String s, int v) {
    }

    public static ErrorMode valueOf(String s) {
        return (ErrorMode)Enum.valueOf(ErrorMode.class, s);
    }

    public static ErrorMode[] values() {
    }
}

