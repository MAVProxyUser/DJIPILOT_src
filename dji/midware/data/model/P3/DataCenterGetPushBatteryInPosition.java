package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCenterGetPushBatteryInPosition extends DataBase {
    private static DataCenterGetPushBatteryInPosition instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int[] getBatteryInPosition() {
    }

    public int getBatteryNum() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataCenterGetPushBatteryInPosition getInstance() {
        DataCenterGetPushBatteryInPosition dataCenterGetPushBatteryInPosition0;
        Class class0 = DataCenterGetPushBatteryInPosition.class;
        synchronized(class0) {
            if(DataCenterGetPushBatteryInPosition.instance == null) {
                DataCenterGetPushBatteryInPosition.instance = new DataCenterGetPushBatteryInPosition();
            }
            dataCenterGetPushBatteryInPosition0 = DataCenterGetPushBatteryInPosition.instance;
        }
        return dataCenterGetPushBatteryInPosition0;
    }

    public boolean hasError() {
    }
}

