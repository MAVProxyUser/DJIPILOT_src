package dji.midware.sockets.pub;

import dji.log.DJILogHelper;

public class RcvBufferBean {
    private int index;
    private int len;
    private static RcvBufferBean liX;
    private static int liY;
    private byte[] liZ;
    private byte[] lja;
    private int ljb;
    private boolean result;
    private int targetIndex;

    static {
    }

    public byte[] CN() {
    }

    public boolean Kkkkkkkkkk(byte[] arr_b, int v) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
        boolean z;
        synchronized(this) {
            this.result = true;
            this.targetIndex = this.index + this.ljb + v1;
            if(this.targetIndex + 0x800 > this.len) {
                System.arraycopy(this.liZ, this.index, this.lja, 0, this.ljb);
                System.arraycopy(this.lja, 0, this.liZ, 0, this.ljb);
                this.index = 0;
                this.targetIndex = this.ljb + v1;
            }
            if(this.targetIndex > this.len) {
                this.clear();
                DJILogHelper.getInstance().LOGD("", "buffer 长度太大了 并且不能够重置 " + System.currentTimeMillis(), false, false);
                return false;
            }
            goto label_13;
        }
        return false;
        try {
        label_13:
            System.arraycopy(arr_b, v, this.liZ, this.index + this.ljb, v1);
            this.ljb += v1;
            z = this.result;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return z;
    }

    public boolean Uuuuuuuuuuuu(byte[] arr_b) {
    }

    public void clear() {
    }

    public byte get(int v) {
    }

    public int getIndex() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.index;
    }

    public static RcvBufferBean getInstance() {
    }

    public int getLen() {
    }

    public void init(int v) {
    }

    public void remove(int v) {
        __monitor_enter(this);
        if(this.ljb == 0) {
            __monitor_exit(this);
            return;
        }
        this.index += v;
        this.ljb -= v;
        __monitor_exit(this);
    }
}

