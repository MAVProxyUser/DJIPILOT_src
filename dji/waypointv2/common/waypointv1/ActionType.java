package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum ActionType RotateAircraft;
    public static final enum ActionType RotateGimbalPitch;
    public static final enum ActionType ShootPhoto;
    public static final enum ActionType StartRecord;
    public static final enum ActionType Stay;
    public static final enum ActionType StopRecord;
    private static final ActionType[] nhd;
    private final int value;

    static {
    }

    private ActionType(String s, int v, int v1) {
    }

    public static ActionType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static ActionType valueOf(String s) {
    }

    public static ActionType[] values() {
    }
}

