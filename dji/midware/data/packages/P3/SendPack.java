package dji.midware.data.packages.P3;

import dji.midware.util.BytesUtil;

public class SendPack extends Pack {
    public int iYL;
    public static final int kIr;
    public static final int kIs;
    public PackBufferObject kIt;
    public boolean kIu;
    public int repeatTimes;

    public void doPack() {
    }

    public void dyp() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
        return this.buffer == null ? "" : BytesUtil.Wwwww(this.buffer, 0, this.getLength());
    }
}

