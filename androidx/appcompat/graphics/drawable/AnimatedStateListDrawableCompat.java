package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.R.styleable;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimatedStateListDrawableCompat extends StateListDrawable {
    static class AnimatableTransition extends Transition {
        private final Animatable ec;

        AnimatableTransition(Animatable animatable0) {
            super(null);
            this.ec = animatable0;
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void start() {
            this.ec.start();
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void stop() {
            this.ec.stop();
        }
    }

    static class AnimatedStateListState extends StateListState {
        private static final long ed;
        private static final long ee;
        LongSparseArray ef;
        SparseArrayCompat eg;

        AnimatedStateListState(AnimatedStateListState animatedStateListDrawableCompat$AnimatedStateListState0, AnimatedStateListDrawableCompat animatedStateListDrawableCompat0, Resources resources0) {
        }

        @Override  // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        void IIlllllllll() {
        }

        int Kkkkkkkkkkkkkkkkk(int v) {
        }

        private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Drawable drawable0, boolean z) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Drawable drawable0, int v) {
        }

        @Override  // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        public Drawable newDrawable() {
        }

        @Override  // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        public Drawable newDrawable(Resources resources0) {
            return new AnimatedStateListDrawableCompat(this, resources0);
        }
    }

    static class AnimatedVectorDrawableTransition extends Transition {
        private final AnimatedVectorDrawableCompat eh;

        AnimatedVectorDrawableTransition(AnimatedVectorDrawableCompat animatedVectorDrawableCompat0) {
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void start() {
            this.eh.start();
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void stop() {
        }
    }

    static class AnimationDrawableTransition extends Transition {
        private final ObjectAnimator ei;
        private final boolean ej;

        AnimationDrawableTransition(AnimationDrawable animationDrawable0, boolean z, boolean z1) {
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public boolean IIllllllll() {
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void reverse() {
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void start() {
            this.ei.start();
        }

        @Override  // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        public void stop() {
        }
    }

    static class FrameInterpolator implements TimeInterpolator {
        private int[] ek;
        private int el;
        private int em;

        FrameInterpolator(AnimationDrawable animationDrawable0, boolean z) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationDrawable animationDrawable0, boolean z) {
        }

        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }

        int getTotalDuration() {
        }
    }

    static abstract class Transition {
        private Transition() {
        }

        Transition(androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.1 animatedStateListDrawableCompat$10) {
        }

        public boolean IIllllllll() {
        }

        public void reverse() {
        }

        public abstract void start();

        public abstract void stop();
    }

    private static final String LOGTAG;
    private static final String dS;
    private static final String dT;
    private static final String dU;
    private static final String dV;
    private static final String dW;
    private AnimatedStateListState dX;
    private Transition dY;
    private int dZ;
    private int ea;
    private boolean eb;

    static {
    }

    public AnimatedStateListDrawableCompat() {
    }

    AnimatedStateListDrawableCompat(AnimatedStateListState animatedStateListDrawableCompat$AnimatedStateListState0, Resources resources0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    DrawableContainerState Il() {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    StateListState Ill() {
        return this.Illll();
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    void Illl() {
    }

    AnimatedStateListState Illll() {
    }

    private boolean Kkkkkkkkkkkkkkkkkk(int v) {
        AnimationDrawableTransition animatedStateListDrawableCompat$AnimationDrawableTransition0;
        int v1;
        Transition animatedStateListDrawableCompat$Transition0 = this.dY;
        if(animatedStateListDrawableCompat$Transition0 == null) {
            v1 = this.getCurrentIndex();
        }
        else {
            if(v == this.dZ) {
                return true;
            }
            if(v == this.ea && (animatedStateListDrawableCompat$Transition0.IIllllllll())) {
                animatedStateListDrawableCompat$Transition0.reverse();
                this.dZ = this.ea;
                this.ea = v;
                return true;
            }
            v1 = this.dZ;
            animatedStateListDrawableCompat$Transition0.stop();
        }
        this.dY = null;
        this.ea = -1;
        this.dZ = -1;
        AnimatedStateListState animatedStateListDrawableCompat$AnimatedStateListState0 = this.dX;
        int v2 = animatedStateListDrawableCompat$AnimatedStateListState0.Kkkkkkkkkkkkkkkkk(v1);
        int v3 = animatedStateListDrawableCompat$AnimatedStateListState0.Kkkkkkkkkkkkkkkkk(v);
        if(v3 != 0 && v2 != 0) {
            int v4 = animatedStateListDrawableCompat$AnimatedStateListState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, v3);
            if(v4 < 0) {
                return false;
            }
            boolean z = animatedStateListDrawableCompat$AnimatedStateListState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, v3);
            this.selectDrawable(v4);
            Drawable drawable0 = this.getCurrent();
            if((drawable0 instanceof AnimationDrawable)) {
                animatedStateListDrawableCompat$AnimationDrawableTransition0 = new AnimationDrawableTransition(((AnimationDrawable)drawable0), animatedStateListDrawableCompat$AnimatedStateListState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, v3), z);
            }
            else {
                if((drawable0 instanceof AnimatedVectorDrawableCompat)) {
                    animatedStateListDrawableCompat$AnimationDrawableTransition0 = new AnimatedVectorDrawableTransition(((AnimatedVectorDrawableCompat)drawable0));
                    goto label_34;
                }
                if(!(drawable0 instanceof Animatable)) {
                    return false;
                }
                animatedStateListDrawableCompat$AnimationDrawableTransition0 = new AnimatableTransition(((Animatable)drawable0));
            }
        label_34:
            animatedStateListDrawableCompat$AnimationDrawableTransition0.start();
            this.dY = animatedStateListDrawableCompat$AnimationDrawableTransition0;
            this.ea = v1;
            this.dZ = v;
            return true;
        }
        return false;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
        TypedArray typedArray0 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, resources$Theme0, attributeSet0, styleable.AnimatedStateListDrawableCompat);
        this.setVisible(typedArray0.getBoolean(styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0);
        typedArray0.recycle();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, resources0, xmlPullParser0, attributeSet0, resources$Theme0);
        this.init();
    }

    public static AnimatedStateListDrawableCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Resources.Theme resources$Theme0) {
    }

    public static AnimatedStateListDrawableCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws IOException, XmlPullParserException {
        String s = xmlPullParser0.getName();
        if(s.equals("animated-selector")) {
            AnimatedStateListDrawableCompat animatedStateListDrawableCompat0 = new AnimatedStateListDrawableCompat();
            animatedStateListDrawableCompat0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, resources0, xmlPullParser0, attributeSet0, resources$Theme0);
            return animatedStateListDrawableCompat0;
        }
        throw new XmlPullParserException(xmlPullParser0.getPositionDescription() + ": invalid animated-selector tag " + s);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawableContainerState drawableContainer$DrawableContainerState0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    public void addState(int[] arr_v, Drawable drawable0) {
    }

    public void addState(int[] arr_v, Drawable drawable0, int v) {
    }

    public void addTransition(int v, int v1, Drawable drawable0, boolean z) {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean canApplyTheme() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void draw(Canvas canvas0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getAlpha() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public Drawable getCurrent() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void getHotspotBounds(Rect rect0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getIntrinsicHeight() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getIntrinsicWidth() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getMinimumWidth() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public int getOpacity() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void getOutline(Outline outline0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean getPadding(Rect rect0) {
    }

    private void init() {
        this.onStateChange(this.getState());
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void invalidateDrawable(Drawable drawable0) {
        super.invalidateDrawable(drawable0);
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean isAutoMirrored() {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    public boolean isStateful() {
        return true;
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void jumpToCurrentState() {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    public Drawable mutate() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean onLayoutDirectionChanged(int v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.StateListDrawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setAlpha(int v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setAutoMirrored(boolean z) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setDither(boolean z) {
        super.setDither(z);
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setEnterFadeDuration(int v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setExitFadeDuration(int v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setHotspot(float f, float f1) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
    }

    class androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.1 {
    }

}

