package dji.sdk.flighthub;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Role extends Enum {
    public static final enum Role ADMINISTRATOR;
    public static final enum Role CAPTAIN;
    public static final enum Role PILOT;
    public static final enum Role UNKNOWN;
    private static final Role[] lFQ;
    private final int value;

    static {
    }

    private Role(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static Role find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static Role valueOf(String s) {
    }

    public static Role[] values() {
    }
}

