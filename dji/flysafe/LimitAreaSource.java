package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LimitAreaSource extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum LimitAreaSource Airmap;
    public static final enum LimitAreaSource DJISourceOne;
    public static final enum LimitAreaSource DJISourceTwo;
    private static final LimitAreaSource[] jcH;
    private final int value;

    static {
    }

    private LimitAreaSource(String s, int v, int v1) {
    }

    public static LimitAreaSource fromValue(int v) {
        switch(v) {
            case 0: {
                return LimitAreaSource.DJISourceOne;
            }
            case 1: {
                return LimitAreaSource.DJISourceTwo;
            }
            case 2: {
                return LimitAreaSource.Airmap;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static LimitAreaSource valueOf(String s) {
    }

    public static LimitAreaSource[] values() {
        return (LimitAreaSource[])LimitAreaSource.jcH.clone();
    }
}

