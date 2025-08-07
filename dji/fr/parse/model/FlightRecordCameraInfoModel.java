package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.util.BytesUtil;

public class FlightRecordCameraInfoModel extends DataBase {
    public static final int jfR;
    public static final int jfS;
    private DataCameraGetPushStateInfo jfT;
    private int jfU;

    public FlightRecordCameraInfoModel(boolean z) {
    }

    public FlightRecordCameraInfoModel FI(int v) {
    }

    public FlightRecordCameraInfoModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
        this.jfT = dataCameraGetPushStateInfo0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CameraType getCameraType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
        byte[] arr_b = new byte[26];
        if(this.jfT != null && this.jfT.getRecData() != null) {
            System.arraycopy(this.jfT.getRecData(), 0, arr_b, 0, 21);
            System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)this.jfT.getVideoRecordTime())), 0, arr_b, 21, 2);
            arr_b[23] = (byte)this.jfT.getCameraType().value();
            arr_b[24] = (byte)this.jfT.getVerstion();
            arr_b[25] = (byte)this.jfU;
        }
        return arr_b;
    }
}

