package dji.midware.data.model.P3;

import dji.midware.data.forbid.DJISetFlightLimitAreaModel;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.util.ArrayList;

public class DataFlycSetFlyForbidArea extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetFlyForbidArea kuK;
    private ArrayList kuL;

    static {
    }

    public DataFlycSetFlyForbidArea() {
        this.kuL = new ArrayList();
    }

    public DataFlycSetFlyForbidArea Wwww(ArrayList arrayList0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = this.kuL.size();
        this._sendData = new byte[v * 17 + 5];
        this._sendData[0] = BytesUtil.getByte(v);
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(0), this._sendData, 1);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = v1 * 17 + 5;
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).latitude), this._sendData, v2);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).longitude), this._sendData, v2 + 4);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.Rr(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).radius), this._sendData, v2 + 8);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.Rr(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).contryCode), this._sendData, v2 + 10);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new byte[]{BytesUtil.getByte(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).type)}, this._sendData, v2 + 12);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(((DJISetFlightLimitAreaModel)this.kuL.get(v1)).revers), this._sendData, v2 + 13);
        }
    }

    public static DataFlycSetFlyForbidArea getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

