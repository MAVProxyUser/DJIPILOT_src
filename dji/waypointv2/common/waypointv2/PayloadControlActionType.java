package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PayloadControlActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum PayloadControlActionType Operating;
    public static final enum PayloadControlActionType PayloadControlActionTypeUnknown;
    private static final PayloadControlActionType[] nhz;
    private final int value;

    static {
        PayloadControlActionType.PayloadControlActionTypeUnknown = new PayloadControlActionType("PayloadControlActionTypeUnknown", 0, 0);
        PayloadControlActionType.Operating = new PayloadControlActionType("Operating", 1, 1);
        PayloadControlActionType.nhz = new PayloadControlActionType[]{PayloadControlActionType.PayloadControlActionTypeUnknown, PayloadControlActionType.Operating};
        PayloadControlActionType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(PayloadControlActionType.class);
    }

    private PayloadControlActionType(String s, int v, int v1) {
    }

    public static PayloadControlActionType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static PayloadControlActionType valueOf(String s) {
    }

    public static PayloadControlActionType[] values() {
    }
}

