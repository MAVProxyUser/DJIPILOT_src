package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import androidx.cardview.widget.CardView;

public class PopupImageButton extends CardView implements View.OnClickListener {
    private int cnn;
    private int cno;
    private Bitmap cnp;
    private Bitmap cnq;
    private int cnr;
    protected PopupWindow cns;
    protected static final int coy;
    protected ImageButton coz;

    public PopupImageButton(Context context0) {
        this(context0, null);
    }

    public PopupImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public PopupImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void SP() {
    }

    protected void SQ() {
    }

    protected void SR() {
    }

    protected int getPopupLayoutId() {
        return this.cnr;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.cnn > 0 && this.cno > 0) {
            int v = this.coz.getRight();
            int v1 = this.coz.getBottom();
            int v2 = this.coz.getPaddingRight();
            int v3 = this.coz.getPaddingBottom();
            if(this.cns != null && (this.cns.isShowing())) {
                Bitmap bitmap0 = this.cnq;
                if(bitmap0 != null) {
                    canvas0.drawBitmap(bitmap0, ((float)(v - this.cnn - v2)), ((float)(v1 - this.cno - v3)), null);
                    return;
                }
            }
            Bitmap bitmap1 = this.cnp;
            if(bitmap1 != null) {
                canvas0.drawBitmap(bitmap1, ((float)(v - this.cnn - v2)), ((float)(v1 - this.cno - v3)), null);
            }
        }
    }

    public void setImageButtonResource(int v) {
        this.coz.setImageResource(v);
    }
}

