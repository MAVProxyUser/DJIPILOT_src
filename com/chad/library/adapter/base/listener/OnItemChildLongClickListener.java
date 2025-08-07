package com.chad.library.adapter.base.listener;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;

public abstract class OnItemChildLongClickListener extends SimpleClickListener {
    @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        this.onSimpleItemChildLongClick(baseQuickAdapter0, view0, v);
    }

    @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemLongClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public abstract void onSimpleItemChildLongClick(BaseQuickAdapter arg1, View arg2, int arg3);
}

