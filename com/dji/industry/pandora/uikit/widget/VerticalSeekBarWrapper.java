package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public class VerticalSeekBarWrapper extends FrameLayout {
    public VerticalSeekBarWrapper(Context context0) {
    }

    public VerticalSeekBarWrapper(Context context0, AttributeSet attributeSet0) {
    }

    public VerticalSeekBarWrapper(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Tn() {
        VerticalSeekBar verticalSeekBar0 = this.getChildSeekBar();
        return verticalSeekBar0 == null ? false : verticalSeekBar0.Tn();
    }

    void To() {
        this.Xxxxxxx(this.getWidth(), this.getHeight());
    }

    private void Wwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    private void Wwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    private void Xxxxxxx(int v, int v1) {
    }

    private VerticalSeekBar getChildSeekBar() {
    }

    private static int iW(int v) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        if(this.Tn()) {
            this.Wwwwwwwwwwww(v, v1, v2, v3);
            return;
        }
        this.Wwwwwwwwwwwww(v, v1, v2, v3);
    }
}

