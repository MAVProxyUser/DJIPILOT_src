package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TipsEventType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum TipsEventType CollisionWithAuthAreaWithoutLicense;
    public static final enum TipsEventType CollisionWithGoHomeMode;
    public static final enum TipsEventType CollisionWithLimitArea;
    public static final enum TipsEventType CollisionWithLimitHeightArea;
    public static final enum TipsEventType CollisionWithSmartMode;
    public static final enum TipsEventType CollisionWithSpecialUnlockArea;
    public static final enum TipsEventType TakeOffUnderLimitHeightArea;
    public static final enum TipsEventType TakeOffUnderWarningArea;
    public static final enum TipsEventType TakeOffWithLimitHeightWithoutGPS;
    private static final TipsEventType[] jcL;
    private final int value;

    static {
    }

    private TipsEventType(String s, int v, int v1) {
    }

    public static TipsEventType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static TipsEventType valueOf(String s) {
    }

    public static TipsEventType[] values() {
    }
}

