package com.google.android.gms.common.data;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class DataBufferIterator implements Iterator {
    protected final DataBuffer zalk;
    protected int zall;

    public DataBufferIterator(DataBuffer dataBuffer0) {
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
        if(this.hasNext()) {
            int v = this.zall + 1;
            this.zall = v;
            return this.zalk.get(v);
        }
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.zall);
    }

    @Override
    public void remove() {
    }
}

