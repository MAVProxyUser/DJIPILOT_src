package com.chad.library.adapter.base;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;
import java.util.List;

public abstract class BaseSectionQuickAdapter extends BaseQuickAdapter {
    protected static final int SECTION_HEADER_VIEW;
    protected int mSectionHeadResId;

    public BaseSectionQuickAdapter(int v, int v1, List list0) {
        super(v, list0);
        this.mSectionHeadResId = v1;
    }

    protected abstract void convertHead(BaseViewHolder arg1, SectionEntity arg2);

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int v) {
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
        return v == 1092 ? this.createBaseViewHolder(this.getItemView(this.mSectionHeadResId, viewGroup0)) : super.onCreateDefViewHolder(viewGroup0, v);
    }
}

