package com.mikepenz.iconics.animation;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;
import com.mikepenz.iconics.IconicsBrush;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KProperty;

public abstract class IconicsAnimationProcessor {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RepeatMode extends Enum {
        public static final enum RepeatMode RESTART;
        public static final enum RepeatMode REVERSE;
        private static final RepeatMode[] iuN;
        private final int valueAnimatorConst;

        static {
        }

        private RepeatMode(String s, int v, int v1) {
        }

        public final int getValueAnimatorConst$iconics_core() {
        }

        public static RepeatMode valueOf(String s) {
        }

        public static RepeatMode[] values() {
        }
    }

    static final KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final LinearInterpolator DEFAULT_INTERPOLATOR;
    public static final int INFINITE;
    private final ValueAnimator animator;
    private IconicsAnimatedDrawable drawable;
    private long duration;
    private TimeInterpolator interpolator;
    private boolean isStartImmediately;
    private boolean isStartRequested;
    private List listeners;
    private List pauseListeners;
    private final IconicsAnimationProcessor.proxyListener.1 proxyListener;
    private final Lazy proxyPauseListener$delegate;
    private int repeatCount;
    private RepeatMode repeatMode;

    static {
    }

    public IconicsAnimationProcessor() {
    }

    public IconicsAnimationProcessor(TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z) {
    }

    public IconicsAnimationProcessor(TimeInterpolator timeInterpolator0, long v, int v1, RepeatMode iconicsAnimationProcessor$RepeatMode0, boolean z, int v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public static final List access$getListeners$p(IconicsAnimationProcessor iconicsAnimationProcessor0) {
    }

    public static final List access$getPauseListeners$p(IconicsAnimationProcessor iconicsAnimationProcessor0) {
    }

    public static final void access$setListeners$p(IconicsAnimationProcessor iconicsAnimationProcessor0, List list0) {
        iconicsAnimationProcessor0.listeners = list0;
    }

    public static final void access$setPauseListeners$p(IconicsAnimationProcessor iconicsAnimationProcessor0, List list0) {
    }

    public final IconicsAnimationProcessor addListener(IconicsAnimationListener iconicsAnimationListener0) {
    }

    public final IconicsAnimationProcessor addPauseListener(IconicsAnimationPauseListener iconicsAnimationPauseListener0) {
    }

    public final void cancel() {
        this.animator.cancel();
    }

    public final void end() {
    }

    protected final float getAnimatedPercent() {
    }

    public abstract String getAnimationTag();

    protected final Rect getDrawableBounds() {
    }

    protected final int[] getDrawableState() {
    }

    public long getDuration() {
        return this.duration;
    }

    public TimeInterpolator getInterpolator() {
    }

    private final com.mikepenz.iconics.animation.IconicsAnimationProcessor.proxyPauseListener.2.1 getProxyPauseListener() {
    }

    public int getRepeatCount() {
    }

    public RepeatMode getRepeatMode() {
    }

    public final boolean isPaused() {
    }

    public final boolean isRunning() {
    }

    public boolean isStartImmediately() {
    }

    public final boolean isStarted() {
    }

    protected final void onDrawableAttached() {
    }

    protected void onDrawableDetached() {
    }

    public final void pause() {
    }

    public void processPostDraw(Canvas canvas0) {
    }

    public void processPreDraw(Canvas canvas0, IconicsBrush iconicsBrush0, IconicsBrush iconicsBrush1, IconicsBrush iconicsBrush2, IconicsBrush iconicsBrush3) {
    }

    public final void removeAllListeners() {
    }

    public final void removeListener(IconicsAnimationListener iconicsAnimationListener0) {
    }

    public final void removePauseListener(IconicsAnimationPauseListener iconicsAnimationPauseListener0) {
    }

    public final void resume() {
    }

    public final void reverse() {
    }

    public final void setDrawable$iconics_core(IconicsAnimatedDrawable iconicsAnimatedDrawable0) {
    }

    public void setDuration(long v) {
    }

    public void setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(RepeatMode iconicsAnimationProcessor$RepeatMode0) {
    }

    public void setStartImmediately(boolean z) {
    }

    public final IconicsAnimationProcessor start() {
    }
}

