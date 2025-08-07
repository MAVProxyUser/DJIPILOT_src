package com.amazonaws.util;

import com.amazonaws.ResponseMetadata;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class ResponseMetadataCache {
    static final class InternalCache extends LinkedHashMap {
        private int maxSize;

        public InternalCache(int v) {
            super(v);
            this.maxSize = v;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry map$Entry0) {
        }
    }

    private final InternalCache internalCache;

    public ResponseMetadataCache(int v) {
        this.internalCache = new InternalCache(v);
    }

    public void add(Object object0, ResponseMetadata responseMetadata0) {
    }

    public ResponseMetadata get(Object object0) {
        return (ResponseMetadata)this.internalCache.get(Integer.valueOf(System.identityHashCode(object0)));
    }
}

