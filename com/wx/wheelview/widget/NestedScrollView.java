package com.wx.wheelview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ScrollView;

public class NestedScrollView extends ScrollView {
    public NestedScrollView(Context context0) {
        super(context0);
        this.init();
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.init();
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void init() {
        this.setOnTouchListener(new View.OnTouchListener() {
            final NestedScrollView iMb;

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                WheelView wheelView0 = (WheelView)this.iMb.findViewWithTag("com.wx.com.wx.wheelview");
                if(wheelView0 != null) {
                    wheelView0.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        });
    }
}

