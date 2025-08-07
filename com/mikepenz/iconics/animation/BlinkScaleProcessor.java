package com.mikepenz.iconics.animation;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.mikepenz.iconics.IconicsBrush;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class BlinkScaleProcessor extends IconicsAnimationProcessor {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public static final Companion Companion;
    public static long DEFAULT_DURATION;
    private final String animationTag;
    private long duration;
    private TimeInterpolator interpolator;
    private boolean isStartImmediately;
    private float maximumScale;
    private float minimumScale;
    private int repeatCount;
    private RepeatMode repeatMode;

    static {
        BlinkScaleProcessor.Companion = new Companion(null);
        BlinkScaleProcessor.DEFAULT_DURATION = 500L;
    }

    public BlinkScaleProcessor() {
    }

    public BlinkScaleProcessor(float f, float f1, TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z) {
    }

    public BlinkScaleProcessor(float f, float f1, TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z, int v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public String getAnimationTag() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public long getDuration() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public TimeInterpolator getInterpolator() {
    }

    public float getMaximumScale() {
    }

    public float getMinimumScale() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public int getRepeatCount() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public RepeatMode getRepeatMode() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public boolean isStartImmediately() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void processPostDraw(Canvas canvas0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void processPreDraw(Canvas canvas0, IconicsBrush iconicsBrush0, IconicsBrush iconicsBrush1, IconicsBrush iconicsBrush2, IconicsBrush iconicsBrush3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(canvas0, "canvas");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush0, "iconBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush1, "iconContourBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush2, "backgroundBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush3, "backgroundContourBrush");
        float f = this.getAnimatedPercent() * ((this.getMaximumScale() - this.getMinimumScale()) / 100.0f);
        Rect rect0 = this.getDrawableBounds();
        if(rect0 != null) {
            canvas0.save();
            canvas0.scale(f, f, ((float)(rect0.width() / 2)), ((float)(rect0.height() / 2)));
        }
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setDuration(long v) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    public void setMaximumScale(float f) {
    }

    public void setMinimumScale(float f) {
        this.minimumScale = f;
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setRepeatCount(int v) {
        this.repeatCount = v;
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setRepeatMode(RepeatMode iconicsAnimationProcessor$RepeatMode0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setStartImmediately(boolean z) {
    }
}

