package com.chad.library.adapter.base.listener;

import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public interface OnItemDragListener {
    void onItemDragEnd(ViewHolder arg1, int arg2);

    void onItemDragMoving(ViewHolder arg1, int arg2, ViewHolder arg3, int arg4);

    void onItemDragStart(ViewHolder arg1, int arg2);
}

