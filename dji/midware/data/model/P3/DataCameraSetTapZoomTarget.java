package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraSetTapZoomTarget extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetTapZoomTarget knl;
    private float x;
    private float y;

    static {
    }

    public DataCameraSetTapZoomTarget cW(float f) {
    }

    public DataCameraSetTapZoomTarget cX(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[8];
        System.arraycopy(BytesUtil.O0000(this.x), 0, this._sendData, 0, 4);
        System.arraycopy(BytesUtil.O0000(this.y), 0, this._sendData, 4, 4);
    }

    public static DataCameraSetTapZoomTarget getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

