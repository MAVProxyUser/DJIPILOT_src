package com.dji.industry.pandora.uikit.bubbleview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;

public class LeBubbleView extends RelativeLayout implements Runnable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ArrowDirection extends Enum {
        public static final enum ArrowDirection BOTTOM;
        public static final enum ArrowDirection LEFT;
        public static final enum ArrowDirection RIGHT;
        public static final enum ArrowDirection TOP;
        private static final ArrowDirection[] cfy;

        static {
        }

        private ArrowDirection(String s, int v) {
            super(s, v);
        }

        public static ArrowDirection valueOf(String s) {
        }

        public static ArrowDirection[] values() {
        }
    }

    protected int backgroundColor;
    public static final int cfk;
    public static final int cfl;
    public static final int cfm;
    protected ArrowDirection cfn;
    protected float cfo;
    protected RelativeLayout cfp;
    protected ImageView cfq;
    protected int cfr;
    protected TintedBitmapDrawable cfs;
    protected TintedBitmapDrawable cft;
    protected int cfu;
    protected int cfv;
    protected Context mContext;

    public LeBubbleView(Context context0) {
        super(context0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null, 0);
    }

    public LeBubbleView(Context context0, AttributeSet attributeSet0) {
    }

    public LeBubbleView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected int OO000(float f) {
        return (int)(f * this.mContext.getResources().getDisplayMetrics().density + 0.5f);
    }

    protected void Uuuuuuu(int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1, float f1, String s) {

        class com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView.1 extends LeStateColorDrawable {
            final int cfw;
            final LeBubbleView cfx;

            com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView.1(LeBubbleView leBubbleView0, int v, int v1) {
            }

            @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeStateColorDrawable
            protected void U(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, float f) {
        Matrix matrix0 = new Matrix();
        matrix0.postRotate(f);
        return Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), matrix0, true);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1, float f1, String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v, TypedArray typedArray0) {
    }

    public ArrowDirection getArrowDirection() {
        return this.cfn;
    }

    public int getArrowOffset() {
    }

    public String getBubbleText() {
    }

    public float getRelative() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override
    public void run() {
        int v = this.cfp.getWidth();
        int v1 = this.cfp.getHeight();
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.cfq.getLayoutParams();
        switch(com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView.2.cfe[this.cfn.ordinal()]) {
            case 2: 
            case 3: {
                this.cfu = (int)(((float)v) * this.cfo - ((float)(this.cfq.getWidth() / 2)));
                relativeLayout$LayoutParams0.setMargins(this.cfu, 0, 0, 0);
                this.Uuuuuuu(v, v1);
                return;
            }
            default: {
                this.cfu = (int)(((float)v1) * this.cfo - ((float)(this.cfq.getHeight() / 2)));
                relativeLayout$LayoutParams0.setMargins(0, this.cfu, 0, 0);
                this.Uuuuuuu(v, v1);
                return;
            }
        }
    }

    public void setBubbleText(String s) {
    }

    private void setCurDirection(int v) {
    }

    public void setCurThemeStyle(int v) {
    }

    protected void setRelativePosition(float f) {
        if((f < 0.0f)) {
            this.cfo = 0.0f;
            return;
        }
        if((f > 1.0f)) {
            this.cfo = 1.0f;
            return;
        }
        this.cfo = f;
    }

    class com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView.2 {
        static final int[] cfe;

        static {
        }
    }

}

