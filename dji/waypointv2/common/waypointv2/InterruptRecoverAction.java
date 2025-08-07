package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InterruptRecoverAction extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum InterruptRecoverAction GoBackToCurrentProjectionPoint;
    public static final enum InterruptRecoverAction GoBackToNextNextProjectionPoint;
    public static final enum InterruptRecoverAction GoBackToNextNextWaypointPoint;
    public static final enum InterruptRecoverAction GoBackToNextProjectionPoint;
    public static final enum InterruptRecoverAction GoBackToNextWaypoint;
    public static final enum InterruptRecoverAction GoBackToRecordPoint;
    private static final InterruptRecoverAction[] nhw;
    private final int value;

    static {
    }

    private InterruptRecoverAction(String s, int v, int v1) {
    }

    public static InterruptRecoverAction fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static InterruptRecoverAction valueOf(String s) {
    }

    public static InterruptRecoverAction[] values() {
    }
}

