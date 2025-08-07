package com.google.android.gms.common.api;

import android.os.Bundle;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataBuffer;
import java.util.Iterator;

public class DataBufferResponse extends Response implements DataBuffer {
    public DataBufferResponse() {
    }

    public DataBufferResponse(AbstractDataBuffer abstractDataBuffer0) {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public void close() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public Object get(int v) {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public int getCount() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public Bundle getMetadata() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public boolean isClosed() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public Iterator iterator() {
        return ((AbstractDataBuffer)this.getResult()).iterator();
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public void release() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public Iterator singleRefIterator() {
    }
}

