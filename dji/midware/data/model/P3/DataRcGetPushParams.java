package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushParams extends DataBase {
    public static final int MAX_CHANNEL;
    public static final int MIDDLE_VALUE;
    public static final int MIN_CHANNEL;
    private static DataRcGetPushParams instance;

    static {
    }

    public DataRcGetPushParams() {
    }

    public DataRcGetPushParams(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAileron() {
    }

    public int getBa() {
    }

    public int getBandWidth() {
    }

    public int getBb() {
    }

    public int getBc() {
    }

    public int getBd() {
    }

    public int getBe() {
        return ((int)(((Integer)this.get(16, 1, Integer.class)))) >> 6 & 1;
    }

    public int getBf() {
        return ((int)(((Integer)this.get(16, 1, Integer.class)))) >> 7 & 1;
    }

    public int getBg() {
    }

    public int getBh() {
        return ((int)(((Integer)this.get(17, 1, Integer.class)))) >> 1 & 1;
    }

    public int getCa() {
    }

    public int getCe() {
    }

    public int getCendenceCustom3() {
        return ((int)(((Integer)this.get(16, 1, Integer.class)))) & 1;
    }

    public int getCendenceCustom4() {
    }

    public int getCm() {
    }

    public int getCs() {
    }

    public int getCustom1() {
    }

    public int getCustom2() {
    }

    public int getCustom3() {
    }

    public int getCustom4() {
        return ((int)(((Integer)this.get(12, 1, Integer.class)))) >> 1 & 1;
    }

    public int getDialOffset() {
    }

    public int getElevator() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public boolean getFootStool() {
    }

    public int getGyroValue() {
    }

    public static DataRcGetPushParams getInstance() {
    }

    public int getLeftLeverValue() {
        return (int)(((Integer)this.get(22, 2, Integer.class)));
    }

    public int getMenu() {
    }

    public int getMode() {
    }

    public boolean getPlayBackStatus() {
    }

    public int getPlayback() {
    }

    public boolean getRecordStatus() {
    }

    public byte[] getResource() {
    }

    public int getRightGyroValue() {
    }

    public int getRightGyroValueForRM500() {
        return (int)(((Integer)this.get(13, 2, Integer.class)));
    }

    public int getRightGyroValuePM430() {
    }

    public int getRightGyroValueV1() {
    }

    public int getRightLeverValue() {
    }

    public int getRudder() {
    }

    public boolean getShutterStatus() {
    }

    public int getThrottle() {
        return (int)(((Integer)this.get(4, 2, Integer.class)));
    }

    public int getWheelClickStatus() {
    }

    public boolean isDialBtnDown() {
        return (((int)(((Integer)this.get(10, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isDialChanged() {
    }

    public boolean isDialPositive() {
    }

    public boolean isGettedGimbalControl() {
    }

    public boolean isGoHomeButtonPressed() {
    }
}

