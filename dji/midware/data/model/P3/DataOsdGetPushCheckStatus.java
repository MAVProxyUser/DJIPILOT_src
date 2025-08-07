package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataOsdGetPushCheckStatus extends DataBase {
    private static DataOsdGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean get58GinitStatus() {
    }

    public boolean getEncryptStatus() {
    }

    public boolean getF330initStatus() {
    }

    public boolean getFPGAinitStatus() {
    }

    public boolean getGPSinitStatus() {
    }

    public static DataOsdGetPushCheckStatus getInstance() {
    }

    public boolean getPowerStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 7 & 1) == 1;
    }

    public boolean getResetStatus() {
    }

    public boolean getStickMiddleStatus() {
    }

    public boolean getTimeoutStatus() {
    }

    public boolean isInHighTemperature() {
    }

    public boolean isOK() {
    }

    public boolean isRCRadioQualityHigh() {
    }

    public boolean isRCRadioQualityLow() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 2 & 1) == 1;
    }

    public boolean isRCRadioQualityMedium() {
    }

    public boolean isSenderRC() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

