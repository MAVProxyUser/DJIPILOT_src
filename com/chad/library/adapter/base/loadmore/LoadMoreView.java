package com.chad.library.adapter.base.loadmore;

import com.chad.library.adapter.base.BaseViewHolder;

public abstract class LoadMoreView {
    public static final int STATUS_DEFAULT;
    public static final int STATUS_END;
    public static final int STATUS_FAIL;
    public static final int STATUS_LOADING;
    private boolean mLoadMoreEndGone;
    private int mLoadMoreStatus;

    public void convert(BaseViewHolder baseViewHolder0) {
    }

    public abstract int getLayoutId();

    protected abstract int getLoadEndViewId();

    protected abstract int getLoadFailViewId();

    public int getLoadMoreStatus() {
    }

    protected abstract int getLoadingViewId();

    public boolean isLoadEndGone() {
    }

    public final boolean isLoadEndMoreGone() {
        return this.getLoadEndViewId() == 0 ? true : this.mLoadMoreEndGone;
    }

    public final void setLoadMoreEndGone(boolean z) {
    }

    public void setLoadMoreStatus(int v) {
    }

    private void visibleLoadEnd(BaseViewHolder baseViewHolder0, boolean z) {
    }

    private void visibleLoadFail(BaseViewHolder baseViewHolder0, boolean z) {
    }

    private void visibleLoading(BaseViewHolder baseViewHolder0, boolean z) {
    }
}

