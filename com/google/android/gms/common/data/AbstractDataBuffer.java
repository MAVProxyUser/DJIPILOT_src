package com.google.android.gms.common.data;

import android.os.Bundle;
import java.util.Iterator;

public abstract class AbstractDataBuffer implements DataBuffer {
    protected final DataHolder mDataHolder;

    protected AbstractDataBuffer(DataHolder dataHolder0) {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public final void close() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public abstract Object get(int arg1);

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
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public void release() {
    }

    @Override  // com.google.android.gms.common.data.DataBuffer
    public Iterator singleRefIterator() {
    }
}

