package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NFZState extends Enum {
    private static final NFZState[] $VALUES;
    public static final enum NFZState APPROACHING_NO_FLY_ZONE;
    public static final enum NFZState AT_NFZ_HEIGHT_LIMIT;
    public static final enum NFZState AUTO_LANDING_FORCED;
    public static final enum NFZState FLYING_NORMALLY;
    public static final enum NFZState TAKEOFF_PROHIBITED;
    public static final enum NFZState UNDER_LIMIT_FLY_ZONE;
    public static final enum NFZState UNKNOWN_STATE;
    private int data;

    static {
    }

    private NFZState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static NFZState find(int v) {
        NFZState nFZState0 = NFZState.UNKNOWN_STATE;
        for(int v1 = 0; v1 < NFZState.values().length; ++v1) {
            if(NFZState.values()[v1]._equals(v)) {
                return NFZState.values()[v1];
            }
        }
        return nFZState0;
    }

    public int value() {
        return this.data;
    }

    public static NFZState valueOf(String s) {
    }

    public static NFZState[] values() {
    }
}

