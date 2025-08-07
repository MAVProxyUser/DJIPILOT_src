package com.dji.industry.pilot.filepicker.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.RecyclerView;

public class FileGridItemDecoration extends ItemDecoration {
    private int aDf;
    private int dqJ;
    private int dqK;
    private int dqL;

    public FileGridItemDecoration(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0, RecyclerView recyclerView0, State recyclerView$State0) {
        int v = recyclerView0.getChildAdapterPosition(view0);
        int v1 = this.aDf;
        int v2 = v % v1;
        if(v2 == 0) {
            rect0.left = this.dqJ;
            rect0.right = this.dqK / 2;
        }
        else if(v2 == v1 - 1) {
            rect0.left = this.dqK / 2;
            rect0.right = this.dqJ;
        }
        rect0.top = this.dqL / 2;
        rect0.bottom = this.dqL / 2;
    }
}

