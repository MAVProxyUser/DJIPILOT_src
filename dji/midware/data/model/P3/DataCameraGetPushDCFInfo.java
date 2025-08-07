package dji.midware.data.model.P3;

import android.util.Log;
import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushDCFInfo extends DJICameraDataBase {
    private static DataCameraGetPushDCFInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getFileListMD5() {
        String s = this.get(0, this._recData.length - 1);
        Log.e(DataCameraGetPushDCFInfo.class.getName(), "FileListMD5: " + s);
        return s;
    }

    public static DataCameraGetPushDCFInfo getInstance() {
    }
}

