package com.facebook.stetho.inspector.helper;

import android.util.SparseArray;
import java.util.Map;

public class ObjectIdMapper {
    private SparseArray mIdToObjectMap;
    private int mNextId;
    private final Map mObjectToIdMap;
    protected final Object mSync;

    public void clear() {
    }

    public boolean containsId(int v) {
    }

    public boolean containsObject(Object object0) {
        Object object1 = this.mSync;
        synchronized(object1) {
            return this.mObjectToIdMap.containsKey(object0);
        }
    }

    public Integer getIdForObject(Object object0) {
    }

    public Object getObjectForId(int v) {
    }

    protected void onMapped(Object object0, int v) {
    }

    protected void onUnmapped(Object object0, int v) {
    }

    public int putObject(Object object0) {
    }

    public Integer removeObject(Object object0) {
    }

    public Object removeObjectById(int v) {
    }

    public int size() {
    }
}

