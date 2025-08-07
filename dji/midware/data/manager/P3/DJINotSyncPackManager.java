package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.RecvPack;

public class DJINotSyncPackManager extends DJIPackManagerBase {
    private static DJINotSyncPackManager kfk;
    private int kfl;

    static {
    }

    public static DJINotSyncPackManager getInstance() {
        DJINotSyncPackManager dJINotSyncPackManager0;
        Class class0 = DJINotSyncPackManager.class;
        synchronized(class0) {
            if(DJINotSyncPackManager.kfk == null) {
                DJINotSyncPackManager.kfk = new DJINotSyncPackManager();
            }
            dJINotSyncPackManager0 = DJINotSyncPackManager.kfk;
        }
        return dJINotSyncPackManager0;
    }

    @Override  // dji.midware.data.manager.P3.DJIPackManagerBase
    protected void handleAirConnection(RecvPack recvPack0) {
    }
}

