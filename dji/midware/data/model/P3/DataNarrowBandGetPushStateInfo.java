package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;

public class DataNarrowBandGetPushStateInfo extends DataBase {
    private static DataNarrowBandGetPushStateInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAvailableBandNum() {
        return BytesUtil.Illllllll(((Integer)this.get(4, 1, Integer.class)).intValue(), 4, 4);
    }

    public int getAvailableDevicesNum() {
        return BytesUtil.Illllllll(((Integer)this.get(4, 1, Integer.class)).intValue(), 0, 4);
    }

    public int getBand(int v) {
    }

    public boolean getConnectState(int v) {
    }

    public int getCurrentWorkBand() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getInfo(int v, int v1) {
    }

    public static DataNarrowBandGetPushStateInfo getInstance() {
    }

    public int getMasterMode() {
    }

    public boolean isBandAvailable(int v) {
    }

    public boolean isBandWorking(int v) {
    }
}

