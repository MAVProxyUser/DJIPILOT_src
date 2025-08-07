package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.DJIDeviceUtils;
import java.util.Date;

public class DataSmartBatteryGetStaticData extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SmartBatteryType extends Enum {
        private static final SmartBatteryType[] $VALUES;
        public static final enum SmartBatteryType MgBattery;
        public static final enum SmartBatteryType Others;
        public static final enum SmartBatteryType PM430Battery;
        public static final enum SmartBatteryType TB50Battery;
        public static final enum SmartBatteryType TB55Battery;
        int id;

        static {
        }

        private SmartBatteryType(String s, int v, int v1) {
        }

        public static SmartBatteryType find(int v) {
        }

        public static SmartBatteryType valueOf(String s) {
            return (SmartBatteryType)Enum.valueOf(SmartBatteryType.class, s);
        }

        public static SmartBatteryType[] values() {
        }
    }

    private int index;
    private static DataSmartBatteryGetStaticData mInstance;

    static {
    }

    public DataSmartBatteryGetStaticData() {
        this.index = 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getAppVer() {
    }

    public String getBoardProvider() {
    }

    public String getCellProvider() {
    }

    public int getCycleTimes() {
    }

    public long getDesignCapacity() {
    }

    public int getDesignVoltage() {
    }

    public String getDeviceName() {
        return this.get(26, 5);
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetStaticData getInstance() {
    }

    public long getLifePercent() {
        return (long)(((Long)this.get(39, 1, Long.class)));
    }

    public long getLoaderVer() {
        return (long)(((Long)this.get(0x1F, 4, Long.class)));
    }

    public Date getProductionCDate() {
        return DJIDeviceUtils.Si(this.getProductionDate());
    }

    private int getProductionDate() {
    }

    public int getResult() {
    }

    public int getSerialNumber() {
    }

    public long getType() {
    }

    public DataSmartBatteryGetStaticData setIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

