package dji.publics.DJIUI;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

public class DJIDragLayout extends DJIRelativeLayout {
    protected int mDeltaX;
    protected int mDeltaY;
    protected int mHeight;
    protected boolean mIsDragging;
    protected boolean mSupportDrag;
    protected int mWidth;

    public DJIDragLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.publics.DJIUI.DJIRelativeLayout
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.mSupportDrag) {
            switch(motionEvent0.getAction()) {
                case 0: {
                    this.mIsDragging = true;
                    this.mDeltaX = (int)motionEvent0.getX();
                    this.mDeltaY = (int)motionEvent0.getY();
                    this.getParent().requestDisallowInterceptTouchEvent(true);
                    return this.mIsDragging;
                }
                case 2: {
                    if(this.mIsDragging) {
                        this.trackMotion(motionEvent0);
                        return this.mIsDragging;
                    }
                    break;
                }
                case 1: 
                case 3: {
                    if(this.mIsDragging) {
                        this.mIsDragging = false;
                        return this.mIsDragging;
                    }
                    break;
                }
                default: {
                    return this.mIsDragging;
                }
            }
        }
        return this.mIsDragging;
    }

    protected void trackMotion(MotionEvent motionEvent0) {
    }

    protected void trackXY(float f, float f1) {
        this.setX(f - ((float)(this.mWidth / 2)));
        this.setY(f1 - ((float)(this.mHeight / 2)));
    }
}

