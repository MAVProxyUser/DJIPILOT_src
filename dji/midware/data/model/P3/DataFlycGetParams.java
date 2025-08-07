package dji.midware.data.model.P3;

import dji.log.DJILog;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycGetParams extends DataBase implements DJIDataSyncListener {
    private static final Object INDEXES_LOCK;
    private String[] indexs;
    private static DataFlycGetParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        String[] arr_s = this.getIndexesCloned();
        this._sendData = new byte[arr_s.length * 4];
        for(int v = 0; v < arr_s.length; ++v) {
            ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(arr_s[v]);
            if(paramInfo0 == null) {
                DJILog.save("DataFlycGetParams", "missing key : " + arr_s[v]);
            }
            else {
                BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.am(paramInfo0.hash), this._sendData, v * 4);
            }
        }
    }

    private String[] getIndexesCloned() {
    }

    public static DataFlycGetParams getInstance() {
    }

    public DataFlycGetParams setInfos(String[] arr_s) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        int v = 5;
        String[] arr_s = this.getIndexesCloned();
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(arr_s[v1]);
            if(paramInfo0 != null) {
                long v2 = 0L;
                try {
                    v2 = BytesUtil.Kkkkkkkkkkkkkkkkkk(this._recData, v - 4);
                }
                catch(Exception unused_ex) {
                }
                if(v2 == paramInfo0.hash) {
                    DJIFlycParamInfoManager.write(arr_s[v1], this.get(v, paramInfo0.size, paramInfo0.type));
                    v += paramInfo0.size + 4;
                }
            }
        }
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

