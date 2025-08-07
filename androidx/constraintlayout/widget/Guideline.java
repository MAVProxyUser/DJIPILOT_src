package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

public class Guideline extends View {
    public Guideline(Context context0) {
    }

    public Guideline(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        super.setVisibility(8);
    }

    public Guideline(Context context0, AttributeSet attributeSet0, int v) {
    }

    public Guideline(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        this.setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int v) {
    }

    public void setGuidelineEnd(int v) {
        LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)this.getLayoutParams();
        constraintLayout$LayoutParams0.DS = v;
        this.setLayoutParams(constraintLayout$LayoutParams0);
    }

    public void setGuidelinePercent(float f) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

