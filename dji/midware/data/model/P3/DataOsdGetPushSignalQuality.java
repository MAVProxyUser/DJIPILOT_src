package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.util.BytesUtil;

public class DataOsdGetPushSignalQuality extends DataBase {
    private int Aerial1DownSignalQuality;
    private int Aerial1UpSignalQuality;
    private int Aerial2DownSignalQuality;
    private int Aerial2UpSignalQuality;
    private int downSignalQuality;
    private static DataOsdGetPushSignalQuality instance;
    private int upSignalQuality;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAerial1DownSignalQuality() {
        if(this._recData != null && (this._recData[0] & 0x80) == 0) {
            this.Aerial1DownSignalQuality = BytesUtil.Wwwwwww(this._recData[1]);
        }
        return this.Aerial1DownSignalQuality;
    }

    public int getAerial1UpSignalQuality() {
    }

    public int getAerial2DownSignalQuality() {
    }

    public int getAerial2UpSignalQuality() {
        if(this._recData != null && (this._recData[0] & 0x80) != 0) {
            this.Aerial2UpSignalQuality = BytesUtil.Wwwwwww(this._recData[2]);
        }
        return this.Aerial2UpSignalQuality;
    }

    public int getDownSignalQuality() {
    }

    public static DataOsdGetPushSignalQuality getInstance() {
    }

    public byte[] getResource() {
    }

    public int getUpSignalQuality() {
    }

    public boolean isGetRcQuality() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
        super.setPushRecPack(pack0);
    }
}

