package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OcuSyncBandwidth extends Enum {
    private static final OcuSyncBandwidth[] $VALUES;
    public static final enum OcuSyncBandwidth Bandwidth10MHz;
    public static final enum OcuSyncBandwidth Bandwidth20MHz;
    public static final enum OcuSyncBandwidth Bandwidth40MHZ;
    public static final enum OcuSyncBandwidth Unknown;
    private int value;

    static {
        OcuSyncBandwidth.Bandwidth20MHz = new OcuSyncBandwidth("Bandwidth20MHz", 0, 0);
        OcuSyncBandwidth.Bandwidth10MHz = new OcuSyncBandwidth("Bandwidth10MHz", 1, 1);
        OcuSyncBandwidth.Bandwidth40MHZ = new OcuSyncBandwidth("Bandwidth40MHZ", 2, 2);
        OcuSyncBandwidth.Unknown = new OcuSyncBandwidth("Unknown", 3, 0xFF);
        OcuSyncBandwidth.$VALUES = new OcuSyncBandwidth[]{OcuSyncBandwidth.Bandwidth20MHz, OcuSyncBandwidth.Bandwidth10MHz, OcuSyncBandwidth.Bandwidth40MHZ, OcuSyncBandwidth.Unknown};
    }

    private OcuSyncBandwidth(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static OcuSyncBandwidth find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static OcuSyncBandwidth valueOf(String s) {
    }

    public static OcuSyncBandwidth[] values() {
        return (OcuSyncBandwidth[])OcuSyncBandwidth.$VALUES.clone();
    }
}

