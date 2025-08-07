package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataPingReceive extends DataBase {
    static class SingletonHolder {
        private static final DataPingReceive kBc;

        static {
        }

        static DataPingReceive dwx() {
        }
    }

    private DataPingReceive() {
    }

    DataPingReceive(dji.midware.data.model.P3.DataPingReceive.1 dataPingReceive$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = this.getRecData();
    }

    public static DataPingReceive getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public void start() {
    }

    class dji.midware.data.model.P3.DataPingReceive.1 {
    }

}

