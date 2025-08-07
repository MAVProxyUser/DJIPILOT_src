package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushSensorState extends DataBase {
    private static DataFlycGetPushSensorState sInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAccIndex() {
        return ((int)(((Integer)this.get(0, 2, Integer.class)))) >> 2 & 3;
    }

    public int getBaroIndex() {
        return ((int)(((Integer)this.get(0, 2, Integer.class)))) >> 10 & 3;
    }

    public int getGpsIndex() {
    }

    public int getGyroIndex() {
    }

    public static DataFlycGetPushSensorState getInstance() {
        DataFlycGetPushSensorState dataFlycGetPushSensorState0;
        Class class0 = DataFlycGetPushSensorState.class;
        synchronized(class0) {
            if(DataFlycGetPushSensorState.sInstance == null) {
                DataFlycGetPushSensorState.sInstance = new DataFlycGetPushSensorState();
            }
            dataFlycGetPushSensorState0 = DataFlycGetPushSensorState.sInstance;
        }
        return dataFlycGetPushSensorState0;
    }

    public int getMagnIndex() {
        return ((int)(((Integer)this.get(0, 2, Integer.class)))) >> 6 & 3;
    }

    public int getNsIndex() {
    }

    public int getReceiveData() {
        return (int)(((Integer)this.get(0, 2, Integer.class)));
    }

    public boolean isRadarUsed() {
    }

    public boolean isRtkUsed() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) >> 12 & 1) == 1;
    }

    public boolean isUsUsed() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) >> 14 & 1) == 1;
    }

    public boolean isVoUsed() {
    }

    @Override
    public String toString() {
    }
}

