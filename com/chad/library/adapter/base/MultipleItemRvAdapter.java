package com.chad.library.adapter.base;

import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.chad.library.adapter.base.util.ProviderDelegate;
import java.util.List;

public abstract class MultipleItemRvAdapter extends BaseQuickAdapter {
    private SparseArray mItemProviders;
    protected ProviderDelegate mProviderDelegate;

    public MultipleItemRvAdapter(List list0) {
        super(list0);
    }

    private void bindClick(BaseViewHolder baseViewHolder0, Object object0, int v, BaseItemProvider baseItemProvider0) {

        class com.chad.library.adapter.base.MultipleItemRvAdapter.2 implements View.OnClickListener {
            final BaseViewHolder val$helper;
            final Object val$item;
            final int val$position;
            final BaseItemProvider val$provider;

            com.chad.library.adapter.base.MultipleItemRvAdapter.2(BaseItemProvider baseItemProvider0, BaseViewHolder baseViewHolder0, Object object0, int v) {
                MultipleItemRvAdapter.this = multipleItemRvAdapter0;
                this.val$provider = baseItemProvider0;
                this.val$helper = baseViewHolder0;
                this.val$item = object0;
                this.val$position = v;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.chad.library.adapter.base.MultipleItemRvAdapter.3 implements View.OnLongClickListener {
            final BaseViewHolder val$helper;
            final Object val$item;
            final int val$position;
            final BaseItemProvider val$provider;

            com.chad.library.adapter.base.MultipleItemRvAdapter.3(MultipleItemRvAdapter multipleItemRvAdapter0, BaseItemProvider baseItemProvider0, BaseViewHolder baseViewHolder0, Object object0, int v) {
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
            }
        }

    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    protected void convert(BaseViewHolder baseViewHolder0, Object object0) {
        int v = baseViewHolder0.getItemViewType();
        BaseItemProvider baseItemProvider0 = (BaseItemProvider)this.mItemProviders.get(v);
        baseItemProvider0.mContext = baseViewHolder0.itemView.getContext();
        int v1 = baseViewHolder0.getLayoutPosition() - this.getHeaderLayoutCount();
        baseItemProvider0.convert(baseViewHolder0, object0, v1);
        this.bindClick(baseViewHolder0, object0, v1, baseItemProvider0);
    }

    public void finishInitialize() {
        this.mProviderDelegate = new ProviderDelegate();
        this.setMultiTypeDelegate(new MultiTypeDelegate() {
            @Override  // com.chad.library.adapter.base.util.MultiTypeDelegate
            public int getItemType(Object object0) {
            }
        });
        this.registerItemProvider();
        this.mItemProviders = this.mProviderDelegate.getItemProviders();
        for(int v = 0; v < this.mItemProviders.size(); ++v) {
            int v1 = this.mItemProviders.keyAt(v);
            BaseItemProvider baseItemProvider0 = (BaseItemProvider)this.mItemProviders.get(v1);
            baseItemProvider0.mData = this.mData;
            this.getMultiTypeDelegate().registerItemType(v1, baseItemProvider0.layout());
        }
    }

    protected abstract int getViewType(Object arg1);

    public abstract void registerItemProvider();
}

