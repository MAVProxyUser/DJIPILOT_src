package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;

public class DataFlycGetPushParamsByIndex extends DataBase {
    private static DataFlycGetPushParamsByIndex instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getFirstIndex() {
    }

    public ParamInfo getInfo(ParamInfo paramInfo0) {
    }

    public static DataFlycGetPushParamsByIndex getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        super.setPushRecData(arr_b);
        for(int v = 1; v < arr_b.length; v = v + 2 + paramInfo0.size) {
            ParamInfo paramInfo0 = DJIFlycParamInfoManager.readByIndex(((Integer)this.get(v, 2, Integer.class)).intValue());
            DJIFlycParamInfoManager.write(paramInfo0.name, this.get(v + 2, paramInfo0.size, paramInfo0.type));
        }
    }
}

