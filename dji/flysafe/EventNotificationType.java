package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EventNotificationType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum EventNotificationType ChinaAirportWarningArea;
    public static final enum EventNotificationType FlySafeLimitInfoRecord;
    public static final enum EventNotificationType ShowAreas;
    public static final enum EventNotificationType ShowCDLWarning;
    public static final enum EventNotificationType ShowRTHTips;
    public static final enum EventNotificationType ShowSpecialUnlockArea;
    public static final enum EventNotificationType ShowTips;
    public static final enum EventNotificationType ShowWarning;
    public static final enum EventNotificationType SupervisorRecord;
    public static final enum EventNotificationType UpdateLicenseUnlockVersion;
    public static final enum EventNotificationType V1WhiteListInfoUpdated;
    private static final EventNotificationType[] jcD;
    private final int value;

    static {
        EventNotificationType.ShowWarning = new EventNotificationType("ShowWarning", 0, 0);
        EventNotificationType.ShowTips = new EventNotificationType("ShowTips", 1, 1);
        EventNotificationType.ShowCDLWarning = new EventNotificationType("ShowCDLWarning", 2, 2);
        EventNotificationType.ShowRTHTips = new EventNotificationType("ShowRTHTips", 3, 3);
        EventNotificationType.ShowAreas = new EventNotificationType("ShowAreas", 4, 4);
        EventNotificationType.ShowSpecialUnlockArea = new EventNotificationType("ShowSpecialUnlockArea", 5, 5);
        EventNotificationType.UpdateLicenseUnlockVersion = new EventNotificationType("UpdateLicenseUnlockVersion", 6, 6);
        EventNotificationType.ChinaAirportWarningArea = new EventNotificationType("ChinaAirportWarningArea", 7, 7);
        EventNotificationType.SupervisorRecord = new EventNotificationType("SupervisorRecord", 8, 8);
        EventNotificationType.FlySafeLimitInfoRecord = new EventNotificationType("FlySafeLimitInfoRecord", 9, 9);
        EventNotificationType.V1WhiteListInfoUpdated = new EventNotificationType("V1WhiteListInfoUpdated", 10, 10);
        EventNotificationType.jcD = new EventNotificationType[]{EventNotificationType.ShowWarning, EventNotificationType.ShowTips, EventNotificationType.ShowCDLWarning, EventNotificationType.ShowRTHTips, EventNotificationType.ShowAreas, EventNotificationType.ShowSpecialUnlockArea, EventNotificationType.UpdateLicenseUnlockVersion, EventNotificationType.ChinaAirportWarningArea, EventNotificationType.SupervisorRecord, EventNotificationType.FlySafeLimitInfoRecord, EventNotificationType.V1WhiteListInfoUpdated};
        EventNotificationType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(EventNotificationType.class);
    }

    private EventNotificationType(String s, int v, int v1) {
    }

    public static EventNotificationType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static EventNotificationType valueOf(String s) {
        return (EventNotificationType)Enum.valueOf(EventNotificationType.class, s);
    }

    public static EventNotificationType[] values() {
    }
}

