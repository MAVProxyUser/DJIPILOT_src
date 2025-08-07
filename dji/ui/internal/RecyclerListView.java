package dji.ui.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerListView extends RecyclerView {
    private boolean mxg;

    public RecyclerListView(Context context0) {
    }

    public RecyclerListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mxg = true;
    }

    public RecyclerListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public boolean dYF() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(Adapter recyclerView$Adapter0) {
    }

    public void setInterceptTouchEvent(boolean z) {
    }
}

