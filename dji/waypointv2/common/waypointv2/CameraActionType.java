package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum CameraActionType CameraActionTypeUnknown;
    public static final enum CameraActionType CustomName;
    public static final enum CameraActionType Focus;
    public static final enum CameraActionType ShootSinglePhoto;
    public static final enum CameraActionType StartRecordVideo;
    public static final enum CameraActionType StopRecordVideo;
    public static final enum CameraActionType ZoomLength;
    private static final CameraActionType[] nhs;
    private final int value;

    static {
        CameraActionType.CameraActionTypeUnknown = new CameraActionType("CameraActionTypeUnknown", 0, 0);
        CameraActionType.ShootSinglePhoto = new CameraActionType("ShootSinglePhoto", 1, 1);
        CameraActionType.StartRecordVideo = new CameraActionType("StartRecordVideo", 2, 2);
        CameraActionType.StopRecordVideo = new CameraActionType("StopRecordVideo", 3, 3);
        CameraActionType.Focus = new CameraActionType("Focus", 4, 4);
        CameraActionType.ZoomLength = new CameraActionType("ZoomLength", 5, 5);
        CameraActionType.CustomName = new CameraActionType("CustomName", 6, 6);
        CameraActionType.nhs = new CameraActionType[]{CameraActionType.CameraActionTypeUnknown, CameraActionType.ShootSinglePhoto, CameraActionType.StartRecordVideo, CameraActionType.StopRecordVideo, CameraActionType.Focus, CameraActionType.ZoomLength, CameraActionType.CustomName};
        CameraActionType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(CameraActionType.class);
    }

    private CameraActionType(String s, int v, int v1) {
    }

    public static CameraActionType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static CameraActionType valueOf(String s) {
    }

    public static CameraActionType[] values() {
    }
}

