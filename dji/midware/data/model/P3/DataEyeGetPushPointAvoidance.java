package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.thirdparty.afinal.core.Arrays;

public class DataEyeGetPushPointAvoidance extends DataBase {
    private static DataEyeGetPushPointAvoidance instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAlertLevel() {
    }

    public static DataEyeGetPushPointAvoidance getInstance() {
    }

    public int getObserveCount() {
    }

    public int[] getObserveValues() {
        int v = this.getObserveCount();
        if(v != 0) {
            int[] arr_v = new int[v];
            Arrays.fill(arr_v, 0x7FFFFFFF);
            for(int v1 = 0; v1 < v && v1 + 2 < this._recData.length; ++v1) {
                arr_v[v1] = (int)(((Integer)this.get(v1 + 2, 1, Integer.class)));
            }
            return arr_v;
        }
        return null;
    }
}

