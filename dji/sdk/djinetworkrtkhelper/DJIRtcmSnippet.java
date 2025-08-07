package dji.sdk.djinetworkrtkhelper;

import java.util.Arrays;

public class DJIRtcmSnippet {
    private byte[] buffer;
    private int count;
    private long createTime;
    private int offset;

    public DJIRtcmSnippet(byte[] arr_b, int v, int v1) {
    }

    public byte[] getBuffer() {
    }

    public int getCount() {
    }

    public long getCreateTime() {
    }

    public int getOffset() {
    }

    public void setBuffer(byte[] arr_b) {
    }

    public void setCount(int v) {
    }

    public void setCreateTime(long v) {
        this.createTime = v;
    }

    public void setOffset(int v) {
    }

    @Override
    public String toString() {
        return "NtripSnippet{buffer=" + Arrays.toString(this.buffer) + ", offset=" + this.offset + ", count=" + this.count + ", createTime=" + this.createTime + '}';
    }
}

