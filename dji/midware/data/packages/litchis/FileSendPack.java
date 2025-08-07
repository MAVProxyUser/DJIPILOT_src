package dji.midware.data.packages.litchis;

import dji.midware.util.BytesUtil;

public class FileSendPack extends FilePack {
    public void doPack() {
    }

    public void dyq() {
        this.uu(false);
    }

    @Override
    public String toString() {
    }

    public void uu(boolean z) {
        this.length = this.data == null ? 10 : this.data.length + 10;
        byte[] arr_b = new byte[this.length];
        arr_b[0] = (byte)(10 | this.version << 6);
        arr_b[1] = (byte)(this.cmdId << 5 | this.cmdType);
        byte[] arr_b1 = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)this.length));
        System.arraycopy(arr_b1, 0, arr_b, 2, arr_b1.length);
        byte[] arr_b2 = BytesUtil.Rr(this.uv(z));
        System.arraycopy(arr_b2, 0, arr_b, 2 + arr_b1.length, arr_b2.length);
        int v = 2 + arr_b1.length + arr_b2.length;
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, arr_b, v, 4);
        if(this.data != null) {
            System.arraycopy(this.data, 0, arr_b, v + 4, this.data.length);
        }
        this.buffer = arr_b;
    }

    private int uv(boolean z) {
    }
}

