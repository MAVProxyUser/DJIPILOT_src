package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCenterGetPushPackModeFailReason extends DataBase {
    private static DataCenterGetPushPackModeFailReason instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCenterGetPushPackModeFailReason getInstance() {
    }

    public int getPackType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public boolean isDronePlaceError() {
    }

    public boolean isGimbalPositonError() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        this.setRecData(arr_b);
        if((this.isWantPush()) && (this.isRegist)) {
            this.post();
        }
    }
}

