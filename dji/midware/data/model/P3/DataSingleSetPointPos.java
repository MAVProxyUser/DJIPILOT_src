package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleSetPointPos extends DataBase implements DJIDataSyncListener {
    public static enum TapMode {
        POSITIVE_FLY(0),
        REVERSE_FLY(1),
        HEADLESS_CIRCLE(2),
        HEADLESS_PARALLEL(3),
        POSITION_FLY(7),
        OTHER(100);

        private final int data;

        private TapMode(int v1) {
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TapMode find(int v) {
            TapMode dataSingleSetPointPos$TapMode0 = TapMode.POSITIVE_FLY;
            TapMode[] arr_dataSingleSetPointPos$TapMode = TapMode.values();
            for(int v1 = 0; v1 < arr_dataSingleSetPointPos$TapMode.length; ++v1) {
                TapMode dataSingleSetPointPos$TapMode1 = arr_dataSingleSetPointPos$TapMode[v1];
                if(dataSingleSetPointPos$TapMode1._equals(v)) {
                    return dataSingleSetPointPos$TapMode1;
                }
            }
            return dataSingleSetPointPos$TapMode0;
        }

        public int value() {
            return this.data;
        }
    }

    private float edq;
    private float kEQ;
    private short kER;
    private TapMode kFm;

    public DataSingleSetPointPos Kkkkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public DataSingleSetPointPos O00000000(float f, float f1) {
    }

    public DataSingleSetPointPos Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode dataSingleSetPointPos$TapMode0) {
        this.kFm = dataSingleSetPointPos$TapMode0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

