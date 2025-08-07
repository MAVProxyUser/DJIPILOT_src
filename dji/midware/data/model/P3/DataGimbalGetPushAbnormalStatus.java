package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalGetPushAbnormalStatus extends DataBase {
    private static DataGimbalGetPushAbnormalStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFanDirection() {
    }

    public int getGimbalDirectionWhenVertical() {
    }

    public int getGimbalGravity() {
        return ((int)(((Integer)this.get(3, 1, Integer.class)))) >> 1 & 3;
    }

    public static DataGimbalGetPushAbnormalStatus getInstance() {
    }

    public int getSleepMode() {
    }

    public int getVerticalDirection() {
    }

    public boolean isErrorRecentOrSelfie() {
    }

    public boolean isErrorRecentWhenStartUp() {
    }

    public boolean isGimbalLocked() {
    }

    public boolean isInFlashlight() {
    }

    public boolean isJointLockAfterStartup() {
    }

    public boolean isJointLockWhenStartup() {
    }

    public boolean isMotorProtected() {
    }

    public boolean isPanoReady() {
    }

    public boolean isPhoneOutGimbal() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isPitchLimitedInTracking() {
    }

    public boolean isPitchLocked() {
    }

    public boolean isPortrait() {
    }

    public boolean isRollLocked() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isUpgrading() {
    }

    public boolean isYawLimit() {
    }

    public boolean isYawLimitedInTracking() {
    }

    public boolean isYawLocked() {
    }
}

