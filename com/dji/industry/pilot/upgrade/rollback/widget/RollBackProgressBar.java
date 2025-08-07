package com.dji.industry.pilot.upgrade.rollback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

public class RollBackProgressBar extends View {
    private int LC;
    private Drawable djd;
    private final RectF eCO;
    private int gwA;
    private int gwB;
    private int gwC;
    private final Paint gwz;

    public RollBackProgressBar(Context context0) {
        this(context0, null);
    }

    public RollBackProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    public RollBackProgressBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Mmmmmmmmmm(Context context0) {
    }

    public int getProgress() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setProgress(int v) {
        this.LC = v;
        this.postInvalidate();
    }
}

