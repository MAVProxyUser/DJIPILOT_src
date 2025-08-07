package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.data.packages.P3.Pack;

public class Data1860GetPushCheckStatus extends DJICommonDataBase {
    private static Data1860GetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDeviceSubType() {
    }

    public static Data1860GetPushCheckStatus getInstance() {
    }

    public int getStatus() {
    }

    public int getThermalZone() {
    }

    public boolean hasException(boolean z) {
    }

    public boolean isBatteryReleased() {
    }

    public boolean isCPLDI2CAbnormal() {
    }

    public boolean isCameraDisconnected() {
    }

    public boolean isCameraMIPIAbnormal() {
    }

    public boolean isCameraUSBAbnormal() {
    }

    public boolean isHPIAbnormal() {
    }

    public boolean isInnerAbnormal() {
    }

    public boolean isMCUARTAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 0x80000) != 0;
    }

    public boolean isMCUSBAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 0x70000) != 0;
    }

    public boolean isRebootStatusAbnormal() {
    }

    public boolean isSwaveUARTAbnormal() {
    }

    public boolean isSystemStoreAbnormal() {
    }

    public boolean isSystemUpgradeAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 4) != 0;
    }

    public boolean isThermalAbnormal() {
    }

    public boolean isThreadMonitorAbnormal() {
    }

    public boolean isUSBHubAbnormal() {
    }

    public boolean isUSBOTGAbnormal() {
    }

    public boolean isVideoEncodeAbnormal() {
    }

    public boolean isVisualSPIAbnormal() {
    }

    public boolean isVisualUSBAbnormal() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

