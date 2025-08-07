package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataSmartBatteryGetPushCellVoltage;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;

public class FlightRecordSmartBatteryGroupModel extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SmartBatteryGroupDataType extends Enum {
        public static final enum SmartBatteryGroupDataType DYNAMIC_INFO;
        public static final enum SmartBatteryGroupDataType OTHER;
        public static final enum SmartBatteryGroupDataType RESERVED;
        public static final enum SmartBatteryGroupDataType SINGLE_VOLTAGE;
        public static final enum SmartBatteryGroupDataType STATIC_INFO;
        private int data;
        private static final SmartBatteryGroupDataType[] jhI;

        static {
        }

        private SmartBatteryGroupDataType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SmartBatteryGroupDataType find(int v) {
        }

        public byte value() {
        }

        public static SmartBatteryGroupDataType valueOf(String s) {
            return (SmartBatteryGroupDataType)Enum.valueOf(SmartBatteryGroupDataType.class, s);
        }

        public static SmartBatteryGroupDataType[] values() {
            return (SmartBatteryGroupDataType[])SmartBatteryGroupDataType.jhI.clone();
        }
    }

    public FlightRecordSmartBatteryGroupModel(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushCellVoltage dataSmartBatteryGetPushCellVoltage0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
        this._recData = new byte[dataSmartBatteryGetStaticData0.getRecDataLen() + 1];
        this._recData[0] = SmartBatteryGroupDataType.STATIC_INFO.value();
        System.arraycopy(dataSmartBatteryGetStaticData0.getRecData(), 0, this._recData, 1, dataSmartBatteryGetStaticData0.getRecDataLen());
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
        return this._recData;
    }
}

