package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetMultBatteryInfo extends DataBase implements DJIDataSyncListener {
    public static int DATA_TYPE_CURRENT;
    public static int DATA_TYPE_IOC;
    public static int DATA_TYPE_VOLTAGE;
    private static DataSmartBatteryGetMultBatteryInfo mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSmartBatteryGetMultBatteryInfo getInstance() {
    }

    public int getNum() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getType() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getValue(int v) {
        if(v < 0) {
            return 0;
        }
        int v2 = this.getNum();
        if(v2 > 0 && v < v2) {
            int[] arr_v = new int[v2];
            for(int v1 = 0; v1 < v2; ++v1) {
                arr_v[v1] = (int)(((Integer)this.get(v1 * 4 + 3, 4, Integer.class)));
            }
            return arr_v[v];
        }
        return 0;
    }

    public int[] getValues() {
    }

    public int[] getVoltages() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

