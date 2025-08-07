package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSimulatorGetPushMainControllerReturnParams extends DataBase {
    private static DataSimulatorGetPushMainControllerReturnParams instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDroneType() {
    }

    public static DataSimulatorGetPushMainControllerReturnParams getInstance() {
        DataSimulatorGetPushMainControllerReturnParams dataSimulatorGetPushMainControllerReturnParams0;
        Class class0 = DataSimulatorGetPushMainControllerReturnParams.class;
        synchronized(class0) {
            if(DataSimulatorGetPushMainControllerReturnParams.instance == null) {
                DataSimulatorGetPushMainControllerReturnParams.instance = new DataSimulatorGetPushMainControllerReturnParams();
            }
            dataSimulatorGetPushMainControllerReturnParams0 = DataSimulatorGetPushMainControllerReturnParams.instance;
        }
        return dataSimulatorGetPushMainControllerReturnParams0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

