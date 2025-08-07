package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCenterRTKPushStatus extends DataBase {
    private static DataCenterRTKPushStatus koC;

    static {
    }

    public DataCenterRTKPushStatus(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int drB() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public int drC() {
    }

    public int drD() {
    }

    public int drE() {
    }

    public int drF() {
    }

    public int drG() {
    }

    public int drH() {
    }

    public int drI() {
    }

    public int drJ() {
        return (int)(((Integer)this.get(10, 1, Integer.class)));
    }

    public double drK() {
    }

    public double drL() {
    }

    public double drM() {
    }

    public double drN() {
    }

    public float drO() {
    }

    public float drP() {
    }

    public int drQ() {
    }

    public boolean drR() {
        return ((int)(((Integer)this.get(56, 1, Integer.class)))) == 1;
    }

    public boolean drS() {
        return ((int)(((Integer)this.get(55, 1, Integer.class)))) == 50;
    }

    public boolean drT() {
    }

    public float drU() {
        return (float)(((Float)this.get(57, 4, Float.class)));
    }

    public boolean drV() {
        return ((int)(((Integer)this.get(57, 4, Integer.class)))) == 1;
    }

    public float drW() {
    }

    public float drX() {
        return (float)(((Float)this.get(69, 4, Float.class)));
    }

    public float drY() {
    }

    public int drZ() {
    }

    public int dsa() {
    }

    public int dsb() {
    }

    public int getErrorCode() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataCenterRTKPushStatus getInstance() {
    }

    public float getSkyHeight() {
    }

    public int getStatus() {
    }
}

