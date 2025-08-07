package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushGpsSnr extends DataBase {
    public static final int MAX_LENGTH;
    private static DataFlycGetPushGpsSnr instance;
    private final int[] mGlonassSnr;
    private final int[] mSnrValue;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getGlonassSnrUsed() {
    }

    public int[] getGlonassValues() {
    }

    public static DataFlycGetPushGpsSnr getInstance() {
    }

    public int getSnrUsed() {
    }

    public int[] getSnrValues() {
    }
}

