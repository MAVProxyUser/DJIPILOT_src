package com.dji.industry.pilot.playback.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.playback.R.dimen;
import com.dji.industry.pilot.playback.ui.list.adapter.HeaderAdapter;

public class StickyHeaderLayout extends FrameLayout {
    private FrameLayout giE;
    private int giF;
    private SparseArray giG;
    private int giH;
    private RecyclerView mRecyclerView;

    public StickyHeaderLayout(Context context0) {
    }

    public StickyHeaderLayout(Context context0, AttributeSet attributeSet0) {
    }

    public StickyHeaderLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public StickyHeaderLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void OO000000000(Context context0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickyHeaderLayout stickyHeaderLayout0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, HeaderAdapter headerAdapter0) {
        int v1 = this.mRecyclerView.getChildCount();
        int v2 = 0x7FFFFFFF;
        View view0 = null;
        for(int v3 = 0; v3 < v1; ++v3) {
            View view1 = this.mRecyclerView.getChildAt(v3);
            int v4 = this.mRecyclerView.getChildAdapterPosition(view1);
            if(v4 >= 0 && v != v4 && (headerAdapter0.vw(v4)) && v4 < v2) {
                view0 = view1;
                v2 = v4;
            }
        }
        if(view0 != null) {
            float f = ((float)this.giE.getHeight()) - view0.getY();
            return f > 0.0f ? -f : 0.0f;
        }
        return 0.0f;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickyHeaderLayout stickyHeaderLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickyHeaderLayout stickyHeaderLayout0, int v) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeaderAdapter headerAdapter0, ViewGroup viewGroup0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private void bBM() {

        class com.dji.industry.pilot.playback.ui.list.StickyHeaderLayout.1 extends OnScrollListener {
            final StickyHeaderLayout giI;

            com.dji.industry.pilot.playback.ui.list.StickyHeaderLayout.1(StickyHeaderLayout stickyHeaderLayout0) {
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$OnScrollListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView0, v, v1);
                int v2 = StickyHeaderLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.giI) + v1;
                StickyHeaderLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.giI, v2);
                StickyHeaderLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.giI);
            }
        }

    }

    private void bBN() {
        if(!(this.mRecyclerView.getAdapter() instanceof HeaderAdapter)) {
            return;
        }
        HeaderAdapter headerAdapter0 = (HeaderAdapter)this.mRecyclerView.getAdapter();
        int v = headerAdapter0.vx(this.getFirstItemPosition());
        if(v == -1) {
            this.giE.removeAllViews();
            this.giE.setVisibility(8);
            return;
        }
        if(v != this.giF) {
            this.giF = v;
            View view0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(headerAdapter0, this, v);
            this.giE.removeAllViews();
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, -2);
            frameLayout$LayoutParams0.leftMargin = ((FrameLayout.LayoutParams)this.mRecyclerView.getLayoutParams()).leftMargin;
            frameLayout$LayoutParams0.rightMargin = ((FrameLayout.LayoutParams)this.mRecyclerView.getLayoutParams()).rightMargin;
            this.giE.addView(view0, frameLayout$LayoutParams0);
            this.giE.bringToFront();
            this.giE.setVisibility(0);
        }
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, headerAdapter0);
        if(this.giE.getTranslationY() != f) {
            this.giE.setTranslationY(f);
        }
        float f1 = 0.0f;
        if(v == 0) {
            FrameLayout frameLayout0 = this.giE;
            if(this.giH > 10 && f == 0.0f) {
                f1 = (float)this.getResources().getDimensionPixelSize(dimen.playback_list_header_elevation);
            }
            ViewCompat.Wwwwwwwwwwwwwwwwwwwww(frameLayout0, f1);
            return;
        }
        FrameLayout frameLayout1 = this.giE;
        if(f == 0.0f) {
            f1 = (float)this.getResources().getDimensionPixelSize(dimen.playback_list_header_elevation);
        }
        ViewCompat.Wwwwwwwwwwwwwwwwwwwww(frameLayout1, f1);
    }

    private int getFirstItemPosition() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if((this.getChildAt(v1) instanceof RecyclerView)) {
                this.mRecyclerView = (RecyclerView)this.getChildAt(v1);
                this.bBM();
            }
        }
    }

    @Override  // android.view.View
    public void setScrollY(int v) {
    }
}

