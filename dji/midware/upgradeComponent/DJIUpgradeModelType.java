package dji.midware.upgradeComponent;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIUpgradeModelType extends Enum {
    private static final DJIUpgradeModelType[] $VALUES;
    public static final enum DJIUpgradeModelType KumquatL;
    public static final enum DJIUpgradeModelType KumquatX;
    public static final enum DJIUpgradeModelType MammothAC;
    public static final enum DJIUpgradeModelType Orange;
    public static final enum DJIUpgradeModelType PM410;
    public static final enum DJIUpgradeModelType PM430AC;
    public static final enum DJIUpgradeModelType PM430BatteryBox;
    public static final enum DJIUpgradeModelType PM430DRTK;
    public static final enum DJIUpgradeModelType PM430RC;
    public static final enum DJIUpgradeModelType PM930;
    public static final enum DJIUpgradeModelType RC001;
    public static final enum DJIUpgradeModelType RC002;
    public static final enum DJIUpgradeModelType RC003;
    public static final enum DJIUpgradeModelType RCP4PSDR;
    public static final enum DJIUpgradeModelType RCP4PSDRScreen;
    public static final enum DJIUpgradeModelType TomatoAdvanced;
    public static final enum DJIUpgradeModelType TomatoPro;
    public static final enum DJIUpgradeModelType TomatoProSDR;
    public static final enum DJIUpgradeModelType TomatoX;
    public static final enum DJIUpgradeModelType Unknown;
    public static final enum DJIUpgradeModelType WM160AC;
    public static final enum DJIUpgradeModelType WM160RC;
    public static final enum DJIUpgradeModelType WM230AC;
    public static final enum DJIUpgradeModelType WM230RC;
    public static final enum DJIUpgradeModelType WM240AC;
    public static final enum DJIUpgradeModelType WM240RC;
    public static final enum DJIUpgradeModelType WM240RCPigeon;
    public static final enum DJIUpgradeModelType WM245AC;
    public static final enum DJIUpgradeModelType WM245RC;
    public static final enum DJIUpgradeModelType WM245RCPigeon;
    public static final enum DJIUpgradeModelType WM246AC;
    private int value;

    static {
    }

    private DJIUpgradeModelType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DJIUpgradeModelType getDJIUpgradeModelTypeFromDroneInfo(String s) {
    }

    public static DJIUpgradeModelType getDJIUpgradeModelTypeFromRCInfo(String s) {
    }

    public static DJIUpgradeModelType valueOf(String s) {
    }

    public static DJIUpgradeModelType[] values() {
    }
}

