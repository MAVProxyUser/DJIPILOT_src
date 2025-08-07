package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraSSDVideoLicense extends Enum {
    private static final CameraSSDVideoLicense[] $VALUES;
    public static final enum CameraSSDVideoLicense LicenseKeyTypeCinemaDNG;
    public static final enum CameraSSDVideoLicense LicenseKeyTypeProRes422HQ;
    public static final enum CameraSSDVideoLicense LicenseKeyTypeProRes4444XQ;
    public static final enum CameraSSDVideoLicense Unknown;
    private int value;

    static {
    }

    private CameraSSDVideoLicense(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static CameraSSDVideoLicense find(int v) {
    }

    public int value() {
    }

    public static CameraSSDVideoLicense valueOf(String s) {
    }

    public static CameraSSDVideoLicense[] values() {
    }
}

