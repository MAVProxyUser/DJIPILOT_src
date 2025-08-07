package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalRoninGetUserParams extends DataBase implements DJIDataSyncListener {
    private String[] indexs;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataGimbalRoninGetUserParams setInfos(String[] arr_s) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        int v1 = 0;
        for(int v = 0; true; ++v) {
            String[] arr_s = this.indexs;
            if(v >= arr_s.length) {
                return;
            }
            ParamInfo paramInfo0 = DJIGimbalParamInfoManager.read(arr_s[v]);
            if(paramInfo0 != null && paramInfo0.index == ((int)(((Integer)this.get(v1, 1, Integer.class))))) {
                DJIGimbalParamInfoManager.write(this.indexs[v], this.get(v1 + 2, paramInfo0.size, paramInfo0.type));
                v1 = v1 + 2 + paramInfo0.size;
            }
        }
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

