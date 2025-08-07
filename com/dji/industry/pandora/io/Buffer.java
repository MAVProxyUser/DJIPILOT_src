package com.dji.industry.pandora.io;

import java.util.concurrent.BlockingQueue;

public class Buffer {
    public static class ByteBuffer {
        private int ccH;
        public static final ByteBuffer ccI;
        private byte[] mData;
        private int mMaxSize;

        static {
        }

        public ByteBuffer(int v) {
            this.ccH = 0;
            this.mMaxSize = v;
            int v1 = this.mMaxSize;
            if(v1 > 0) {
                this.mData = new byte[v1];
                return;
            }
            this.mData = null;
        }

        public int Qf() {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b) {
        }

        public void fs(int v) {
        }

        public byte[] getData() {
        }

        public int getMaxSize() {
        }

        public boolean isFull() {
            return this.ccH == this.mMaxSize;
        }

        public void reset() {
        }

        public void setData(byte[] arr_b, int v, int v1) {
        }
    }

    private final String TAG;
    private BlockingQueue ccE;
    private BlockingQueue ccF;
    private int ccG;
    private int mBufferSize;

    public Buffer(int v, int v1) {
    }

    public ByteBuffer Qd() {
    }

    public ByteBuffer Qe() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer buffer$ByteBuffer0) {
    }

    private ByteBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlockingQueue blockingQueue0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlockingQueue blockingQueue0, ByteBuffer buffer$ByteBuffer0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer buffer$ByteBuffer0) {
    }

    public void reset() {
        int v = this.ccE.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ByteBuffer buffer$ByteBuffer0 = (ByteBuffer)this.ccE.peek();
            if(buffer$ByteBuffer0 == null || buffer$ByteBuffer0.getData() == null) {
                this.ccE.poll();
            }
        }
        int v3 = this.ccF.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ByteBuffer buffer$ByteBuffer1 = (ByteBuffer)this.ccF.poll();
            if(buffer$ByteBuffer1 != null && buffer$ByteBuffer1.getData() != null) {
                this.ccE.add(buffer$ByteBuffer1);
            }
        }
    }
}

