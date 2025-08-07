package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushParamsByHash extends DataBase {
    private static DataFlycGetPushParamsByHash instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getFirstIndex() {
        return DJIFlycParamInfoManager.getNameByHash(((Long)this.get(1, 4, Long.class)).longValue());
    }

    public static DataFlycGetPushParamsByHash getInstance() {
        DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0;
        Class class0 = DataFlycGetPushParamsByHash.class;
        synchronized(class0) {
            if(DataFlycGetPushParamsByHash.instance == null) {
                DataFlycGetPushParamsByHash.instance = new DataFlycGetPushParamsByHash();
            }
            dataFlycGetPushParamsByHash0 = DataFlycGetPushParamsByHash.instance;
        }
        return dataFlycGetPushParamsByHash0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

