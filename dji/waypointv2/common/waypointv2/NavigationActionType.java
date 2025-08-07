package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NavigationActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum NavigationActionType NavigationActionAccurateShootPhoto;
    public static final enum NavigationActionType NavigationActionUnknown;
    private static final NavigationActionType[] nhy;
    private final int value;

    static {
    }

    private NavigationActionType(String s, int v, int v1) {
    }

    public static NavigationActionType fromValue(int v) {
        switch(v) {
            case 0: {
                return NavigationActionType.NavigationActionUnknown;
            }
            case 1: {
                return NavigationActionType.NavigationActionAccurateShootPhoto;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static NavigationActionType valueOf(String s) {
    }

    public static NavigationActionType[] values() {
    }
}

