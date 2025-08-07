package djimrtc.natives.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MetadataMsgIndex extends Enum {
    private static final MetadataMsgIndex[] $VALUES;
    public static final enum MetadataMsgIndex METADATA_MSG_DJI_RT_TARGET_POINT;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_HOME_POINT;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_INHERENT;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_ORDER_ID;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_POS;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_RC_INHERENT;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_RC_POS;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_SPEED_AND_ATTITUDE;
    public static final enum MetadataMsgIndex METADATA_MSG_FLYING_WIND_STATE;
    public static final enum MetadataMsgIndex METADATA_MSG_GIMBAL;
    public static final enum MetadataMsgIndex METADATA_MSG_INDEX_MAX;
    public static final enum MetadataMsgIndex METADATA_MSG_PAYLOAD_INHERENT;
    public static final enum MetadataMsgIndex UNKNOWN;
    private int value;

    static {
    }

    private MetadataMsgIndex(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static MetadataMsgIndex find(int v) {
    }

    public int value() {
    }

    public static MetadataMsgIndex valueOf(String s) {
    }

    public static MetadataMsgIndex[] values() {
    }
}

