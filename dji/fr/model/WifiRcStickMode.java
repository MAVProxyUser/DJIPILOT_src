package dji.fr.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WifiRcStickMode extends Enum {
    public static final enum WifiRcStickMode AMERICAN;
    public static final enum WifiRcStickMode CHINESE;
    public static final enum WifiRcStickMode JAPANESE;
    private static final WifiRcStickMode[] jeu;

    static {
    }

    private WifiRcStickMode(String s, int v) {
    }

    public static WifiRcStickMode valueOf(String s) {
        return (WifiRcStickMode)Enum.valueOf(WifiRcStickMode.class, s);
    }

    public static WifiRcStickMode[] values() {
    }
}

