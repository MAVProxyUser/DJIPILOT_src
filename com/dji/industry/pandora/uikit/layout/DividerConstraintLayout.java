package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

public class DividerConstraintLayout extends ConstraintLayout implements DividerLayout {
    private boolean chp;
    private boolean chq;
    private int chr;
    private int chs;
    private int cht;
    private int chu;
    private int chv;
    private int chw;
    private Paint chx;

    public DividerConstraintLayout(Context context0) {
    }

    public DividerConstraintLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public DividerConstraintLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerColor(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerEnable(boolean z) {
        this.chq = z;
        this.invalidate();
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerHeight(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomMarginLeft(int v) {
        this.chw = v;
        this.invalidate();
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerColor(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerEnable(boolean z) {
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

