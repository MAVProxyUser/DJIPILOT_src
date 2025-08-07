package com.chad.library.adapter.base.provider;

import android.content.Context;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;

public abstract class BaseItemProvider {
    public Context mContext;
    public List mData;

    public abstract void convert(BaseViewHolder arg1, Object arg2, int arg3);

    public abstract int layout();

    public void onClick(BaseViewHolder baseViewHolder0, Object object0, int v) {
    }

    public boolean onLongClick(BaseViewHolder baseViewHolder0, Object object0, int v) {
    }

    public abstract int viewType();
}

