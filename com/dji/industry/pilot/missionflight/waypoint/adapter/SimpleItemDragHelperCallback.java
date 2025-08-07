package com.dji.industry.pilot.missionflight.waypoint.adapter;

import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;

public class SimpleItemDragHelperCallback extends Callback {
    private ItemDragHelperAdapter fRc;

    public SimpleItemDragHelperCallback(ItemDragHelperAdapter itemDragHelperAdapter0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void clearView(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public int getMovementFlags(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public boolean isLongPressDragEnabled() {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public boolean onMove(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onSelectedChanged(ViewHolder recyclerView$ViewHolder0, int v) {
        super.onSelectedChanged(recyclerView$ViewHolder0, v);
        if(v != 0) {
            this.fRc.Kkkkkkkkkkkkk(recyclerView$ViewHolder0);
        }
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
    public void onSwiped(ViewHolder recyclerView$ViewHolder0, int v) {
    }
}

