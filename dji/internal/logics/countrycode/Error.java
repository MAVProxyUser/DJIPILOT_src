package dji.internal.logics.countrycode;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Error extends Enum {
    public static final enum Error NO_ERROR;
    public static final enum Error PARAM_ERROR;
    public static final enum Error UNAVAILABLE;
    private int errorCode;
    private static final Error[] jAo;

    static {
    }

    private Error(String s, int v, int v1) {
        super(s, v);
        this.errorCode = v1;
    }

    public int getCode() {
    }

    public static Error valueOf(String s) {
        return (Error)Enum.valueOf(Error.class, s);
    }

    public static Error[] values() {
    }
}

