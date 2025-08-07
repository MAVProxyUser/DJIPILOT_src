package org.greenrobot.greendao.identityscope;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IdentityScopeType extends Enum {
    private static final IdentityScopeType[] $VALUES;
    public static final enum IdentityScopeType None;
    public static final enum IdentityScopeType Session;

    static {
        IdentityScopeType.Session = new IdentityScopeType("Session", 0);
        IdentityScopeType.None = new IdentityScopeType("None", 1);
        IdentityScopeType.$VALUES = new IdentityScopeType[]{IdentityScopeType.Session, IdentityScopeType.None};
    }

    private IdentityScopeType(String s, int v) {
    }

    public static IdentityScopeType valueOf(String s) {
        return (IdentityScopeType)Enum.valueOf(IdentityScopeType.class, s);
    }

    public static IdentityScopeType[] values() {
    }
}

