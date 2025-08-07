package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetDeviceSerialNumber extends DataAbstractGetPushActiveStatus implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SerialNumberType extends Enum {
        private static final SerialNumberType[] $VALUES;
        public static final enum SerialNumberType BoardNum;
        public static final enum SerialNumberType ChipId;
        public static final enum SerialNumberType ModuleNum;
        public static final enum SerialNumberType ProductNum;
        byte data;

        static {
            SerialNumberType.BoardNum = new SerialNumberType("BoardNum", 0, 1);
            SerialNumberType.ChipId = new SerialNumberType("ChipId", 1, 2);
            SerialNumberType.ModuleNum = new SerialNumberType("ModuleNum", 2, 3);
            SerialNumberType.ProductNum = new SerialNumberType("ProductNum", 3, 4);
            SerialNumberType.$VALUES = new SerialNumberType[]{SerialNumberType.BoardNum, SerialNumberType.ChipId, SerialNumberType.ModuleNum, SerialNumberType.ProductNum};
        }

        private SerialNumberType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static SerialNumberType valueOf(String s) {
        }

        public static SerialNumberType[] values() {
        }
    }

    private DeviceType mDeviceType;
    private SerialNumberType mSerialNumberType;

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void doPack() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public String getRevertSn(int v, int v1) {
    }

    public String getSerialNum() {
    }

    public DataCommonGetDeviceSerialNumber setDeviceType(DeviceType deviceType0) {
        this.mDeviceType = deviceType0;
        return this;
    }

    public DataCommonGetDeviceSerialNumber setSerialNumberType(SerialNumberType dataCommonGetDeviceSerialNumber$SerialNumberType0) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus, dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

