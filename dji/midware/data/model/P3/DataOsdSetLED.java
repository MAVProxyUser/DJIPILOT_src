package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetLED extends DataBase implements DJIDataSyncListener {
    public class LEDCtlUnit {
        char kzJ;
        int kzK;
        char kzL;
        char kzM;
        final DataOsdSetLED kzN;

        public LEDCtlUnit(DataOsdSetLED dataOsdSetLED0, int v, int v1, int v2, int v3) {
        }

        public void reset() {
            this.kzJ = '\u0001';
            this.kzK = 0;
            this.kzL = '\u0001';
            this.kzM = '\u0001';
        }
    }

    private LEDCtlUnit kzG;
    private LEDCtlUnit kzH;
    private LEDCtlUnit kzI;

    public DataOsdSetLED Kkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
        this.kzH.kzJ = (char)v;
        this.kzH.kzK = v1;
        this.kzH.kzL = (char)v2;
        this.kzH.kzM = (char)v3;
        return this;
    }

    public DataOsdSetLED Kkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    public DataOsdSetLED Kkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataOsdSetLED dvT() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

