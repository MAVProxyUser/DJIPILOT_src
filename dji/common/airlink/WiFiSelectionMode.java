package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WiFiSelectionMode extends Enum {
    private static final WiFiSelectionMode[] $VALUES;
    public static final enum WiFiSelectionMode AUTO;
    public static final enum WiFiSelectionMode CUSTOM;

    static {
        WiFiSelectionMode.AUTO = new WiFiSelectionMode("AUTO", 0);
        WiFiSelectionMode.CUSTOM = new WiFiSelectionMode("CUSTOM", 1);
        WiFiSelectionMode.$VALUES = new WiFiSelectionMode[]{WiFiSelectionMode.AUTO, WiFiSelectionMode.CUSTOM};
    }

    private WiFiSelectionMode(String s, int v) {
    }

    public static WiFiSelectionMode valueOf(String s) {
    }

    public static WiFiSelectionMode[] values() {
    }
}

