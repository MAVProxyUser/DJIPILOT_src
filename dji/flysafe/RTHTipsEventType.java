package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RTHTipsEventType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum RTHTipsEventType Cross;
    public static final enum RTHTipsEventType NearBy;
    private static final RTHTipsEventType[] jcJ;
    private final int value;

    static {
    }

    private RTHTipsEventType(String s, int v, int v1) {
    }

    public static RTHTipsEventType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static RTHTipsEventType valueOf(String s) {
    }

    public static RTHTipsEventType[] values() {
    }
}

