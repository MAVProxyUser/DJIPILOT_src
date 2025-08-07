package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;

public class PagerTabStrip extends PagerTitleStrip {
    private static final String TAG;
    private static final int aUM;
    private static final int aUN;
    private static final int aUO;
    private static final int aUP;
    private static final int aUQ;
    private static final int aUR;
    private static final int aUS;
    private int aUT;
    private int aUU;
    private int aUV;
    private int aUW;
    private int aUX;
    private int aUY;
    private final Paint aUZ;
    private int aVa;
    private boolean aVb;
    private boolean aVc;
    private int aVd;
    private boolean aVe;
    private float aeH;
    private float aeI;
    private final Rect mTempRect;
    private int mTouchSlop;

    public PagerTabStrip(Context context0) {
    }

    public PagerTabStrip(Context context0, AttributeSet attributeSet0) {

        class androidx.viewpager.widget.PagerTabStrip.1 implements View.OnClickListener {
            final PagerTabStrip aVf;

            androidx.viewpager.widget.PagerTabStrip.1(PagerTabStrip pagerTabStrip0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class androidx.viewpager.widget.PagerTabStrip.2 implements View.OnClickListener {
            final PagerTabStrip aVf;

            androidx.viewpager.widget.PagerTabStrip.2(PagerTabStrip pagerTabStrip0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // androidx.viewpager.widget.PagerTitleStrip
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, boolean z) {
        int v1 = this.getHeight();
        int v2 = this.aVh.getLeft() - this.aUY;
        int v3 = this.aVh.getRight();
        int v4 = v1 - this.aUU;
        this.mTempRect.set(v2, v4, v3 + this.aUY, v1);
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, f, z);
        this.aVa = (int)(Math.abs(f - 0.5f) * 2.0f * 255.0f);
        int v5 = this.aVh.getLeft() - this.aUY;
        int v6 = this.aVh.getRight();
        this.mTempRect.union(v5, v4, v6 + this.aUY, v1);
        this.invalidate(this.mTempRect);
    }

    public boolean getDrawFullUnderline() {
    }

    @Override  // androidx.viewpager.widget.PagerTitleStrip
    int getMinHeight() {
    }

    public int getTabIndicatorColor() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
    }

    public void setDrawFullUnderline(boolean z) {
    }

    @Override  // android.view.View
    public void setPadding(int v, int v1, int v2, int v3) {
        int v4 = this.aUV;
        if(v3 < v4) {
            v3 = v4;
        }
        super.setPadding(v, v1, v2, v3);
    }

    public void setTabIndicatorColor(int v) {
    }

    public void setTabIndicatorColorResource(int v) {
    }

    @Override  // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int v) {
    }
}

