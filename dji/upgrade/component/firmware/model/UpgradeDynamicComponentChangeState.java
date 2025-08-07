package dji.upgrade.component.firmware.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentChangeState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UpgradeDynamicComponentChangeState extends Enum {
    public static final enum UpgradeDynamicComponentChangeState ADD;
    public static final enum UpgradeDynamicComponentChangeState REMOVE;
    public static final enum UpgradeDynamicComponentChangeState UNKNOWN;
    private static final UpgradeDynamicComponentChangeState[] ncL;

    static {
    }

    private UpgradeDynamicComponentChangeState(String s, int v) {
    }

    public static UpgradeDynamicComponentChangeState getComponentChangeState(UpgradeComponentChangeState nativeObjects$UpgradeComponentChangeState0) {
    }

    public static UpgradeDynamicComponentChangeState valueOf(String s) {
        return (UpgradeDynamicComponentChangeState)Enum.valueOf(UpgradeDynamicComponentChangeState.class, s);
    }

    public static UpgradeDynamicComponentChangeState[] values() {
    }

    class dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState.1 {
        static final int[] ncM;

        static {
            dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState.1.ncM = new int[UpgradeComponentChangeState.values().length];
            try {
                dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState.1.ncM[UpgradeComponentChangeState.Add.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState.1.ncM[UpgradeComponentChangeState.Remove.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState.1.ncM[UpgradeComponentChangeState.Unknown.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

