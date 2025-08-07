package dji.publics.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import dji.publics.DJIUI.DJIRelativeLayout;

public class DJIDragLayout extends DJIRelativeLayout {
    protected int mDeltaX;
    protected int mDeltaY;
    protected int mHeight;
    protected boolean mIsDragging;
    protected boolean mSupportDrag;
    protected int mWidth;

    public DJIDragLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mIsDragging = false;
        this.mDeltaX = 0;
        this.mDeltaY = 0;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mSupportDrag = false;
    }

    @Override  // dji.publics.DJIUI.DJIRelativeLayout
    public void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    protected void trackMotion(MotionEvent motionEvent0) {
        this.trackXY(motionEvent0.getRawX(), motionEvent0.getRawY());
    }

    protected void trackXY(float f, float f1) {
    }
}

