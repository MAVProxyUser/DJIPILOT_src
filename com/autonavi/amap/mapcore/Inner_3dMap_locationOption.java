package com.autonavi.amap.mapcore;

public class Inner_3dMap_locationOption implements Cloneable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Inner_3dMap_Enum_LocationMode extends Enum {
        private static final Inner_3dMap_Enum_LocationMode[] $VALUES;
        public static final enum Inner_3dMap_Enum_LocationMode Battery_Saving;
        public static final enum Inner_3dMap_Enum_LocationMode Device_Sensors;
        public static final enum Inner_3dMap_Enum_LocationMode Hight_Accuracy;

        static {
            Inner_3dMap_Enum_LocationMode.Battery_Saving = new Inner_3dMap_Enum_LocationMode("Battery_Saving", 0);
            Inner_3dMap_Enum_LocationMode.Device_Sensors = new Inner_3dMap_Enum_LocationMode("Device_Sensors", 1);
            Inner_3dMap_Enum_LocationMode.Hight_Accuracy = new Inner_3dMap_Enum_LocationMode("Hight_Accuracy", 2);
            Inner_3dMap_Enum_LocationMode.$VALUES = new Inner_3dMap_Enum_LocationMode[]{Inner_3dMap_Enum_LocationMode.Battery_Saving, Inner_3dMap_Enum_LocationMode.Device_Sensors, Inner_3dMap_Enum_LocationMode.Hight_Accuracy};
        }

        private Inner_3dMap_Enum_LocationMode(String s, int v) {
        }

        public static Inner_3dMap_Enum_LocationMode valueOf(String s) {
        }

        public static Inner_3dMap_Enum_LocationMode[] values() {
            return (Inner_3dMap_Enum_LocationMode[])Inner_3dMap_Enum_LocationMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Inner_3dMap_Enum_LocationProtocol extends Enum {
        private static final Inner_3dMap_Enum_LocationProtocol[] $VALUES;
        public static final enum Inner_3dMap_Enum_LocationProtocol HTTP;
        public static final enum Inner_3dMap_Enum_LocationProtocol HTTPS;
        private int value;

        static {
            Inner_3dMap_Enum_LocationProtocol.HTTP = new Inner_3dMap_Enum_LocationProtocol("HTTP", 0, 0);
            Inner_3dMap_Enum_LocationProtocol.HTTPS = new Inner_3dMap_Enum_LocationProtocol("HTTPS", 1, 1);
            Inner_3dMap_Enum_LocationProtocol.$VALUES = new Inner_3dMap_Enum_LocationProtocol[]{Inner_3dMap_Enum_LocationProtocol.HTTP, Inner_3dMap_Enum_LocationProtocol.HTTPS};
        }

        private Inner_3dMap_Enum_LocationProtocol(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public final int getValue() {
        }

        public static Inner_3dMap_Enum_LocationProtocol valueOf(String s) {
        }

        public static Inner_3dMap_Enum_LocationProtocol[] values() {
        }
    }

    static String APIKEY;
    private long httpTimeOut;
    private long interval;
    private boolean isGpsFirst;
    private boolean isKillProcess;
    private boolean isLocationCacheEnable;
    private boolean isMockEnable;
    private boolean isNeedAddress;
    private boolean isOffset;
    private boolean isOnceLocation;
    private boolean isOnceLocationLatest;
    private boolean isWifiActiveScan;
    private boolean isWifiScan;
    private boolean lastWifiActiveScan;
    private Inner_3dMap_Enum_LocationMode locationMode;
    private static Inner_3dMap_Enum_LocationProtocol locationProtocol;
    private boolean sensorEnable;

    static {
    }

    private Inner_3dMap_locationOption clone(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    public Inner_3dMap_locationOption clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public static String getAPIKEY() {
    }

    public long getHttpTimeOut() {
    }

    public long getInterval() {
        return this.interval;
    }

    public Inner_3dMap_Enum_LocationMode getLocationMode() {
    }

    public Inner_3dMap_Enum_LocationProtocol getLocationProtocol() {
    }

    public boolean isGpsFirst() {
    }

    public boolean isKillProcess() {
    }

    public boolean isLocationCacheEnable() {
    }

    public boolean isMockEnable() {
    }

    public boolean isNeedAddress() {
    }

    public boolean isOffset() {
    }

    public boolean isOnceLocation() {
    }

    public boolean isOnceLocationLatest() {
        return this.isOnceLocationLatest;
    }

    public boolean isSensorEnable() {
    }

    public boolean isWifiActiveScan() {
    }

    public boolean isWifiScan() {
        return this.isWifiScan;
    }

    public Inner_3dMap_locationOption setGpsFirst(boolean z) {
    }

    public void setHttpTimeOut(long v) {
    }

    public Inner_3dMap_locationOption setInterval(long v) {
    }

    public Inner_3dMap_locationOption setKillProcess(boolean z) {
    }

    public void setLocationCacheEnable(boolean z) {
        this.isLocationCacheEnable = z;
    }

    public Inner_3dMap_locationOption setLocationMode(Inner_3dMap_Enum_LocationMode inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode0) {
    }

    public static void setLocationProtocol(Inner_3dMap_Enum_LocationProtocol inner_3dMap_locationOption$Inner_3dMap_Enum_LocationProtocol0) {
        Inner_3dMap_locationOption.locationProtocol = inner_3dMap_locationOption$Inner_3dMap_Enum_LocationProtocol0;
    }

    public void setMockEnable(boolean z) {
    }

    public Inner_3dMap_locationOption setNeedAddress(boolean z) {
    }

    public Inner_3dMap_locationOption setOffset(boolean z) {
    }

    public Inner_3dMap_locationOption setOnceLocation(boolean z) {
        this.isOnceLocation = z;
        return this;
    }

    public void setOnceLocationLatest(boolean z) {
    }

    public void setSensorEnable(boolean z) {
    }

    public void setWifiActiveScan(boolean z) {
    }

    public void setWifiScan(boolean z) {
    }

    @Override
    public String toString() {
    }
}

