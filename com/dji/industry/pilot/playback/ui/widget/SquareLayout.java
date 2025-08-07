package com.dji.industry.pilot.playback.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.widget.ConstraintLayout;

public class SquareLayout extends ConstraintLayout {
    public SquareLayout(Context context0) {
    }

    public SquareLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public SquareLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // androidx.constraintlayout.widget.ConstraintLayout
    public void onMeasure(int v, int v1) {
        this.setMeasuredDimension(SquareLayout.getDefaultSize(0, v), SquareLayout.getDefaultSize(0, v1));
        int v2 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0x40000000);
        super.onMeasure(v2, v2);
    }
}

