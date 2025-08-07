package dji.internal.rtk.GNSS;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SatSystem extends Enum {
    public static final enum SatSystem BDS;
    public static final enum SatSystem GALILEO;
    public static final enum SatSystem GLONASS;
    public static final enum SatSystem GPS;
    public static final enum SatSystem QZSS;
    public static final enum SatSystem SBAS;
    public final char charCode;
    public static final int count;
    private static final SatSystem[] jJc;
    public final int max1Id;
    public final int max2Id;
    public final int min1Id;
    public final int min2Id;
    public final int numSats;
    public final String threeLetterName;

    static {
    }

    private SatSystem(String s, int v, int v1, int v2, int v3, int v4, int v5, String s1, char c) {
    }

    private SatSystem(String s, int v, int v1, int v2, int v3, int v4, String s1, char c) {
    }

    private SatSystem(String s, int v, int v1, int v2, int v3, String s1, char c) {
    }

    private SatSystem(String s, int v, int v1, int v2, String s1, char c) {
    }

    public static SatSystem byCharCode(char c) {
        SatSystem[] arr_satSystem = SatSystem.values();
        for(int v = 0; v < arr_satSystem.length; ++v) {
            SatSystem satSystem0 = arr_satSystem[v];
            if(satSystem0.charCode == c) {
                return satSystem0;
            }
        }
        return null;
    }

    public static SatSystem byId(int v) {
    }

    public boolean hasId(int v) {
    }

    public int idToIndex(int v) {
    }

    public int indexToId(int v) {
    }

    public static boolean isValidId(short v) {
    }

    public int numSats() {
    }

    public static SatSystem valueOf(String s) {
    }

    public static SatSystem[] values() {
    }
}

