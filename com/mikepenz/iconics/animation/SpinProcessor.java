package com.mikepenz.iconics.animation;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import com.mikepenz.iconics.IconicsBrush;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class SpinProcessor extends IconicsAnimationProcessor {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Direction extends Enum {
        public static final enum Direction CLOCKWISE;
        public static final enum Direction COUNTER_CLOCKWISE;
        private static final Direction[] iuP;
        private final int sign;

        static {
        }

        private Direction(String s, int v, int v1) {
            super(s, v);
            this.sign = v1;
        }

        public final int getSign$iconics_core() {
        }

        public static Direction valueOf(String s) {
        }

        public static Direction[] values() {
        }
    }

    public static final Companion Companion;
    public static long DEFAULT_DURATION;
    private final String animationTag;
    private Direction direction;
    private long duration;
    private TimeInterpolator interpolator;
    private boolean isDrawableShadowCleared;
    private boolean isStartImmediately;
    private int repeatCount;
    private RepeatMode repeatMode;

    static {
        SpinProcessor.Companion = new Companion(null);
        SpinProcessor.DEFAULT_DURATION = 2000L;
    }

    public SpinProcessor() {
    }

    public SpinProcessor(Direction spinProcessor$Direction0, TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z) {
    }

    public SpinProcessor(Direction spinProcessor$Direction0, TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z, int v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public String getAnimationTag() {
    }

    public Direction getDirection() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public long getDuration() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public TimeInterpolator getInterpolator() {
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
    protected void onDrawableDetached() {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void processPostDraw(Canvas canvas0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void processPreDraw(Canvas canvas0, IconicsBrush iconicsBrush0, IconicsBrush iconicsBrush1, IconicsBrush iconicsBrush2, IconicsBrush iconicsBrush3) {
    }

    public void setDirection(Direction spinProcessor$Direction0) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setDuration(long v) {
    }

    @Override  // com.mikepenz.iconics.animation.IconicsAnimationProcessor
    public void setInterpolator(TimeInterpolator timeInterpolator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(timeInterpolator0, "<set-?>");
        this.interpolator = timeInterpolator0;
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

