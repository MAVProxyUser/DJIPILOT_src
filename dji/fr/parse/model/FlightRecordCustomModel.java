package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;

public class FlightRecordCustomModel extends DataBase {
    private float distance;
    private float hSpeed;
    private byte jfV;
    private byte jfW;
    private long jfb;
    private final int length;

    public FlightRecordCustomModel(boolean z) {
    }

    public void FJ(int v) {
    }

    public void FK(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, boolean z) {
    }

    public byte cTP() {
    }

    public byte cTQ() {
        return this.jfW;
    }

    public float cTR() {
    }

    public long cTS() {
        return this.jfb;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    public void cr(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public void e(long v) {
    }

    public float getDistance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    public void setDistance(float f) {
    }
}

