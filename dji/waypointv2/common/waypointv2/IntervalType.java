package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IntervalType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum IntervalType IntervalTypeDistance;
    public static final enum IntervalType IntervalTypeTime;
    public static final enum IntervalType IntervalTypeUnknown;
    private static final IntervalType[] nhx;
    private final int value;

    static {
        IntervalType.IntervalTypeUnknown = new IntervalType("IntervalTypeUnknown", 0, 0);
        IntervalType.IntervalTypeTime = new IntervalType("IntervalTypeTime", 1, 1);
        IntervalType.IntervalTypeDistance = new IntervalType("IntervalTypeDistance", 2, 2);
        IntervalType.nhx = new IntervalType[]{IntervalType.IntervalTypeUnknown, IntervalType.IntervalTypeTime, IntervalType.IntervalTypeDistance};
        IntervalType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(IntervalType.class);
    }

    private IntervalType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static IntervalType fromValue(int v) {
        switch(v) {
            case 0: {
                return IntervalType.IntervalTypeUnknown;
            }
            case 1: {
                return IntervalType.IntervalTypeTime;
            }
            case 2: {
                return IntervalType.IntervalTypeDistance;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static IntervalType valueOf(String s) {
        return (IntervalType)Enum.valueOf(IntervalType.class, s);
    }

    public static IntervalType[] values() {
    }
}

