package dji.midware.data.model.P3;

import android.text.TextUtils;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetSNOfMavicAirRC extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDataLen() {
    }

    public String getSN() {
        String s = this.getUTF8(2, this.getDataLen());
        return TextUtils.isEmpty(s) ? null : s;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

