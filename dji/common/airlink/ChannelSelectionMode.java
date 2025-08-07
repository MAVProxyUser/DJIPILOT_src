package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ChannelSelectionMode extends Enum {
    private static final ChannelSelectionMode[] $VALUES;
    public static final enum ChannelSelectionMode AUTO;
    public static final enum ChannelSelectionMode MANUAL;
    public static final enum ChannelSelectionMode UNKNOWN;
    private int value;

    static {
    }

    private ChannelSelectionMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static ChannelSelectionMode find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static ChannelSelectionMode valueOf(String s) {
    }

    public static ChannelSelectionMode[] values() {
        return (ChannelSelectionMode[])ChannelSelectionMode.$VALUES.clone();
    }
}

