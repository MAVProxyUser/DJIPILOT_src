package com.amap.api.maps;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

public class SwipeDismissView extends RelativeLayout {
    protected OnDismissCallback onDismissCallback;

    public SwipeDismissView(Context context0, AttributeSet attributeSet0, int v, View view0) {
    }

    public SwipeDismissView(Context context0, AttributeSet attributeSet0, View view0) {
        super(context0, attributeSet0);
        this.onDismissCallback = null;
        this.setOnTouchListener(view0);
    }

    public SwipeDismissView(Context context0, View view0) {
    }

    public void setCallback(OnDismissCallback wearMapView$OnDismissCallback0) {
    }

    protected void setOnTouchListener(View view0) {
        this.setOnTouchListener(new SwipeDismissTouchListener(view0, new Object(), new SwipeDismissCallBack(this)));
    }
}

