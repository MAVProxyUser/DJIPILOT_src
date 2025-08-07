package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushFile extends DataBase {
    private long curNano;
    private static DataCameraGetPushFile instance;
    private long lastNano;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushFile getInstance() {
        DataCameraGetPushFile dataCameraGetPushFile0;
        Class class0 = DataCameraGetPushFile.class;
        synchronized(class0) {
            if(DataCameraGetPushFile.instance == null) {
                DataCameraGetPushFile.instance = new DataCameraGetPushFile();
            }
            dataCameraGetPushFile0 = DataCameraGetPushFile.instance;
        }
        return dataCameraGetPushFile0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    class dji.midware.data.model.P3.DataCameraGetPushFile.1 {
        static final int[] $SwitchMap$dji$midware$data$config$litchis$DataConfig$CmdId;
        static final int[] $SwitchMap$dji$midware$data$config$litchis$DataConfig$CmdType;

        static {
        }
    }

}

