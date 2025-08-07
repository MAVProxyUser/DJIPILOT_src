package dji.thirdparty.afinal.bitmap.core;

import java.util.ArrayList;

public class BytesBufferPool {
    public static class BytesBuffer {
        public byte[] data;
        public int length;
        public int offset;

        private BytesBuffer(int v) {
        }

        BytesBuffer(int v, dji.thirdparty.afinal.bitmap.core.BytesBufferPool.1 bytesBufferPool$10) {
        }
    }

    private final int mBufferSize;
    private final ArrayList mList;
    private final int mPoolSize;

    public BytesBufferPool(int v, int v1) {
    }

    public void clear() {
        synchronized(this) {
            this.mList.clear();
        }
    }

    public BytesBuffer get() {
    }

    public void recycle(BytesBuffer bytesBufferPool$BytesBuffer0) {
        synchronized(this) {
            if(bytesBufferPool$BytesBuffer0.data.length != this.mBufferSize) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            if(this.mList.size() < this.mPoolSize) {
                bytesBufferPool$BytesBuffer0.offset = 0;
                bytesBufferPool$BytesBuffer0.length = 0;
                this.mList.add(bytesBufferPool$BytesBuffer0);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    class dji.thirdparty.afinal.bitmap.core.BytesBufferPool.1 {
    }

}

