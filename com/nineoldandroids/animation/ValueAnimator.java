package com.nineoldandroids.animation;

import android.os.Handler;
import android.os.Message;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashMap;

public class ValueAnimator extends Animator {
    static class AnimationHandler extends Handler {
        private AnimationHandler() {
        }

        AnimationHandler(com.nineoldandroids.animation.ValueAnimator.1 valueAnimator$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public interface AnimatorUpdateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator arg1);
    }

    public static final int INFINITE;
    public static final int RESTART;
    public static final int REVERSE;
    static final int RUNNING;
    static final int STOPPED;
    private float aNT;
    private boolean afZ;
    private ArrayList age;
    private static final TypeEvaluator ixT;
    private static final TypeEvaluator ixU;
    private long iyA;
    int iyB;
    private static long iyC;
    PropertyValuesHolder[] iyD;
    HashMap iyE;
    private static final long iyl;
    static final int iym;
    static final int iyn;
    static final int iyo;
    long iyp;
    private static ThreadLocal iyq;
    private static final ThreadLocal iyr;
    private static final ThreadLocal iys;
    private static final ThreadLocal iyt;
    private static final ThreadLocal iyu;
    private static final ThreadLocal iyv;
    private static final Interpolator iyw;
    private boolean iyx;
    private int iyy;
    private boolean iyz;
    private long mDuration;
    boolean mInitialized;
    private Interpolator mInterpolator;
    private int mRepeatCount;
    private int mRepeatMode;
    private long mStartDelay;
    long mStartTime;
    private boolean mStarted;

    static {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Animator Cccc(long v) {
    }

    public static ValueAnimator Kkkkkkkkkkkkkkkkkkkkkk(int[] arr_v) {
    }

    private boolean Mmmmmmmm(long v) {
    }

    boolean Mmmmmmmmm(long v) {
    }

    public ValueAnimator Mmmmmmmmmm(long v) {
    }

    public static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValuesHolder[] arr_propertyValuesHolder) {
        this.iyD = arr_propertyValuesHolder;
        this.iyE = new HashMap(arr_propertyValuesHolder.length);
        for(int v = 0; v < arr_propertyValuesHolder.length; ++v) {
            PropertyValuesHolder propertyValuesHolder0 = arr_propertyValuesHolder[v];
            String s = propertyValuesHolder0.getPropertyName();
            this.iyE.put(s, propertyValuesHolder0);
        }
        this.mInitialized = false;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    public static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEvaluator typeEvaluator0, Object[] arr_object) {
    }

    public static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValuesHolder[] arr_propertyValuesHolder) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0, long v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEvaluator typeEvaluator0) {
        if(typeEvaluator0 != null) {
            PropertyValuesHolder[] arr_propertyValuesHolder = this.iyD;
            if(arr_propertyValuesHolder != null && arr_propertyValuesHolder.length > 0) {
                arr_propertyValuesHolder[0].Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typeEvaluator0);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    void bJ(float f) {
        float f1 = this.mInterpolator.getInterpolation(f);
        this.aNT = f1;
        for(int v1 = 0; v1 < this.iyD.length; ++v1) {
            this.iyD[v1].bK(f1);
        }
        ArrayList arrayList0 = this.age;
        if(arrayList0 != null) {
            int v2 = arrayList0.size();
            for(int v = 0; v < v2; ++v) {
                ((AnimatorUpdateListener)this.age.get(v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Animator cED() {
    }

    public ValueAnimator cEP() {
    }

    public PropertyValuesHolder[] cET() {
    }

    public static int cEU() {
    }

    public static void cEV() {
    }

    static ThreadLocal cEW() {
    }

    static ThreadLocal cEX() {
        return ValueAnimator.iyt;
    }

    static ThreadLocal cEY() {
    }

    static ThreadLocal cEZ() {
    }

    static ThreadLocal cFa() {
    }

    static long cFb() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void cancel() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Object clone() throws CloneNotSupportedException {
        return this.cEP();
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void end() {
    }

    public float getAnimatedFraction() {
    }

    public Object getAnimatedValue() {
    }

    public Object getAnimatedValue(String s) {
    }

    public long getCurrentPlayTime() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public long getDuration() {
        return this.mDuration;
    }

    public static long getFrameDelay() {
    }

    public Interpolator getInterpolator() {
    }

    public int getRepeatCount() {
    }

    public int getRepeatMode() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public long getStartDelay() {
    }

    void initAnimation() {
        if(!this.mInitialized) {
            for(int v = 0; v < this.iyD.length; ++v) {
                this.iyD[v].init();
            }
            this.mInitialized = true;
        }
    }

    @Override  // com.nineoldandroids.animation.Animator
    public boolean isRunning() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public boolean isStarted() {
    }

    public void removeAllUpdateListeners() {
    }

    public void reverse() {
    }

    public void setCurrentPlayTime(long v) {
    }

    public void setFloatValues(float[] arr_f) {
    }

    public static void setFrameDelay(long v) {
    }

    public void setIntValues(int[] arr_v) {
        if(arr_v != null && arr_v.length != 0) {
            PropertyValuesHolder[] arr_propertyValuesHolder = this.iyD;
            if(arr_propertyValuesHolder != null && arr_propertyValuesHolder.length != 0) {
                arr_propertyValuesHolder[0].setIntValues(arr_v);
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValuesHolder[]{PropertyValuesHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", arr_v)});
            }
            this.mInitialized = false;
        }
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setInterpolator(Interpolator interpolator0) {
        if(interpolator0 != null) {
            this.mInterpolator = interpolator0;
            return;
        }
        this.mInterpolator = new LinearInterpolator();
    }

    public void setObjectValues(Object[] arr_object) {
    }

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(int v) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setStartDelay(long v) {
    }

    private void start(boolean z) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void start() {
    }

    private void startAnimation() {
    }

    @Override
    public String toString() {
        String s = "ValueAnimator@" + Integer.toHexString(this.hashCode());
        if(this.iyD != null) {
            for(int v = 0; v < this.iyD.length; ++v) {
                s = s + "\n    " + this.iyD[v].toString();
            }
        }
        return s;
    }

    private void ui() {
    }

    final class com.nineoldandroids.animation.ValueAnimator.1 extends ThreadLocal {
        protected ArrayList cFc() {
        }

        @Override
        protected Object initialValue() {
            return this.cFc();
        }
    }


    final class com.nineoldandroids.animation.ValueAnimator.2 extends ThreadLocal {
        protected ArrayList cFc() {
        }

        @Override
        protected Object initialValue() {
        }
    }


    final class com.nineoldandroids.animation.ValueAnimator.3 extends ThreadLocal {
        com.nineoldandroids.animation.ValueAnimator.3() {
            super();
        }

        protected ArrayList cFc() {
        }

        @Override
        protected Object initialValue() {
            return this.cFc();
        }
    }


    final class com.nineoldandroids.animation.ValueAnimator.4 extends ThreadLocal {
        protected ArrayList cFc() {
            return new ArrayList();
        }

        @Override
        protected Object initialValue() {
            return this.cFc();
        }
    }


    final class com.nineoldandroids.animation.ValueAnimator.5 extends ThreadLocal {
        protected ArrayList cFc() {
        }

        @Override
        protected Object initialValue() {
        }
    }

}

