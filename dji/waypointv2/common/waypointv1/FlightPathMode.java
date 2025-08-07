package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlightPathMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum FlightPathMode Curved;
    public static final enum FlightPathMode Normal;
    private static final FlightPathMode[] nhf;
    private final int value;

    static {
    }

    private FlightPathMode(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static FlightPathMode fromValue(int v) {
        switch(v) {
            case 0: {
                return FlightPathMode.Normal;
            }
            case 1: {
                return FlightPathMode.Curved;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static FlightPathMode valueOf(String s) {
    }

    public static FlightPathMode[] values() {
    }
}

