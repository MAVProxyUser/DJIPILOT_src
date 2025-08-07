package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKGetMultiParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RtkGetParam extends Enum {
        private static final RtkGetParam[] $VALUES;
        public static final enum RtkGetParam BS_GPS_LOCATION;
        public static final enum RtkGetParam BS_NAME;
        public static final enum RtkGetParam BS_NEW_GPS_LOCATION;
        public static final enum RtkGetParam BS_SATELLITE_NUM;
        public static final enum RtkGetParam CORS_LOGIN_ACCOUNT;
        public static final enum RtkGetParam CORS_LOGIN_PWD;
        public static final enum RtkGetParam CORS_SERVER_ADDR;
        public static final enum RtkGetParam CORS_SERVER_PORT;
        public static final enum RtkGetParam DEVICE_BATTERY;
        public static final enum RtkGetParam DEVICE_NAME;
        public static final enum RtkGetParam DEVICE_PWD;
        public static final enum RtkGetParam MODE;
        public static final enum RtkGetParam SDR_PAIR;
        public static final enum RtkGetParam SDR_SIGNAL_STRENGTH;
        public static final enum RtkGetParam WIFI_CHANNEL;
        public static final enum RtkGetParam WIFI_PWD;
        public static final enum RtkGetParam WIFI_STATE;
        public static final enum RtkGetParam WIFI_WORK_MODE;
        private final int value;

        static {
        }

        private RtkGetParam(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public int getValue() {
        }

        public static RtkGetParam valueOf(String s) {
        }

        public static RtkGetParam[] values() {
            return (RtkGetParam[])RtkGetParam.$VALUES.clone();
        }
    }

    private int paramId;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getBaseStationLocation() {
    }

    public String getBaseStationName() {
    }

    public int getBaseStationSatelliteCount() {
        return this.getInteger();
    }

    public String getCorsLoginAccount() {
        return this.getString();
    }

    public String getCorsLoginPassword() {
    }

    public String getCorsServerAddress() {
    }

    public String getCorsServerPort() {
    }

    public String getDeviceName() {
    }

    public String getDevicePassword() {
    }

    public int getDeviceRemainingBattery() {
    }

    private int getInteger() {
    }

    public String getNewBaseStationLocation() {
    }

    private int getParamLength() {
    }

    public int getRTKMode() {
    }

    public int getResult() {
    }

    public long getSDRSignalStrength() {
        return (long)(((Long)this.get(1, 10, Long.class)));
    }

    private String getString() {
        return this.get(4, this.getParamLength());
    }

    private String getUTF8() {
        return this.getUTF8(4, this.getParamLength());
    }

    public int getWifiChannel() {
        return this.getInteger();
    }

    public String getWifiPassword() {
    }

    public int getWifiState() {
        return this.getInteger();
    }

    public int getWifiWorkMode() {
    }

    public DataRTKGetMultiParam setParamId(RtkGetParam dataRTKGetMultiParam$RtkGetParam0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

