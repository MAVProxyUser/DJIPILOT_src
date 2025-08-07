package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.entity.SectionMultiEntity;
import java.util.List;

public abstract class BaseSectionMultiItemQuickAdapter extends BaseQuickAdapter {
    private static final int DEFAULT_VIEW_TYPE;
    protected static final int SECTION_HEADER_VIEW;
    public static final int TYPE_NOT_FOUND;
    private SparseIntArray layouts;
    protected int mSectionHeadResId;

    public BaseSectionMultiItemQuickAdapter(int v, List list0) {
    }

    protected void addItemType(int v, int v1) {
    }

    protected abstract void convertHead(BaseViewHolder arg1, SectionMultiEntity arg2);

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int v) {
    }

    private int getLayoutId(int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected boolean isFixedViewType(int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder0, int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup0, int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(int v) {
    }

    protected void removeAllChild(IExpandable iExpandable0, int v) {
    }

    protected void removeDataFromParent(SectionMultiEntity sectionMultiEntity0) {
    }

    protected void setDefaultViewTypeLayout(int v) {
    }
}

