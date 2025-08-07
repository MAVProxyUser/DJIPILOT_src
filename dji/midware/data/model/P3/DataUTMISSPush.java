package dji.midware.data.model.P3;

import dji.midware.component.utmiss.UTMISSSubscribeCmd;
import dji.midware.data.manager.P3.DataBase;
import java.util.Set;

public class DataUTMISSPush extends DataBase {
    static class Holder {
        public static final DataUTMISSPush kFS;

        static {
        }
    }

    private int cmdId;
    private int cmdSet;
    private Set kFQ;
    private UTMISSSubscribeCmd kFR;

    public void Wwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public boolean cF(int v, int v1) {
    }

    public void cG(int v, int v1) {
    }

    public void cH(int v, int v1) {
        this.kFQ.remove(new UTMISSSubscribeCmd(v, v1));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dxs() {
    }

    public int getCmdId() {
    }

    public int getCmdSet() {
        return this.cmdSet;
    }

    public static DataUTMISSPush getInstance() {
        return Holder.kFS;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

