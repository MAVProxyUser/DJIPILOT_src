package com.google.android.gms.common.data;

import java.util.HashSet;

public final class DataBufferObserverSet implements Observable, DataBufferObserver {
    private HashSet zalm;

    @Override  // com.google.android.gms.common.data.DataBufferObserver$Observable
    public final void addObserver(DataBufferObserver dataBufferObserver0) {
    }

    public final void clear() {
    }

    public final boolean hasObservers() {
        return !this.zalm.isEmpty();
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataChanged() {
        for(Object object0: this.zalm) {
            ((DataBufferObserver)object0).onDataChanged();
        }
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeChanged(int v, int v1) {
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeInserted(int v, int v1) {
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeMoved(int v, int v1, int v2) {
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeRemoved(int v, int v1) {
    }

    @Override  // com.google.android.gms.common.data.DataBufferObserver$Observable
    public final void removeObserver(DataBufferObserver dataBufferObserver0) {
    }
}

