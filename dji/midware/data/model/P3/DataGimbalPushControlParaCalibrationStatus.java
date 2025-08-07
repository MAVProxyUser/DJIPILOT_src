package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalPushControlParaCalibrationStatus extends DataBase {
    private static DataGimbalPushControlParaCalibrationStatus kwD;

    static {
    }

    public SubId MY(int v) {
    }

    public int MZ(int v) {
    }

    public int Na(int v) {
    }

    public int Nb(int v) {
        return (int)(((Integer)this.get(2, 1, Integer.class, v)));
    }

    public int Nc(int v) {
    }

    public boolean Nd(int v) {
    }

    public boolean Ne(int v) {
    }

    public boolean Nf(int v) {
        return (((int)(((Integer)this.get(4, 4, Integer.class, v)))) >> 2 & 1) == 0;
    }

    public boolean Ng(int v) {
    }

    public int Nh(int v) {
    }

    public int Ni(int v) {
    }

    public int Nj(int v) {
    }

    public int Nk(int v) {
    }

    public int Nl(int v) {
    }

    public int Nm(int v) {
    }

    public boolean Nn(int v) {
    }

    public boolean No(int v) {
    }

    public boolean Np(int v) {
    }

    public boolean Nq(int v) {
        return (((int)(((Integer)this.get(4, 4, Integer.class, v)))) >> 15 & 1) == 1;
    }

    public boolean Nr(int v) {
    }

    public boolean Ns(int v) {
        return (((int)(((Integer)this.get(4, 4, Integer.class, v)))) >> 17 & 1) == 1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalPushControlParaCalibrationStatus getInstance() {
    }
}

