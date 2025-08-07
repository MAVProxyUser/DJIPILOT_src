package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;

public class FlightRecordMcParamModel extends DataBase {
    public boolean jgA;
    public boolean jgB;
    public boolean jgC;
    public byte jgD;
    public byte jgz;
    public static final int length;

    public FlightRecordMcParamModel(boolean z) {
    }

    public void cUd() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        boolean z = false;
        this.jgz = arr_b[0];
        this.jgD = arr_b[1];
        this.jgA = (this.jgD & 1) != 0;
        this.jgB = (this.jgD >> 1 & 1) != 0;
        if((this.jgD >> 2 & 1) != 0) {
            z = true;
        }
        this.jgC = z;
    }
}

