package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetHdvtPushException extends DataBase {
    private static DataOsdGetHdvtPushException instance;
    private boolean isChannelEncryptException;
    private boolean isGndRfException;
    private boolean isUavRfException;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getChannelEncryptStatus() {
    }

    public boolean getGndRfStatus() {
    }

    public static DataOsdGetHdvtPushException getInstance() {
        DataOsdGetHdvtPushException dataOsdGetHdvtPushException0;
        Class class0 = DataOsdGetHdvtPushException.class;
        synchronized(class0) {
            if(DataOsdGetHdvtPushException.instance == null) {
                DataOsdGetHdvtPushException.instance = new DataOsdGetHdvtPushException();
            }
            dataOsdGetHdvtPushException0 = DataOsdGetHdvtPushException.instance;
        }
        return dataOsdGetHdvtPushException0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public int getSenderType() {
        return this.pack.senderType;
    }

    public boolean getUavRfStatus() {
        return this.isUavRfException;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
        boolean z = false;
        if(this.pack.senderType != DeviceType.OFDM.value()) {
            if(this.pack.senderType == DeviceType.OSD.value()) {
                this.isGndRfException = (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) != 0;
            }
        }
        else if((((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) != 0) {
            this.isUavRfException = true;
        }
        else {
            this.isUavRfException = false;
        }
        if((((int)(((Integer)this.get(0, 1, Integer.class)))) & 2) != 0) {
            z = true;
        }
        this.isChannelEncryptException = z;
        super.post();
    }
}

