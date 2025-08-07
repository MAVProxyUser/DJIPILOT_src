package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WarningEventType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WarningEventType CollisionWithAuthArea;
    public static final enum WarningEventType TakeOffFailedUnderAuthArea;
    public static final enum WarningEventType TakeOffFailedUnderAuthAreaWithoutGPSAndLicense;
    public static final enum WarningEventType TakeOffFailedUnderAuthAreaWithoutLicense;
    public static final enum WarningEventType TakeOffFailedUnderLimitArea;
    public static final enum WarningEventType TakeOffFailedUnderLimitAreaWithGPSOnce;
    public static final enum WarningEventType TakeOffFailedUnderLimitAreaWithoutGPS;
    public static final enum WarningEventType TakeOffFailedWithWhiteList;
    public static final enum WarningEventType TakeOffUnderSpecialWarningArea;
    public static final enum WarningEventType TakeOffWithAuthAreaNearby;
    public static final enum WarningEventType TakeOffWithAuthAreaNearbyWithoutLicense;
    public static final enum WarningEventType TakeOffWithFlySafeAreaNearby;
    public static final enum WarningEventType TakeOffWithLimitAreaNearby;
    public static final enum WarningEventType TakeOffWithLimitHeightAreaNearby;
    private static final WarningEventType[] jcM;
    private final int value;

    static {
    }

    private WarningEventType(String s, int v, int v1) {
    }

    public static WarningEventType fromValue(int v) {
        switch(v) {
            case 0: {
                return WarningEventType.TakeOffFailedUnderLimitArea;
            }
            case 1: {
                return WarningEventType.TakeOffFailedUnderLimitAreaWithoutGPS;
            }
            case 2: {
                return WarningEventType.TakeOffFailedWithWhiteList;
            }
            case 3: {
                return WarningEventType.TakeOffFailedUnderAuthAreaWithoutGPSAndLicense;
            }
            case 4: {
                return WarningEventType.TakeOffFailedUnderAuthAreaWithoutLicense;
            }
            case 5: {
                return WarningEventType.TakeOffFailedUnderAuthArea;
            }
            case 6: {
                return WarningEventType.TakeOffUnderSpecialWarningArea;
            }
            case 7: {
                return WarningEventType.TakeOffWithLimitAreaNearby;
            }
            case 8: {
                return WarningEventType.TakeOffWithLimitHeightAreaNearby;
            }
            case 9: {
                return WarningEventType.TakeOffWithAuthAreaNearbyWithoutLicense;
            }
            case 10: {
                return WarningEventType.TakeOffWithAuthAreaNearby;
            }
            case 11: {
                return WarningEventType.TakeOffWithFlySafeAreaNearby;
            }
            case 12: {
                return WarningEventType.CollisionWithAuthArea;
            }
            case 13: {
                return WarningEventType.TakeOffFailedUnderLimitAreaWithGPSOnce;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WarningEventType valueOf(String s) {
        return (WarningEventType)Enum.valueOf(WarningEventType.class, s);
    }

    public static WarningEventType[] values() {
    }
}

