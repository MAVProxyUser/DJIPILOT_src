package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path.Direction;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import dji.publics.DJIUI.DJIStateImageView;

public class RoundImageView extends DJIStateImageView {
    private int coB;
    private boolean coC;
    private Path fr;
    private Paint mPaint;

    public RoundImageView(Context context0, AttributeSet attributeSet0) {
    }

    private void Te() {
        if(this.fr == null) {
            this.fr = new Path();
            int v = this.getWidth();
            int v1 = this.getHeight();
            if(this.coC) {
                this.coB = v / 2;
            }
            this.fr.addRoundRect(new RectF(0.0f, 0.0f, ((float)v), ((float)v1)), ((float)this.coB), ((float)this.coB), Path.Direction.CW);
        }
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    private void init() {
    }

    public void setBeCircle(boolean z) {
    }

    public void setRound(int v) {
    }
}

