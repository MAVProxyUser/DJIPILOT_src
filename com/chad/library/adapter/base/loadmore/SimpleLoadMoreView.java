package com.chad.library.adapter.base.loadmore;

import com.chad.library.R.layout;

public final class SimpleLoadMoreView extends LoadMoreView {
    @Override  // com.chad.library.adapter.base.loadmore.LoadMoreView
    public int getLayoutId() {
        return layout.brvah_quick_view_load_more;
    }

    @Override  // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadEndViewId() {
    }

    @Override  // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadFailViewId() {
    }

    @Override  // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadingViewId() {
    }
}

