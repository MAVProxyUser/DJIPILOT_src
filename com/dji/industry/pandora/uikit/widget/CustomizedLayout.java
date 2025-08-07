package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import butterknife.ButterKnife;

public abstract class CustomizedLayout extends FrameLayout {
    protected final String TAG;

    public CustomizedLayout(Context context0) {
    }

    public CustomizedLayout(Context context0, AttributeSet attributeSet0) {
    }

    public CustomizedLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected abstract int getLayoutId();

    protected abstract void initialize();

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ButterKnife.bind(this);
        this.initialize();
    }
}

