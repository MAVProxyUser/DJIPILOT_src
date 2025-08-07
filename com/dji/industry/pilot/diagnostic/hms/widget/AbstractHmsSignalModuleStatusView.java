package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

public abstract class AbstractHmsSignalModuleStatusView extends AbstractHmsModuleStatusView {
    public AbstractHmsSignalModuleStatusView(Context context0) {
    }

    public AbstractHmsSignalModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public AbstractHmsSignalModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alU() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void alW() {
    }

    protected SignalView amd() {
    }

    protected void ame() {
    }

    protected abstract int getCurrentSignalLevel();
}

