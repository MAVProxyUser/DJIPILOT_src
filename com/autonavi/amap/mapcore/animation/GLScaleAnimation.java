package com.autonavi.amap.mapcore.animation;

public class GLScaleAnimation extends GLAnimation {
    private float mFromX;
    private float mFromY;
    private float mPivotX;
    private float mPivotY;
    private float mToX;
    private float mToY;

    public GLScaleAnimation(float f, float f1, float f2, float f3) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    protected void applyTransformation(float f, GLTransformation gLTransformation0) {
        float f2;
        float f1 = 1.0f;
        if(this.mFromX != 1.0f) {
            f2 = this.mFromX + (this.mToX - this.mFromX) * f;
        }
        else if(this.mToX != 1.0f) {
            f2 = this.mFromX + (this.mToX - this.mFromX) * f;
        }
        else {
            f2 = 1.0f;
        }
        if(((this.mFromY != 1.0f)) || this.mToY != 1.0f) {
            f1 = this.mFromY + (this.mToY - this.mFromY) * f;
        }
        if(this.mPivotX == 0.0f && this.mPivotY == 0.0f) {
            gLTransformation0.scaleX = (double)f2;
            gLTransformation0.scaleY = (double)f1;
            return;
        }
        gLTransformation0.scaleX = (double)f2;
        gLTransformation0.scaleY = (double)f1;
    }
}

