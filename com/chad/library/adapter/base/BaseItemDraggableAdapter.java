package com.chad.library.adapter.base;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.R.id;
import com.chad.library.adapter.base.listener.OnItemDragListener;
import com.chad.library.adapter.base.listener.OnItemSwipeListener;
import java.util.List;

public abstract class BaseItemDraggableAdapter extends BaseQuickAdapter {
    private static final String ERROR_NOT_SAME_ITEMTOUCHHELPER;
    private static final int NO_TOGGLE_VIEW;
    protected boolean itemDragEnabled;
    protected boolean itemSwipeEnabled;
    protected boolean mDragOnLongPress;
    protected ItemTouchHelper mItemTouchHelper;
    protected OnItemDragListener mOnItemDragListener;
    protected OnItemSwipeListener mOnItemSwipeListener;
    protected View.OnLongClickListener mOnToggleViewLongClickListener;
    protected View.OnTouchListener mOnToggleViewTouchListener;
    protected int mToggleViewId;

    public BaseItemDraggableAdapter(int v, List list0) {
    }

    public BaseItemDraggableAdapter(List list0) {
    }

    public void disableDragItem() {
    }

    public void disableSwipeItem() {
    }

    public void enableDragItem(ItemTouchHelper itemTouchHelper0) {
    }

    public void enableDragItem(ItemTouchHelper itemTouchHelper0, int v, boolean z) {
        this.itemDragEnabled = true;
        this.mItemTouchHelper = itemTouchHelper0;
        this.setToggleViewId(v);
        this.setToggleDragOnLongPress(z);
    }

    public void enableSwipeItem() {
    }

    public int getViewHolderPosition(ViewHolder recyclerView$ViewHolder0) {
    }

    private boolean inRange(int v) {
    }

    public boolean isItemDraggable() {
        return this.itemDragEnabled;
    }

    public boolean isItemSwipeEnable() {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder0, int v) {
        super.onBindViewHolder(baseViewHolder0, v);
        int v1 = baseViewHolder0.getItemViewType();
        if(this.mItemTouchHelper != null && (this.itemDragEnabled)) {
            switch(v1) {
                case 273: 
                case 546: 
                case 819: 
                case 0x555: {
                    return;
                }
                default: {
                    int v2 = this.mToggleViewId;
                    if(v2 == 0) {
                        baseViewHolder0.itemView.setTag(id.BaseQuickAdapter_viewholder_support, baseViewHolder0);
                        baseViewHolder0.itemView.setOnLongClickListener(this.mOnToggleViewLongClickListener);
                    }
                    else {
                        View view0 = baseViewHolder0.getView(v2);
                        if(view0 != null) {
                            view0.setTag(id.BaseQuickAdapter_viewholder_support, baseViewHolder0);
                            if(this.mDragOnLongPress) {
                                view0.setOnLongClickListener(this.mOnToggleViewLongClickListener);
                                return;
                            }
                            view0.setOnTouchListener(this.mOnToggleViewTouchListener);
                            return;
                        }
                    }
                }
            }
        }
    }

    public void onItemDragEnd(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onItemDragMoving(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
    }

    public void onItemDragStart(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onItemSwipeClear(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onItemSwipeStart(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onItemSwiped(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onItemSwiping(Canvas canvas0, ViewHolder recyclerView$ViewHolder0, float f, float f1, boolean z) {
        OnItemSwipeListener onItemSwipeListener0 = this.mOnItemSwipeListener;
        if(onItemSwipeListener0 != null && (this.itemSwipeEnabled)) {
            onItemSwipeListener0.onItemSwipeMoving(canvas0, recyclerView$ViewHolder0, f, f1, z);
        }
    }

    public void setOnItemDragListener(OnItemDragListener onItemDragListener0) {
    }

    public void setOnItemSwipeListener(OnItemSwipeListener onItemSwipeListener0) {
    }

    public void setToggleDragOnLongPress(boolean z) {

        class com.chad.library.adapter.base.BaseItemDraggableAdapter.1 implements View.OnLongClickListener {
            com.chad.library.adapter.base.BaseItemDraggableAdapter.1(BaseItemDraggableAdapter baseItemDraggableAdapter0) {
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
            }
        }


        class com.chad.library.adapter.base.BaseItemDraggableAdapter.2 implements View.OnTouchListener {
            com.chad.library.adapter.base.BaseItemDraggableAdapter.2(BaseItemDraggableAdapter baseItemDraggableAdapter0) {
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        }

    }

    public void setToggleViewId(int v) {
        this.mToggleViewId = v;
    }
}

