package com.amap.api.location;

public class AMapLocationQualityReport implements Cloneable {
    public static final int GPS_STATUS_MODE_SAVING;
    public static final int GPS_STATUS_NOGPSPERMISSION;
    public static final int GPS_STATUS_NOGPSPROVIDER;
    public static final int GPS_STATUS_OFF;
    public static final int GPS_STATUS_OK;
    AMapLocationMode a;
    private boolean b;
    private int c;
    private int d;
    private String e;
    private long f;
    private boolean g;

    protected AMapLocationQualityReport clone() {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
    }

    public String getAdviseMessage() {
    }

    public int getGPSSatellites() {
    }

    public int getGPSStatus() {
    }

    public long getNetUseTime() {
    }

    public String getNetworkType() {
    }

    public boolean isInstalledHighDangerMockApp() {
    }

    public boolean isWifiAble() {
    }

    public void setGPSSatellites(int v) {
    }

    public void setGpsStatus(int v) {
    }

    public void setInstallHighDangerMockApp(boolean z) {
    }

    public void setLocationMode(AMapLocationMode aMapLocationClientOption$AMapLocationMode0) {
    }

    public void setNetUseTime(long v) {
    }

    public void setNetworkType(String s) {
    }

    public void setWifiAble(boolean z) {
    }
}

