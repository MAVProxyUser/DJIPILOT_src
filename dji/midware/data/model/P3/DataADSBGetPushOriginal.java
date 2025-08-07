package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataADSBGetPushOriginal extends DataBase {
    private static DataADSBGetPushOriginal mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBGetPushOriginal getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
        if(pack0 != null && pack0.data != null) {
            for(int v = 0; v < pack0.data.length; ++v) {
                pack0.data[v] = (byte)(pack0.data[v] ^ 0xA5);
            }
        }
        super.setPushRecPack(pack0);
    }
}

