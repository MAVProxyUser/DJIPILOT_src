package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.data.packages.P3.Pack;

public class Data2100GetPushCheckStatus extends DJICommonDataBase {
    private static Data2100GetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean doesBottomTofHaveCalibrationError() {
    }

    public static Data2100GetPushCheckStatus getInstance() {
    }

    public boolean hasException() {
    }

    public boolean hasVisionError() {
    }

    public boolean is1860UsbAbnormal() {
    }

    public boolean isAutoExpAbnormal() {
    }

    public boolean isAvoidanceAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 0x800000) != 0;
    }

    public boolean isBackSightDemarkAbnormal() {
    }

    public boolean isBackSightLeftAbnormal() {
    }

    public boolean isBackSightRightAbnormal() {
    }

    public boolean isCPLDConnAbnormal() {
    }

    public boolean isDepthImageAbnormal() {
    }

    public boolean isDownSightDemarkAbnormal() {
    }

    public boolean isDownSightLeftAbnormal() {
    }

    public boolean isDownSightRightAbnormal() {
    }

    public boolean isDownUltraTOFAbnormal() {
    }

    public boolean isEasySelfCalResult() {
    }

    public boolean isForeSightDemarkAbnormal() {
    }

    public boolean isForeSightLeftAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 4) != 0;
    }

    public boolean isForeSightRightAbnormal() {
    }

    public boolean isInnerAbnormal() {
    }

    public boolean isLRTAbnormal() {
    }

    public boolean isMCUARTAbnormal() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 0x20000) != 0;
    }

    public boolean isMCUARTSendAbnormal() {
    }

    public boolean isObstacleDetectedFromLeft() {
    }

    public boolean isObstacleDetectedFromRight() {
    }

    public boolean isPropellerCover() {
    }

    public boolean isStoreAbnormal() {
    }

    public boolean isSwaveAbnormal() {
    }

    public boolean isUpUltraTOFAbnormal() {
    }

    public boolean isVOAbnormal() {
    }

    public boolean needPcCalibrate() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

