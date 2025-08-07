package dji.midware.data.packages.camera;

import dji.midware.data.packages.P3.Pack;
import dji.midware.util.BytesUtil;

public class ExpansionParamRecvPack {
    public byte[] buffer;
    public byte[] data;
    public int jQy;
    public int kIv;
    public int kkw;
    public Pack pack;
    public int reserved;

    public ExpansionParamRecvPack(Pack pack0) {
    }

    @Override
    public String toString() {
        return BytesUtil.Kkkkkkkkkkkkkkkkkkkk(this.buffer);
    }
}

