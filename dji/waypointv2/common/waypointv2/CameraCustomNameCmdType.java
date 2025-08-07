package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraCustomNameCmdType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum CameraCustomNameCmdType CameraCustomNameCmdTypeUnknown;
    public static final enum CameraCustomNameCmdType CustomDirectoryName;
    public static final enum CameraCustomNameCmdType CustomFileName;
    private static final CameraCustomNameCmdType[] nht;
    private final int value;

    static {
    }

    private CameraCustomNameCmdType(String s, int v, int v1) {
    }

    public static CameraCustomNameCmdType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static CameraCustomNameCmdType valueOf(String s) {
    }

    public static CameraCustomNameCmdType[] values() {
    }
}

