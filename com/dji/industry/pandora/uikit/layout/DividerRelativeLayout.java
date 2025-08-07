package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

public class DividerRelativeLayout extends RelativeLayout implements DividerLayout {
    private boolean chp;
    private boolean chq;
    private int chs;
    private int chu;
    private int chv;
    private int chw;
    private Paint chx;

    public DividerRelativeLayout(Context context0) {
        this(context0, null);
    }

    public DividerRelativeLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DividerRelativeLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public DividerRelativeLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.chq) {
            canvas0.drawRect(((float)this.chw), ((float)(this.getHeight() - this.chu)), ((float)this.getWidth()), ((float)this.getHeight()), this.chx);
        }
        if(this.chp) {
            canvas0.drawRect(((float)this.chv), 0.0f, ((float)this.getWidth()), ((float)this.chu), this.chx);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setBottomDividerColor(int v) {
        this.chs = v;
        this.invalidate();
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
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopDividerHeight(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLayout
    public void setTopMarginLeft(int v) {
    }
}

