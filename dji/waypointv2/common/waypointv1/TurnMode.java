package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TurnMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum TurnMode Clockwise;
    public static final enum TurnMode CounterClockwise;
    private static final TurnMode[] nhi;
    private final int value;

    static {
    }

    private TurnMode(String s, int v, int v1) {
    }

    public static TurnMode fromValue(int v) {
        switch(v) {
            case 0: {
                return TurnMode.Clockwise;
            }
            case 1: {
                return TurnMode.CounterClockwise;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static TurnMode valueOf(String s) {
    }

    public static TurnMode[] values() {
        return (TurnMode[])TurnMode.nhi.clone();
    }
}

