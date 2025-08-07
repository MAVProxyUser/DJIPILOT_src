package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public interface OnItemSwipeListener {
    void clearView(ViewHolder arg1, int arg2);

    void onItemSwipeMoving(Canvas arg1, ViewHolder arg2, float arg3, float arg4, boolean arg5);

    void onItemSwipeStart(ViewHolder arg1, int arg2);

    void onItemSwiped(ViewHolder arg1, int arg2);
}

