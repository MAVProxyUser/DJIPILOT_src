package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import androidx.collection.ArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {
    static class AnimatedVectorDrawableCompatState extends Drawable.ConstantState {
        VectorDrawableCompat aSu;
        AnimatorSet aSv;
        ArrayMap aSw;
        ArrayList mAnimators;
        int mChangingConfigurations;

        public AnimatedVectorDrawableCompatState(Context context0, AnimatedVectorDrawableCompatState animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0, Drawable.Callback drawable$Callback0, Resources resources0) {
            if(animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0 != null) {
                this.mChangingConfigurations = animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.mChangingConfigurations;
                VectorDrawableCompat vectorDrawableCompat0 = animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.aSu;
                if(vectorDrawableCompat0 != null) {
                    Drawable.ConstantState drawable$ConstantState0 = vectorDrawableCompat0.getConstantState();
                    this.aSu = resources0 == null ? ((VectorDrawableCompat)drawable$ConstantState0.newDrawable()) : ((VectorDrawableCompat)drawable$ConstantState0.newDrawable(resources0));
                    this.aSu = (VectorDrawableCompat)this.aSu.mutate();
                    this.aSu.setCallback(drawable$Callback0);
                    this.aSu.setBounds(animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.aSu.getBounds());
                    this.aSu.QQOOOOOOOOO(false);
                }
                ArrayList arrayList0 = animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.mAnimators;
                if(arrayList0 != null) {
                    int v1 = arrayList0.size();
                    this.mAnimators = new ArrayList(v1);
                    this.aSw = new ArrayMap(v1);
                    for(int v = 0; v < v1; ++v) {
                        Animator animator0 = (Animator)animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.mAnimators.get(v);
                        Animator animator1 = animator0.clone();
                        String s = (String)animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0.aSw.get(animator0);
                        animator1.setTarget(this.aSu.Illlllllllllllllllll(s));
                        this.mAnimators.add(animator1);
                        this.aSw.put(animator1, s);
                    }
                    this.qS();
                }
            }
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }

        public void qS() {
            if(this.aSv == null) {
                this.aSv = new AnimatorSet();
            }
            this.aSv.playTogether(this.mAnimators);
        }
    }

    static class AnimatedVectorDrawableDelegateState extends Drawable.ConstantState {
        private final Drawable.ConstantState aSx;

        public AnimatedVectorDrawableDelegateState(Drawable.ConstantState drawable$ConstantState0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public boolean canApplyTheme() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0, Resources.Theme resources$Theme0) {
        }
    }

    private static final String LOGTAG;
    private static final String aSm;
    private static final String aSn;
    private static final boolean aSo;
    private AnimatedVectorDrawableCompatState aSp;
    private ArgbEvaluator aSq;
    AnimatedVectorDrawableDelegateState aSr;
    private Animator.AnimatorListener aSs;
    ArrayList afp;
    final Drawable.Callback eC;
    private Context mContext;

    AnimatedVectorDrawableCompat() {
    }

    private AnimatedVectorDrawableCompat(Context context0) {
    }

    private AnimatedVectorDrawableCompat(Context context0, AnimatedVectorDrawableCompatState animatedVectorDrawableCompat$AnimatedVectorDrawableCompatState0, Resources resources0) {
    }

    public static void Wwwww(Drawable drawable0) {
    }

    public static AnimatedVectorDrawableCompat Wwwwwwwwwwwww(Context context0, int v) {
    }

    public static AnimatedVectorDrawableCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatedVectorDrawable animatedVectorDrawable0, AnimationCallback animatable2Compat$AnimationCallback0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, AnimationCallback animatable2Compat$AnimationCallback0) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationCallback animatable2Compat$AnimationCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, AnimationCallback animatable2Compat$AnimationCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Animator animator0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatedVectorDrawable animatedVectorDrawable0, AnimationCallback animatable2Compat$AnimationCallback0) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationCallback animatable2Compat$AnimationCallback0) {
        if(this.aSJ != null) {
            AnimatedVectorDrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AnimatedVectorDrawable)this.aSJ), animatable2Compat$AnimationCallback0);
            return;
        }
        if(animatable2Compat$AnimationCallback0 == null) {
            return;
        }
        if(this.afp == null) {
            this.afp = new ArrayList();
        }
        if(this.afp.contains(animatable2Compat$AnimationCallback0)) {
            return;
        }
        this.afp.add(animatable2Compat$AnimationCallback0);
        if(this.aSs == null) {
            this.aSs = new AnimatorListenerAdapter() {
                final AnimatedVectorDrawableCompat aSt;

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                    ArrayList arrayList0 = new ArrayList(this.aSt.afp);
                    int v = arrayList0.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        AnimationCallback animatable2Compat$AnimationCallback0 = (AnimationCallback)arrayList0.get(v1);
                    }
                }
            };
        }
        this.aSp.aSv.addListener(this.aSs);
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void clearColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        if(this.aSJ != null) {
            this.aSJ.draw(canvas0);
            return;
        }
        this.aSp.aSu.draw(canvas0);
        if(this.aSp.aSv.isStarted()) {
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public ColorFilter getColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.aSJ != null && Build.VERSION.SDK_INT >= 24 ? new AnimatedVectorDrawableDelegateState(this.aSJ.getConstantState()) : null;
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int getMinimumHeight() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int getMinimumWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.aSJ == null ? this.aSp.aSu.getOpacity() : this.aSJ.getOpacity();
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public boolean getPadding(Rect rect0) {
        return super.getPadding(rect0);
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int[] getState() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public Region getTransparentRegion() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0) throws XmlPullParserException, IOException {
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
        if(this.aSJ != null) {
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aSJ, resources0, xmlPullParser0, attributeSet0, resources$Theme0);
            return;
        }
        int v = xmlPullParser0.getEventType();
        int v1 = xmlPullParser0.getDepth() + 1;
        while(v != 1 && (xmlPullParser0.getDepth() >= v1 || v != 3)) {
            if(v == 2) {
                String s = xmlPullParser0.getName();
                if("animated-vector".equals(s)) {
                    TypedArray typedArray0 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, resources$Theme0, attributeSet0, AndroidResources.aRw);
                    int v2 = typedArray0.getResourceId(0, 0);
                    if(v2 != 0) {
                        VectorDrawableCompat vectorDrawableCompat0 = VectorDrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, v2, resources$Theme0);
                        vectorDrawableCompat0.QQOOOOOOOOO(false);
                        vectorDrawableCompat0.setCallback(this.eC);
                        if(this.aSp.aSu != null) {
                            this.aSp.aSu.setCallback(null);
                        }
                        this.aSp.aSu = vectorDrawableCompat0;
                    }
                    typedArray0.recycle();
                }
                else if("target".equals(s)) {
                    TypedArray typedArray1 = resources0.obtainAttributes(attributeSet0, AndroidResources.aRy);
                    String s1 = typedArray1.getString(0);
                    int v3 = typedArray1.getResourceId(1, 0);
                    if(v3 != 0) {
                        Context context0 = this.mContext;
                        if(context0 != null) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, AnimatorInflaterCompat.loadAnimator(context0, v3));
                            goto label_31;
                        }
                        typedArray1.recycle();
                        throw new IllegalStateException("Context can\'t be null when inflating animators");
                    }
                label_31:
                    typedArray1.recycle();
                }
            }
            v = xmlPullParser0.next();
        }
        this.aSp.qS();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.aSJ == null ? this.aSp.aSu.isAutoMirrored() : DrawableCompat.Wwwwwwwwwwwwww(this.aSJ);
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void jumpToCurrentState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    protected boolean onLevelChange(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    private void qR() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setChangingConfigurations(int v) {
        super.setChangingConfigurations(v);
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setFilterBitmap(boolean z) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setHotspot(float f, float f1) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public boolean setState(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int v) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }

    class androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1 implements Drawable.Callback {
        final AnimatedVectorDrawableCompat aSt;

        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1(AnimatedVectorDrawableCompat animatedVectorDrawableCompat0) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void invalidateDrawable(Drawable drawable0) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        }
    }

}

