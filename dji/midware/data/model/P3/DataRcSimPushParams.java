package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcSimPushParams extends DataBase {
    public static final int MAX_VALUE;
    public static final int MID_VALUE;
    public static final int MIN_VALUE;
    private static DataRcSimPushParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAileron() {
    }

    private int getData(int v, int v1) {
    }

    public int getElevator() {
        return this.getData(2, 2);
    }

    public static DataRcSimPushParams getInstance() {
    }

    public int getRudder() {
        return this.getData(6, 2);
    }

    public int getThrottle() {
    }
}

