package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycGetEIDNum extends DataBase implements DJIDataSyncListener {
    private static DataFlycGetEIDNum instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetEIDNum getInstance() {
    }

    private String getRevertSn(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder(v1);
        if(this._recData != null) {
            int v2 = v1 + v;
            if(v2 <= this._recData.length) {
                while(v < v2 && -1 != this._recData[v]) {
                    if(BytesUtil.Wwww(this._recData[v])) {
                        stringBuilder0.append(((char)this._recData[v]));
                    }
                    ++v;
                }
            }
        }
        return stringBuilder0.toString();
    }

    public String getSerialNum() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

