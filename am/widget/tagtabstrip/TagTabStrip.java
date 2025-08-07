package am.widget.tagtabstrip;

import am.widget.basetabstrip.BaseTabStrip;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;

public class TagTabStrip extends BaseTabStrip {
    private static final int DEFAULT_SIZE;
    private static final int[] Kkkkkkkk;
    private float Kkkkkkkkk;
    private float Kkkkkkkkkk;
    private int Kkkkkkkkkkk;
    private int Kkkkkkkkkkkk;
    private float Kkkkkkkkkkkkk;
    private int Kkkkkkkkkkkkkk;
    private Drawable Kkkkkkkkkkkkkkk;
    private Drawable Kkkkkkkkkkkkkkkk;
    private Drawable Kkkkkkkkkkkkkkkkk;
    private int Kkkkkkkkkkkkkkkkkk;
    private static final int Kkkkkkkkkkkkkkkkkkk;
    private static final int Kkkkkkkkkkkkkkkkkkkk;
    private int Wwwwwwwwwwwwwwwwwwww;
    private int drawablePadding;
    private int mGravity;
    private float mScale;

    static {
        TagTabStrip.Kkkkkkkk = new int[]{0x10100AF, 0x1010171};
    }

    public TagTabStrip(Context context0) {
    }

    public TagTabStrip(Context context0, AttributeSet attributeSet0) {
    }

    public TagTabStrip(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwww() {
    }

    @Override  // am.widget.basetabstrip.BaseTabStrip
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    @Override  // am.widget.basetabstrip.BaseTabStrip
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    @Override  // am.widget.basetabstrip.BaseTabStrip
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        if(z) {
            Drawable drawable0 = new GradientDrawable();
            ((GradientDrawable)drawable0).setShape(1);
            ((GradientDrawable)drawable0).setColor(0xFF808080);
            ((GradientDrawable)drawable0).setSize(this.Kkkkkkkkkkkkkkkkkk, this.Kkkkkkkkkkkkkkkkkk);
            return drawable0;
        }
        Drawable drawable1 = new GradientDrawable();
        ((GradientDrawable)drawable1).setShape(1);
        ((GradientDrawable)drawable1).setColor(0x80808080);
        ((GradientDrawable)drawable1).setSize(this.Kkkkkkkkkkkkkkkkkk, this.Kkkkkkkkkkkkkkkkkk);
        return drawable1;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v), ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v1));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Drawable drawable1) {
    }

    public int getDrawablePadding() {
    }

    public int getGravity() {
    }

    @Override  // am.widget.basetabstrip.BaseTabStrip
    public int getItemCount() {
    }

    private int getItemHeight() {
        int v = 0;
        if(!this.Wwwwwwwwwwwwwwwwwww()) {
            return 0;
        }
        int v1 = this.Kkkkkkkkkkkkkkkkkk;
        Drawable drawable0 = this.Kkkkkkkkkkkkkkkkk;
        if(drawable0 != null) {
            v = drawable0.getIntrinsicHeight();
        }
        Drawable drawable1 = this.Kkkkkkkkkkkkkkk;
        if(drawable1 != null && this.Kkkkkkkkkkkkkkkk != null) {
            v = Math.max(drawable1.getIntrinsicHeight(), this.Kkkkkkkkkkkkkkkk.getIntrinsicHeight());
        }
        return Math.max(v1, v);
    }

    private int getItemWidth() {
    }

    public float getScale() {
    }

    private int getTotalHeight() {
    }

    private int getTotalWidth() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setDrawable(int v) {
    }

    public void setDrawable(Drawable drawable0) {
    }

    public void setDrawablePadding(int v) {
    }

    public void setGravity(int v) {
    }

    public void setScale(float f) {
    }
}

