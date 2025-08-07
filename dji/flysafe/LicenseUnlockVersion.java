package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LicenseUnlockVersion extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum LicenseUnlockVersion Version2;
    public static final enum LicenseUnlockVersion Version3;
    public static final enum LicenseUnlockVersion VersionUnknown;
    private static final LicenseUnlockVersion[] jcE;
    private final int value;

    static {
    }

    private LicenseUnlockVersion(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LicenseUnlockVersion fromValue(int v) {
        switch(v) {
            case 0: {
                return LicenseUnlockVersion.Version2;
            }
            case 1: {
                return LicenseUnlockVersion.Version3;
            }
            case 0xFF: {
                return LicenseUnlockVersion.VersionUnknown;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static LicenseUnlockVersion valueOf(String s) {
    }

    public static LicenseUnlockVersion[] values() {
    }
}

