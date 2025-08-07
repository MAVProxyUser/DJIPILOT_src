package com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget;

import android.content.Context;
import android.util.AttributeSet;

public abstract class BaseLazyXMLWidget extends BaseLazyWidget {
    public BaseLazyXMLWidget(Context context0) {
    }

    public BaseLazyXMLWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BaseLazyXMLWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    protected void biy() {
    }

    protected abstract int getLazyXMLWidgetResID();
}

