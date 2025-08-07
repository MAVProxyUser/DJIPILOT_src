package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PairingState extends Enum {
    private static final PairingState[] $VALUES;
    public static final enum PairingState PAIRED;
    public static final enum PairingState PAIRING;
    public static final enum PairingState UNKNOWN;
    public static final enum PairingState UNPAIRED;
    private int value;

    static {
        PairingState.UNPAIRED = new PairingState("UNPAIRED", 0, 0);
        PairingState.PAIRING = new PairingState("PAIRING", 1, 1);
        PairingState.PAIRED = new PairingState("PAIRED", 2, 2);
        PairingState.UNKNOWN = new PairingState("UNKNOWN", 3, 0xFF);
        PairingState.$VALUES = new PairingState[]{PairingState.UNPAIRED, PairingState.PAIRING, PairingState.PAIRED, PairingState.UNKNOWN};
    }

    private PairingState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
    }

    public static PairingState find(int v) {
        PairingState pairingState0 = PairingState.UNKNOWN;
        for(int v1 = 0; v1 < PairingState.values().length; ++v1) {
            if(PairingState.values()[v1]._equals(v)) {
                return PairingState.values()[v1];
            }
        }
        return pairingState0;
    }

    public int value() {
    }

    public static PairingState valueOf(String s) {
    }

    public static PairingState[] values() {
    }
}

