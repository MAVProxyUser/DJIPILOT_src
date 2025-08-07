package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.packages.P3.Pack;
import dji.midware.liveview.LivePushVideoStreamSource;
import java.util.List;

public class DataDm368PushVideoStreamStatus extends DataBase {
    static class Holder {
        private static final DataDm368PushVideoStreamStatus kqj;

        static {
        }

        static DataDm368PushVideoStreamStatus dsW() {
        }
    }

    private static final String TAG;
    private static final int kqg;
    private List kqh;
    public volatile boolean kqi;

    private DataDm368PushVideoStreamStatus() {
    }

    DataDm368PushVideoStreamStatus(dji.midware.data.model.P3.DataDm368PushVideoStreamStatus.1 dataDm368PushVideoStreamStatus$10) {
    }

    private LivePushVideoStreamSource Wwwww(byte[] arr_b, int v) {
    }

    public List biV() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int dsU() {
    }

    public void dsV() {
        synchronized(this) {
            if(!this.kqi) {
                int v = this.dsU();
                int v1 = 2;
                if(this.kqh != null) {
                    this.kqh.clear();
                }
                for(int v2 = 0; v2 < v; ++v2) {
                    LivePushVideoStreamSource livePushVideoStreamSource0 = this.Wwwww(this._recData, v1);
                    if(livePushVideoStreamSource0 != null) {
                        v1 += livePushVideoStreamSource0.getDataLen();
                    }
                    this.kqh.add(livePushVideoStreamSource0);
                }
                this.kqi = true;
            }
        }
    }

    public static DataDm368PushVideoStreamStatus getInstance() {
    }

    private int getVersion() {
        return (short)(((Short)this.get(0, 1, Short.class)));
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    class dji.midware.data.model.P3.DataDm368PushVideoStreamStatus.1 {
    }

}

