package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.LinearLayout;

public class DividerLinearLayout extends LinearLayout implements DividerLayout {
    private boolean chp;
    private boolean chq;
    private int chs;
    private int chu;
    private int chv;
    private int chw;
    private Paint chx;

    public DividerLinearLayout(Context context0) {
    }

    public DividerLinearLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DividerLinearLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.chx = new Paint();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    public DividerLinearLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerColor(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerEnable(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerHeight(int v) {
        this.chu = v;
        this.invalidate();
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomMarginLeft(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerColor(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerEnable(boolean z) {
        this.chp = z;
        this.invalidate();
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerHeight(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopMarginLeft(int v) {
        this.chv = v;
        this.invalidate();
    }
}

