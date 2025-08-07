package dji.common.useraccount;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UserAccountState extends Enum {
    private static final UserAccountState[] $VALUES;
    public static final enum UserAccountState AUTHORIZED;
    public static final enum UserAccountState NOT_AUTHORIZED;
    public static final enum UserAccountState NOT_LOGGED_IN;
    public static final enum UserAccountState TOKEN_OUT_OF_DATE;
    public static final enum UserAccountState UNKNOWN;
    private int data;

    static {
    }

    private UserAccountState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static UserAccountState find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static UserAccountState valueOf(String s) {
    }

    public static UserAccountState[] values() {
    }
}

