package com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

public abstract class BaseLazyWidget extends ConstraintLayout {
    protected BaseLazyWidgetKeyLogic fkZ;
    private boolean fla;

    public BaseLazyWidget(Context context0) {
        super(context0);
        this.fla = false;
    }

    public BaseLazyWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BaseLazyWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fla = false;
    }

    protected abstract void aDd();

    protected abstract BaseLazyWidgetKeyLogic aDg();

    protected void biA() {
    }

    public boolean biB() {
    }

    private void biC() {
    }

    protected abstract void biy();

    protected void biz() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.biC();
    }
}

