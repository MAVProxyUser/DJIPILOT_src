package com.autonavi.amap.mapcore.animation;

import com.amap.api.maps.model.animation.Animation;
import java.util.ArrayList;
import java.util.List;

public class GLAnimationSet extends GLAnimation {
    private static final int PROPERTY_CHANGE_BOUNDS_MASK;
    private static final int PROPERTY_DURATION_MASK;
    private static final int PROPERTY_FILL_AFTER_MASK;
    private static final int PROPERTY_FILL_BEFORE_MASK;
    private static final int PROPERTY_MORPH_MATRIX_MASK;
    private static final int PROPERTY_REPEAT_MODE_MASK;
    private static final int PROPERTY_SHARE_INTERPOLATOR_MASK;
    private static final int PROPERTY_START_OFFSET_MASK;
    private ArrayList mAnimations;
    private boolean mDirty;
    private int mFlags;
    private boolean mHasAlpha;
    private long mLastEnd;
    private GLTransformation mTempTransformation;

    public GLAnimationSet(boolean z) {
    }

    public void addAnimation(Animation animation0) {
    }

    public void cleanAnimation() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public GLAnimation clone() throws CloneNotSupportedException {
    }

    public GLAnimationSet clone() throws CloneNotSupportedException {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public long computeDurationHint() {
    }

    public List getAnimations() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public long getDuration() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public long getStartTime() {
        int v = this.mAnimations.size();
        ArrayList arrayList0 = this.mAnimations;
        long v1 = 0x7FFFFFFFFFFFFFFFL;
        for(int v2 = 0; v2 < v; ++v2) {
            v1 = Math.min(v1, ((GLAnimation)arrayList0.get(v2)).getStartTime());
        }
        return v1;
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public boolean getTransformation(long v, GLTransformation gLTransformation0) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public boolean hasAlpha() {
    }

    private void init() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void initialize() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void reset() {
        super.reset();
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void restrictDuration(long v) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void scaleCurrentDuration(float f) {
        ArrayList arrayList0 = this.mAnimations;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((GLAnimation)arrayList0.get(v1)).scaleCurrentDuration(f);
        }
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setDuration(long v) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setFillAfter(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setFillBefore(boolean z) {
        this.mFlags |= 2;
        super.setFillBefore(z);
    }

    private void setFlag(int v, boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setRepeatMode(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setStartOffset(long v) {
        this.mFlags |= 8;
        super.setStartOffset(v);
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public void setStartTime(long v) {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public boolean willChangeBounds() {
    }

    @Override  // com.autonavi.amap.mapcore.animation.GLAnimation
    public boolean willChangeTransformationMatrix() {
        return (this.mFlags & 0x40) == 0x40;
    }
}

