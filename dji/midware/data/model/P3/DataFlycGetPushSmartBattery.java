package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataFlycGetPushSmartBattery extends DJICommonDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SmartGoHomeStatus extends Enum {
        private static final SmartGoHomeStatus[] $VALUES;
        public static final enum SmartGoHomeStatus GOHOME;
        public static final enum SmartGoHomeStatus GOHOME_ALREADY;
        public static final enum SmartGoHomeStatus NON_GOHOME;
        private byte _value;

        static {
            SmartGoHomeStatus.NON_GOHOME = new SmartGoHomeStatus("NON_GOHOME", 0, 0);
            SmartGoHomeStatus.GOHOME = new SmartGoHomeStatus("GOHOME", 1, 1);
            SmartGoHomeStatus.GOHOME_ALREADY = new SmartGoHomeStatus("GOHOME_ALREADY", 2, 2);
            SmartGoHomeStatus.$VALUES = new SmartGoHomeStatus[]{SmartGoHomeStatus.NON_GOHOME, SmartGoHomeStatus.GOHOME, SmartGoHomeStatus.GOHOME_ALREADY};
        }

        private SmartGoHomeStatus(String s, int v, byte b) {
        }

        public boolean _equals(byte b) {
        }

        public static SmartGoHomeStatus find(byte b) {
        }

        public final byte value() {
        }

        public static SmartGoHomeStatus valueOf(String s) {
        }

        public static SmartGoHomeStatus[] values() {
        }
    }

    public static final int MaskBatteryCellError;
    public static final int MaskBatteryCommunicateError;
    public static final int MaskBatteryDangerous;
    public static final int MaskBatteryDangerousWarning;
    public static final int MaskBatteryFakeSingleBattery;
    public static final int MaskBatteryFirstChargeNotFull;
    public static final int MaskBatteryLimitOutputMax;
    public static final int MaskBatteryNotReady;
    public static final int MaskBatterySingleBattery;
    public static final int MaskBatteryTempVoltageLow;
    public static final int MaskMainVoltageLowGoHOme;
    public static final int MaskMainVoltageLowLand;
    public static final int MaskSmartBatteryReqGoHome;
    public static final int MaskSmartBatteryReqLand;
    public static final int MaskUserBatteryReqGoHome;
    public static final int MaskUserBatteryReqLand;
    public static final int MaskVoltageLowNeedLand;
    private static DataFlycGetPushSmartBattery instance;

    static {
    }

    public DataFlycGetPushSmartBattery() {
    }

    public DataFlycGetPushSmartBattery(boolean z) {
        super(z);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBattery() {
    }

    public int getBatteryPercent() {
    }

    public int getGoHomeBattery() {
    }

    public int getGoHomeCountDown() {
        return (int)(((Integer)this.get(23, 1, Integer.class)));
    }

    public SmartGoHomeStatus getGoHomeStatus() {
    }

    public int getGoHomeTime() {
    }

    public static DataFlycGetPushSmartBattery getInstance() {
    }

    public boolean getIsFakeSingleBatteryMode() {
    }

    public boolean getIsSingleBatteryMode() {
    }

    public int getLandBattery() {
    }

    public int getLandTime() {
    }

    public int getLowWarning() {
    }

    public boolean getLowWarningGoHome() {
    }

    public float getSafeFlyRadius() {
    }

    public int getSeriousLowWarning() {
    }

    public boolean getSeriousLowWarningLanding() {
    }

    public int getStatus() {
    }

    public int getUsefulTime() {
    }

    public int getVoltage() {
        return (int)(((Integer)this.get(24, 2, Integer.class)));
    }

    public int getVoltagePercent() {
    }

    public float getVolumeComsume() {
    }

    public boolean isFirstChargeNotFull() {
    }
}

