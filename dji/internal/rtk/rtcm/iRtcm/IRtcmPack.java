package dji.internal.rtk.rtcm.iRtcm;

public class IRtcmPack {
    private byte[] buffer;
    private int count;
    private long createTime;
    private int offset;

    public IRtcmPack(byte[] arr_b, int v, int v1) {
        this.count = v1;
        this.offset = v;
        this.buffer = arr_b;
        this.createTime = System.currentTimeMillis();
    }

    public byte[] getBuffer() {
    }

    public int getCount() {
        return this.count;
    }

    public long getCreateTime() {
    }

    public int getOffset() {
    }
}

