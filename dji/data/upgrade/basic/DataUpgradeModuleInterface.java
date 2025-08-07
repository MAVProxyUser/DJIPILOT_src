package dji.data.upgrade.basic;

import dji.data.upgrade.interfaces.DJIDataUpgradeListener;

public interface DataUpgradeModuleInterface {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpgradeCheckAllFinish extends Enum {
        public static final enum DataUpgradeCheckAllFinish TRUE;
        private static final DataUpgradeCheckAllFinish[] iTE;

        static {
        }

        private DataUpgradeCheckAllFinish(String s, int v) {
            super(s, v);
        }

        public static DataUpgradeCheckAllFinish valueOf(String s) {
        }

        public static DataUpgradeCheckAllFinish[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TypeDataUpgrade extends Enum {
        public static final enum TypeDataUpgrade APP_CIRCLE_OLD;
        public static final enum TypeDataUpgrade APP_POLYGON_LOCAL;
        public static final enum TypeDataUpgrade REMOTE;
        private static final TypeDataUpgrade[] iTF;

        static {
            TypeDataUpgrade.APP_POLYGON_LOCAL = new TypeDataUpgrade("APP_POLYGON_LOCAL", 0);
            TypeDataUpgrade.REMOTE = new TypeDataUpgrade("REMOTE", 1);
            TypeDataUpgrade.APP_CIRCLE_OLD = new TypeDataUpgrade("APP_CIRCLE_OLD", 2);
            TypeDataUpgrade.iTF = new TypeDataUpgrade[]{TypeDataUpgrade.APP_POLYGON_LOCAL, TypeDataUpgrade.REMOTE, TypeDataUpgrade.APP_CIRCLE_OLD};
        }

        private TypeDataUpgrade(String s, int v) {
        }

        public static TypeDataUpgrade valueOf(String s) {
        }

        public static TypeDataUpgrade[] values() {
        }
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, DJIDataUpgradeListener arg2);

    void bHL();

    boolean cNK();

    boolean cNM();

    void cNR();

    void cNS();

    void onSuccess();
}

