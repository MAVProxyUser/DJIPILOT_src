package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.util.ArrayList;
import java.util.Iterator;

public class DataGimbalSetTimelapseParams extends DataBase implements DJIDataSyncListener {
    class TimelapseRoadObject {
        public long duration;
        final DataGimbalSetTimelapseParams kxc;
        public int pitch;
        public int roll;
        public int yaw;

        public TimelapseRoadObject(DataGimbalSetTimelapseParams dataGimbalSetTimelapseParams0, long v, int v1, int v2, int v3) {
        }
    }

    private static final String TAG;
    public static final int kwZ;
    private byte kxa;
    ArrayList kxb;

    public DataGimbalSetTimelapseParams NS(int v) {
    }

    public DataGimbalSetTimelapseParams NT(int v) {
    }

    public DataGimbalSetTimelapseParams NU(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[((this.kxa & 1) == 1 ? 2 : this.kxb.size() * 10 + 2)];
        this._sendData[0] = this.kxa;
        this._sendData[1] = (byte)this.kxb.size();
        if((this.kxa & 1) == 0) {
            Iterator iterator0 = this.kxb.iterator();
            for(int v = 0; iterator0.hasNext(); ++v) {
                Object object0 = iterator0.next();
                System.arraycopy(BytesUtil.Kkkkkkkkkk(((TimelapseRoadObject)object0).duration), 0, this._sendData, v * 10 + 2, 4);
                System.arraycopy(BytesUtil.getBytes(((TimelapseRoadObject)object0).roll), 0, this._sendData, v * 10 + 6, 2);
                System.arraycopy(BytesUtil.getBytes(((TimelapseRoadObject)object0).pitch), 0, this._sendData, v * 10 + 8, 2);
                System.arraycopy(BytesUtil.getBytes(((TimelapseRoadObject)object0).yaw), 0, this._sendData, v * 10 + 10, 2);
            }
        }
        this.kxb.clear();
        this.kxa = 0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

