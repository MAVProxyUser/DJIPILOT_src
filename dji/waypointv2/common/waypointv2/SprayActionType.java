package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SprayActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum SprayActionType AutoSpray;
    public static final enum SprayActionType SprayActionTypeUnknown;
    private static final SprayActionType[] nhA;
    private final int value;

    static {
    }

    private SprayActionType(String s, int v, int v1) {
    }

    public static SprayActionType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static SprayActionType valueOf(String s) {
    }

    public static SprayActionType[] values() {
        return (SprayActionType[])SprayActionType.nhA.clone();
    }
}

