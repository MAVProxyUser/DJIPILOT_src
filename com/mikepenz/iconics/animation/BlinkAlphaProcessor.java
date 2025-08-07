package com.mikepenz.iconics.animation;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import com.mikepenz.iconics.IconicsBrush;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class BlinkAlphaProcessor extends IconicsAnimationProcessor {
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
    private int maximumAlpha;
    private int minimumAlpha;
    private int repeatCount;
    private RepeatMode repeatMode;

    static {
    }

    public BlinkAlphaProcessor() {
    }

    public BlinkAlphaProcessor(int v, int v1, TimeInterpolator timeInterpolator0, long v2, int v3, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z) {
    }

    public BlinkAlphaProcessor(int v, int v1, TimeInterpolator timeInterpolator0, long v2, int v3, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z, int v4, DefaultConstructorMarker defaultConstructorMarker0) {
        TimeInterpolator timeInterpolator1 = (v4 & 4) == 0 ? timeInterpolator0 : IconicsAnimationProcessor.DEFAULT_INTERPOLATOR;
        this(((v4 & 1) == 0 ? v : 0), ((v4 & 2) == 0 ? v1 : 0xFF), timeInterpolator1, ((v4 & 8) == 0 ? v2 : BlinkAlphaProcessor.DEFAULT_DURATION), ((v4 & 16) == 0 ? v3 : -1), ((v4 & 0x20) == 0 ? iconicsAnimationProcessor$RepeatMode0 : RepeatMode.REVERSE), ((v4 & 0x40) == 0 ? z : true));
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

    public int getMaximumAlpha() {
    }

    public int getMinimumAlpha() {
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
    public void processPreDraw(Canvas canvas0, IconicsBrush iconicsBrush0, IconicsBrush iconicsBrush1, IconicsBrush iconicsBrush2, IconicsBrush iconicsBrush3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(canvas0, "canvas");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush0, "iconBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush1, "iconContourBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush2, "backgroundBrush");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsBrush3, "backgroundContourBrush");
        int v = (this.getMaximumAlpha() - this.getMinimumAlpha()) / 100;
        int v1 = (int)(this.getAnimatedPercent() * ((float)v));
        iconicsBrush0.setAlpha(v1);
        iconicsBrush1.setAlpha(v1);
        iconicsBrush2.setAlpha(v1);
        iconicsBrush3.setAlpha(v1);
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setDuration(long v) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    public void setMaximumAlpha(int v) {
    }

    public void setMinimumAlpha(int v) {
        this.minimumAlpha = v;
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setRepeatCount(int v) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setRepeatMode(RepeatMode iconicsAnimationProcessor$RepeatMode0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setStartImmediately(boolean z) {
    }
}

