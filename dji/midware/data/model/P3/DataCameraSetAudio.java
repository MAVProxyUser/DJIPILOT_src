package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetAudio extends DataBase implements DJIDataSyncListener {
    byte isEnable;
    DataCameraGetAudio kjJ;
    DJIDataCallBack kjK;
    int src;
    byte toFirstDataRate;
    byte toSecondDataRate;
    int type;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraSetAudio dataCameraSetAudio0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private void dqE() {
    }

    public DataCameraSetAudio qZ(boolean z) {
        if(z) {
            this.isEnable = 1;
            return this;
        }
        this.isEnable = 0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        this.kjK = dJIDataCallBack0;
        this.kjJ = new DataCameraGetAudio();
        if(this.receiverID != -1) {
            this.kjJ.setReceiverId(this.receiverID);
        }
        this.kjJ.start(new DJIDataCallBack() {
            final DataCameraSetAudio kjL;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }
}

