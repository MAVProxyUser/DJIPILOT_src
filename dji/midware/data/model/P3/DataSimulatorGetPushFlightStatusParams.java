package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSimulatorGetPushFlightStatusParams extends DataBase {
    private static DataSimulatorGetPushFlightStatusParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorGetPushFlightStatusParams getInstance() {
    }

    public int getLength() {
    }

    public byte[] getResult() {
        return this._recData;
    }

    public boolean hasMotorTurnedOn() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isInTheAir() {
    }
}

