package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HeadingMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum HeadingMode Auto;
    public static final enum HeadingMode ControlledByRemoteController;
    public static final enum HeadingMode TowardPointOfInterest;
    public static final enum HeadingMode UsingInitialDirection;
    public static final enum HeadingMode UsingWaypointHeading;
    private static final HeadingMode[] nhh;
    private final int value;

    static {
    }

    private HeadingMode(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static HeadingMode fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static HeadingMode valueOf(String s) {
        return (HeadingMode)Enum.valueOf(HeadingMode.class, s);
    }

    public static HeadingMode[] values() {
        return (HeadingMode[])HeadingMode.nhh.clone();
    }
}

