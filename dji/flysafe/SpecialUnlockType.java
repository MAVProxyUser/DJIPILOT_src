package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SpecialUnlockType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum SpecialUnlockType CircleUnlock;
    public static final enum SpecialUnlockType InvalidUnlock;
    public static final enum SpecialUnlockType PolygonUnlock;
    private static final SpecialUnlockType[] jcK;
    private final int value;

    static {
        SpecialUnlockType.InvalidUnlock = new SpecialUnlockType("InvalidUnlock", 0, 0);
        SpecialUnlockType.CircleUnlock = new SpecialUnlockType("CircleUnlock", 1, 1);
        SpecialUnlockType.PolygonUnlock = new SpecialUnlockType("PolygonUnlock", 2, 2);
        SpecialUnlockType.jcK = new SpecialUnlockType[]{SpecialUnlockType.InvalidUnlock, SpecialUnlockType.CircleUnlock, SpecialUnlockType.PolygonUnlock};
        SpecialUnlockType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(SpecialUnlockType.class);
    }

    private SpecialUnlockType(String s, int v, int v1) {
    }

    public static SpecialUnlockType fromValue(int v) {
        switch(v) {
            case 0: {
                return SpecialUnlockType.InvalidUnlock;
            }
            case 1: {
                return SpecialUnlockType.CircleUnlock;
            }
            case 2: {
                return SpecialUnlockType.PolygonUnlock;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SpecialUnlockType valueOf(String s) {
        return (SpecialUnlockType)Enum.valueOf(SpecialUnlockType.class, s);
    }

    public static SpecialUnlockType[] values() {
        return (SpecialUnlockType[])SpecialUnlockType.jcK.clone();
    }
}

