package com.chad.library.adapter.base.callback;

import android.graphics.Canvas;
import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;

public class ItemDragAndSwipeCallback extends Callback {
    private BaseItemDraggableAdapter mAdapter;
    private int mDragMoveFlags;
    private float mMoveThreshold;
    private int mSwipeMoveFlags;
    private float mSwipeThreshold;

    public ItemDragAndSwipeCallback(BaseItemDraggableAdapter baseItemDraggableAdapter0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void clearView(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public float getMoveThreshold(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public int getMovementFlags(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public float getSwipeThreshold(ViewHolder recyclerView$ViewHolder0) {
        return this.mSwipeThreshold;
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public boolean isItemViewSwipeEnabled() {
        return this.mAdapter.isItemSwipeEnable();
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public boolean isLongPressDragEnabled() {
    }

    private boolean isViewCreateByAdapter(ViewHolder recyclerView$ViewHolder0) {
        switch(recyclerView$ViewHolder0.getItemViewType()) {
            case 273: 
            case 546: 
            case 819: 
            case 0x555: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onChildDrawOver(Canvas canvas0, RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, float f, float f1, int v, boolean z) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public boolean onMove(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onMoved(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, int v, ViewHolder recyclerView$ViewHolder1, int v1, int v2, int v3) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onSelectedChanged(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onSwiped(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    public void setDragMoveFlags(int v) {
    }

    public void setMoveThreshold(float f) {
        this.mMoveThreshold = f;
    }

    public void setSwipeMoveFlags(int v) {
        this.mSwipeMoveFlags = v;
    }

    public void setSwipeThreshold(float f) {
    }
}

