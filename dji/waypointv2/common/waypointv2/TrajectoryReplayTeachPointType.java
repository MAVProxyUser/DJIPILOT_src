package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayTeachPointType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum TrajectoryReplayTeachPointType Normal;
    public static final enum TrajectoryReplayTeachPointType PrecisionTakePhoto;
    public static final enum TrajectoryReplayTeachPointType TakePhoto;
    private static final TrajectoryReplayTeachPointType[] nhD;
    private final int value;

    static {
    }

    private TrajectoryReplayTeachPointType(String s, int v, int v1) {
    }

    public static TrajectoryReplayTeachPointType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static TrajectoryReplayTeachPointType valueOf(String s) {
    }

    public static TrajectoryReplayTeachPointType[] values() {
    }
}

