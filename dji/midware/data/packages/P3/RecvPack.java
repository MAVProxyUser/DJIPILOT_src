package dji.midware.data.packages.P3;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.util.BytesUtil;

public class RecvPack extends Pack {
    protected static final String TAG;
    private static final int bwz;
    public boolean isNeedCcode;
    public CmdSet kIm;
    private RecvPack kIn;
    private static final Object kIo;
    private static RecvPack kIp;
    private static int kIq;

    static {
    }

    public RecvPack(byte[] arr_b) {
    }

    private void dyn() {
    }

    private void dyo() {
    }

    private int getInt(int v) {
    }

    public static RecvPack obtain(byte[] arr_b) {
    }

    public void recycle() {
    }

    private void setBuffer(byte[] arr_b) {
    }

    @Override
    public String toString() {
        return BytesUtil.Wwwww(this.buffer, 0, this.length);
    }
}

