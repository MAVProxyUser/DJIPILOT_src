package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

public abstract class BaseMultiItemQuickAdapter extends BaseQuickAdapter {
    private static final int DEFAULT_VIEW_TYPE;
    public static final int TYPE_NOT_FOUND;
    private SparseIntArray layouts;

    public BaseMultiItemQuickAdapter(List list0) {
    }

    protected void addItemType(int v, int v1) {
        if(this.layouts == null) {
            this.layouts = new SparseIntArray();
        }
        this.layouts.put(v, v1);
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int v) {
        MultiItemEntity multiItemEntity0 = (MultiItemEntity)this.mData.get(v);
        return multiItemEntity0 == null ? 0xFFFFFF01 : multiItemEntity0.getItemType();
    }

    private int getLayoutId(int v) {
    }

    public int getParentPositionInAll(int v) {
    }

    public boolean isExpandable(MultiItemEntity multiItemEntity0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean isExpandable(Object object0) {
        return this.isExpandable(((MultiItemEntity)object0));
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup0, int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(int v) {
    }

    protected void removeAllChild(IExpandable iExpandable0, int v) {
    }

    protected void removeDataFromParent(MultiItemEntity multiItemEntity0) {
        int v = this.getParentPosition(multiItemEntity0);
        if(v >= 0) {
            ((IExpandable)this.mData.get(v)).getSubItems().remove(multiItemEntity0);
        }
    }

    protected void setDefaultViewTypeLayout(int v) {
    }
}

