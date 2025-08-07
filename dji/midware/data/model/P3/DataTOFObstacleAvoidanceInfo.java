package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataTOFObstacleAvoidanceInfo extends DataBase {
    static class SingletonHolder {
        private static final DataTOFObstacleAvoidanceInfo kFP;

        static {
        }

        static DataTOFObstacleAvoidanceInfo dxr() {
        }
    }

    private static final String TAG;

    public DataTOFObstacleAvoidanceInfo(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dws() {
    }

    public int dwt() {
        return (int)(((Integer)this.get(4, 2, Integer.class)));
    }

    public int dwu() {
    }

    public int[] dwv() {
    }

    public int getCount() {
    }

    public static DataTOFObstacleAvoidanceInfo getInstance() {
    }

    public int getVersion() {
    }
}

