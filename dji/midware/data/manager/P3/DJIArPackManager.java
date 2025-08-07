package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.RecvPack;

public class DJIArPackManager extends DJIPackManagerBase {
    private static DJIArPackManager keW;
    private DJIPackManager packManager;

    static {
    }

    public static DJIArPackManager getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DJIPackManagerBase
    protected void handleAirConnection(RecvPack recvPack0) {
    }
}

