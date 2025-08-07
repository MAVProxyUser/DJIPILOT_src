package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PairingDevice extends Enum {
    private static final PairingDevice[] $VALUES;
    public static final enum PairingDevice AIRCRAFT;
    public static final enum PairingDevice RTK_BASE_STATION;
    public static final enum PairingDevice UNKONWN;
    private int value;

    static {
    }

    private PairingDevice(String s, int v, int v1) {
    }

    private boolean equals(int v) {
    }

    public static PairingDevice find(int v) {
        PairingDevice[] arr_pairingDevice = PairingDevice.values();
        for(int v1 = 0; v1 < arr_pairingDevice.length; ++v1) {
            PairingDevice pairingDevice0 = arr_pairingDevice[v1];
            if(pairingDevice0.equals(v)) {
                return pairingDevice0;
            }
        }
        return PairingDevice.UNKONWN;
    }

    public int value() {
    }

    public static PairingDevice valueOf(String s) {
        return (PairingDevice)Enum.valueOf(PairingDevice.class, s);
    }

    public static PairingDevice[] values() {
    }
}

