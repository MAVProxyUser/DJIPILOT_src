package com.dji.industry.pandora.uikit.materialdialogs.color;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class CircleView extends FrameLayout {
    private final int ckN;
    private final int ckO;
    private final Paint ckP;
    private final Paint ckQ;
    private final Paint ckR;
    private boolean selected;

    public CircleView(Context context0) {
        this(context0, null, 0);
    }

    public CircleView(Context context0, AttributeSet attributeSet0) {
    }

    public CircleView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public static int Wwwwwwwwwwww(int v, float f) {
    }

    private static int im(int v) {
    }

    public static int in(int v) {
    }

    public static int io(int v) {
        return CircleView.Wwwwwwwwwwww(v, 1.1f);
    }

    private Drawable ip(int v) {
        ShapeDrawable shapeDrawable0 = new ShapeDrawable(new OvalShape());
        shapeDrawable0.getPaint().setColor(CircleView.im(CircleView.io(v)));
        Drawable drawable0 = new StateListDrawable();
        ((StateListDrawable)drawable0).addState(new int[]{0x10100A7}, shapeDrawable0);
        return drawable0;
    }

    public void iq(int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        int v = this.getMeasuredWidth() / 2;
        if(this.selected) {
            int v1 = v - this.ckO;
            canvas0.drawCircle(((float)(this.getMeasuredWidth() / 2)), ((float)(this.getMeasuredHeight() / 2)), ((float)v), this.ckP);
            canvas0.drawCircle(((float)(this.getMeasuredWidth() / 2)), ((float)(this.getMeasuredHeight() / 2)), ((float)v1), this.ckQ);
            canvas0.drawCircle(((float)(this.getMeasuredWidth() / 2)), ((float)(this.getMeasuredHeight() / 2)), ((float)(v1 - this.ckN)), this.ckR);
            return;
        }
        canvas0.drawCircle(((float)(this.getMeasuredWidth() / 2)), ((float)(this.getMeasuredHeight() / 2)), ((float)v), this.ckR);
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public void setActivated(boolean z) {
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        this.update(v);
        this.requestLayout();
        this.invalidate();
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        this.setBackgroundColor(DialogUtils.Wwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
    }

    private void update(int v) {
    }
}

