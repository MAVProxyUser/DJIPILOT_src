package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.Arrays;

class DataRTKPushSnr extends DataBase {
    public static final int MAX_LENGTH;
    private final int[] kBv;
    private long kBw;
    private final int[] mSnrValue;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long dwA() {
    }

    public int[] dwz() {
        if(this._recData == null) {
            return null;
        }
        Arrays.fill(this.kBv, 0);
        if(this._recData != null && this._recData.length > 0x20) {
            int v1 = Math.min(this._recData.length, 0x40);
            for(int v = 0x20; v < v1; ++v) {
                this.kBv[v - 0x20] = this._recData[v];
            }
        }
        return this.kBv;
    }

    public int[] getSnrValues() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        this.kBw = System.currentTimeMillis();
    }
}

