package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataRcSetControlMode;

public class FlightRecordLowFreqencyCustomModel extends DataBase {
    private static final String TAG;
    public DataRcSetControlMode jgx;
    public int jgy;

    static {
    }

    public FlightRecordLowFreqencyCustomModel(boolean z) {
        super(z);
        this.jgy = 0;
    }

    public void IIlllllllll(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        if(arr_b.length < 6) {
            return;
        }
        super.setRecData(arr_b);
        this.jgy = arr_b[0];
        byte[] arr_b1 = new byte[5];
        System.arraycopy(arr_b, 1, arr_b1, 0, 5);
        this.jgx = new DataRcSetControlMode(false);
        this.jgx.setRecData(arr_b1);
    }
}

