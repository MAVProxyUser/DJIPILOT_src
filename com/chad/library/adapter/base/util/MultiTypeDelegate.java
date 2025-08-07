package com.chad.library.adapter.base.util;

import android.util.SparseIntArray;
import java.util.List;

public abstract class MultiTypeDelegate {
    private static final int DEFAULT_VIEW_TYPE;
    private boolean autoMode;
    private SparseIntArray layouts;
    private boolean selfMode;

    public MultiTypeDelegate() {
    }

    public MultiTypeDelegate(SparseIntArray sparseIntArray0) {
        this.layouts = sparseIntArray0;
    }

    private void addItemType(int v, int v1) {
    }

    private void checkMode(boolean z) {
    }

    public final int getDefItemViewType(List list0, int v) {
    }

    protected abstract int getItemType(Object arg1);

    public final int getLayoutId(int v) {
    }

    public MultiTypeDelegate registerItemType(int v, int v1) {
    }

    public MultiTypeDelegate registerItemTypeAutoIncrease(int[] arr_v) {
        this.autoMode = true;
        this.checkMode(this.selfMode);
        for(int v = 0; v < arr_v.length; ++v) {
            this.addItemType(v, arr_v[v]);
        }
        return this;
    }
}

