package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class ScrollChildSwipeRefreshLayout extends SwipeRefreshLayout {
    private View chB;

    public ScrollChildSwipeRefreshLayout(Context context0) {
    }

    public ScrollChildSwipeRefreshLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    public boolean qu() {
        View view0 = this.chB;
        return view0 == null ? super.qu() : ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, -1);
    }

    public void setScrollUpChild(View view0) {
    }
}

