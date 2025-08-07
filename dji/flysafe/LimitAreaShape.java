package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LimitAreaShape extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum LimitAreaShape Circle;
    public static final enum LimitAreaShape Polygon;
    public static final enum LimitAreaShape Virtual;
    private static final LimitAreaShape[] jcG;
    private final int value;

    static {
    }

    private LimitAreaShape(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LimitAreaShape fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static LimitAreaShape valueOf(String s) {
    }

    public static LimitAreaShape[] values() {
    }
}

