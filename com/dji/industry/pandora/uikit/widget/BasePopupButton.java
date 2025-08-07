package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.PopupWindow;
import androidx.cardview.widget.CardView;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;

public abstract class BasePopupButton extends CardView implements View.OnClickListener {
    protected static final Rect cnk;
    protected static final int cnl;
    protected View cnm;
    private int cnn;
    private int cno;
    private Bitmap cnp;
    private Bitmap cnq;
    private int cnr;
    protected PopupWindow cns;

    static {
    }

    public BasePopupButton(Context context0) {
    }

    public BasePopupButton(Context context0, AttributeSet attributeSet0) {
    }

    public BasePopupButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void SP() {
        if(this.getPopupLayoutId() == 0x80000000) {
            return;
        }
        this.cns = new BasePopupWindow(LayoutInflater.from(this.getContext()).inflate(this.getPopupLayoutId(), null), -2, -2, true);
        this.cns.setBackgroundDrawable(new ColorDrawable(0));
        this.cns.setOnDismissListener(new -..Lambda.ePYUyPOhGIIe1tALcwvQtrlCmrw(this));
    }

    protected void SQ() {
    }

    protected void SR() {
    }

    protected abstract View getButton();

    protected int getPopupLayoutId() {
        return this.cnr;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

