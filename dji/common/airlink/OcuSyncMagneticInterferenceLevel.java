package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OcuSyncMagneticInterferenceLevel extends Enum {
    public interface Callback {
        void onUpdate(OcuSyncMagneticInterferenceLevel arg1);
    }

    private static final OcuSyncMagneticInterferenceLevel[] $VALUES;
    public static final enum OcuSyncMagneticInterferenceLevel HIGH;
    public static final enum OcuSyncMagneticInterferenceLevel LOW;
    public static final enum OcuSyncMagneticInterferenceLevel MEDIUM;
    public static final enum OcuSyncMagneticInterferenceLevel NONE;
    public static final enum OcuSyncMagneticInterferenceLevel UNKNOWN;
    private int value;

    static {
    }

    private OcuSyncMagneticInterferenceLevel(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static OcuSyncMagneticInterferenceLevel find(int v) {
    }

    public int value() {
    }

    public static OcuSyncMagneticInterferenceLevel valueOf(String s) {
    }

    public static OcuSyncMagneticInterferenceLevel[] values() {
    }
}

