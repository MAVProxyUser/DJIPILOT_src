package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.RecvPack;

public class DJIFlightLogPackManager extends DJIPackManagerBase {
    private static DJIFlightLogPackManager kfc;
    private DJIPackManager packManager;

    static {
    }

    public static DJIFlightLogPackManager getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DJIPackManagerBase
    protected void handleAirConnection(RecvPack recvPack0) {
    }
}

