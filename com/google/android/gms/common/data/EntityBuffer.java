package com.google.android.gms.common.data;

import java.util.ArrayList;

public abstract class EntityBuffer extends AbstractDataBuffer {
    private boolean zame;
    private ArrayList zamf;

    protected EntityBuffer(DataHolder dataHolder0) {
    }

    @Override  // com.google.android.gms.common.data.AbstractDataBuffer
    public final Object get(int v) {
    }

    protected String getChildDataMarkerColumn() {
        return null;
    }

    @Override  // com.google.android.gms.common.data.AbstractDataBuffer
    public int getCount() {
    }

    protected abstract Object getEntry(int arg1, int arg2);

    protected abstract String getPrimaryDataMarkerColumn();

    private final void zacb() {
    }

    private final int zah(int v) {
    }
}

