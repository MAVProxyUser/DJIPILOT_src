package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LimitAreaLevel extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum LimitAreaLevel CanUnlock;
    public static final enum LimitAreaLevel InVisible;
    public static final enum LimitAreaLevel NoUnlock;
    public static final enum LimitAreaLevel SpecialWarning;
    public static final enum LimitAreaLevel Warning;
    private static final LimitAreaLevel[] jcF;
    private final int value;

    static {
        LimitAreaLevel.Warning = new LimitAreaLevel("Warning", 0, 0);
        LimitAreaLevel.CanUnlock = new LimitAreaLevel("CanUnlock", 1, 1);
        LimitAreaLevel.NoUnlock = new LimitAreaLevel("NoUnlock", 2, 2);
        LimitAreaLevel.SpecialWarning = new LimitAreaLevel("SpecialWarning", 3, 3);
        LimitAreaLevel.InVisible = new LimitAreaLevel("InVisible", 4, 4);
        LimitAreaLevel.jcF = new LimitAreaLevel[]{LimitAreaLevel.Warning, LimitAreaLevel.CanUnlock, LimitAreaLevel.NoUnlock, LimitAreaLevel.SpecialWarning, LimitAreaLevel.InVisible};
        LimitAreaLevel.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(LimitAreaLevel.class);
    }

    private LimitAreaLevel(String s, int v, int v1) {
    }

    public static LimitAreaLevel fromValue(int v) {
        switch(v) {
            case 0: {
                return LimitAreaLevel.Warning;
            }
            case 1: {
                return LimitAreaLevel.CanUnlock;
            }
            case 2: {
                return LimitAreaLevel.NoUnlock;
            }
            case 3: {
                return LimitAreaLevel.SpecialWarning;
            }
            case 4: {
                return LimitAreaLevel.InVisible;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static LimitAreaLevel valueOf(String s) {
        return (LimitAreaLevel)Enum.valueOf(LimitAreaLevel.class, s);
    }

    public static LimitAreaLevel[] values() {
        return (LimitAreaLevel[])LimitAreaLevel.jcF.clone();
    }
}

