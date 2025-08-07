package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.thirdparty.afinal.core.Arrays;

public class DataFlycGetPushAvoid extends DataBase {
    private static DataFlycGetPushAvoid instance;
    private final int[] mDistances;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int[] getDistance() {
        int v = 0;
        Arrays.fill(this.mDistances, 0);
        if(DataOsdGetPushCommon.getInstance().getFlycVersion() < 10) {
            if(this._recData != null && this._recData.length >= 5) {
                while(true) {
                    int[] arr_v1 = this.mDistances;
                    if(v >= arr_v1.length) {
                        break;
                    }
                    arr_v1[v] = (int)(((Integer)this.get(v + 1, 1, Integer.class)));
                    ++v;
                }
            }
        }
        else if(this._recData != null && this._recData.length >= 9) {
            while(true) {
                int[] arr_v = this.mDistances;
                if(v >= arr_v.length) {
                    break;
                }
                arr_v[v] = (int)(((Integer)this.get(v * 2 + 1, 2, Integer.class)));
                ++v;
            }
        }
        return this.mDistances;
    }

    public static DataFlycGetPushAvoid getInstance() {
    }

    public boolean isInStop() {
    }

    public boolean isVisualSensorEnable() {
    }

    public boolean isVisualSensorWork() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

