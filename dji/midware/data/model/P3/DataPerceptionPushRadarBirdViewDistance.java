package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataPerceptionPushRadarBirdViewDistance extends DataBase {
    static class SingletonHolder {
        private static final DataPerceptionPushRadarBirdViewDistance kBb;

        static {
            SingletonHolder.kBb = new DataPerceptionPushRadarBirdViewDistance(true);
        }

        static DataPerceptionPushRadarBirdViewDistance dww() {
        }
    }

    private static final String TAG;

    public DataPerceptionPushRadarBirdViewDistance(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dws() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public int dwt() {
    }

    public int dwu() {
    }

    public int[] dwv() {
    }

    public int getCount() {
    }

    public static DataPerceptionPushRadarBirdViewDistance getInstance() {
    }

    public int getVersion() {
    }
}

