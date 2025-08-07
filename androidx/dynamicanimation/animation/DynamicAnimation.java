package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;

public abstract class DynamicAnimation implements AnimationFrameCallback {
    static class MassState {
        float afU;
        float afV;

    }

    public interface OnAnimationEndListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DynamicAnimation arg1, boolean arg2, float arg3, float arg4);
    }

    public interface OnAnimationUpdateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DynamicAnimation arg1, float arg2, float arg3);
    }

    public static abstract class ViewProperty extends FloatPropertyCompat {
        private ViewProperty(String s) {
        }

        ViewProperty(String s, androidx.dynamicanimation.animation.DynamicAnimation.1 dynamicAnimation$10) {
        }
    }

    public static final ViewProperty afA;
    public static final ViewProperty afB;
    public static final ViewProperty afC;
    public static final ViewProperty afD;
    public static final ViewProperty afE;
    public static final ViewProperty afF;
    public static final ViewProperty afG;
    public static final ViewProperty afH;
    public static final ViewProperty afI;
    public static final ViewProperty afJ;
    public static final ViewProperty afK;
    public static final ViewProperty afL;
    public static final ViewProperty afM;
    public static final ViewProperty afN;
    public static final float afO;
    public static final float afP;
    public static final float afQ;
    public static final float afR;
    private static final float afS;
    private static final float afT;
    float afU;
    float afV;
    boolean afW;
    final Object afX;
    final FloatPropertyCompat afY;
    boolean afZ;
    float aga;
    float agb;
    private float agc;
    private final ArrayList agd;
    private final ArrayList age;
    private long mLastFrameTime;

    static {
    }

    DynamicAnimation(FloatValueHolder floatValueHolder0) {

        class androidx.dynamicanimation.animation.DynamicAnimation.15 extends FloatPropertyCompat {
            final FloatValueHolder agf;
            final DynamicAnimation agg;

            androidx.dynamicanimation.animation.DynamicAnimation.15(DynamicAnimation dynamicAnimation0, String s, FloatValueHolder floatValueHolder0) {
            }

            @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
            public float Www(Object object0) {
            }

            @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
            public void setValue(Object object0, float f) {
            }
        }

    }

    DynamicAnimation(Object object0, FloatPropertyCompat floatPropertyCompat0) {
    }

    private void IIlllll(boolean z) {
        this.afZ = false;
        AnimationHandler.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.mLastFrameTime = 0L;
        this.afW = false;
        for(int v = 0; v < this.agd.size(); ++v) {
            if(this.agd.get(v) != null) {
                ((OnAnimationEndListener)this.agd.get(v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, z, this.afV, this.afU);
            }
        }
        DynamicAnimation.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.agd);
    }

    abstract void Kkkkkkkkk(float arg1);

    void Kkkkkkkkkk(float f) {
        this.afY.setValue(this.afX, f);
        for(int v = 0; v < this.age.size(); ++v) {
            if(this.age.get(v) != null) {
                ((OnAnimationUpdateListener)this.age.get(v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.afV, this.afU);
            }
        }
        DynamicAnimation.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.age);
    }

    public DynamicAnimation Kkkkkkkkkkk(float f) {
        if(f > 0.0f) {
            this.agc = f;
            this.Kkkkkkkkk(f * 0.75f);
            return this;
        }
        throw new IllegalArgumentException("Minimum visible change must be positive.");
    }

    public DynamicAnimation Kkkkkkkkkkkk(float f) {
    }

    public DynamicAnimation Kkkkkkkkkkkkk(float f) {
        this.aga = f;
        return this;
    }

    public DynamicAnimation Kkkkkkkkkkkkkk(float f) {
    }

    public DynamicAnimation Kkkkkkkkkkkkkkk(float f) {
    }

    abstract boolean Wwwwwwwwwwwww(long arg1);

    @Override  // androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback
    public boolean Wwwwwwwwwwwwww(long v) {
    }

    abstract boolean Wwwwwwwwwwwwwwww(float arg1, float arg2);

    abstract float Wwwwwwwwwwwwwwwww(float arg1, float arg2);

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAnimationEndListener dynamicAnimation$OnAnimationEndListener0) {
        DynamicAnimation.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.agd, dynamicAnimation$OnAnimationEndListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAnimationUpdateListener dynamicAnimation$OnAnimationUpdateListener0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Object object0) {
        int v = arrayList0.indexOf(object0);
        if(v >= 0) {
            arrayList0.set(v, null);
        }
    }

    public DynamicAnimation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAnimationEndListener dynamicAnimation$OnAnimationEndListener0) {
        if(!this.agd.contains(dynamicAnimation$OnAnimationEndListener0)) {
            this.agd.add(dynamicAnimation$OnAnimationEndListener0);
        }
        return this;
    }

    public DynamicAnimation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAnimationUpdateListener dynamicAnimation$OnAnimationUpdateListener0) {
    }

    public void cancel() {
    }

    public boolean isRunning() {
    }

    public float jm() {
    }

    private void jn() {
    }

    float jo() {
        return this.agc * 0.75f;
    }

    private float jp() {
    }

    public void start() {
        if(Looper.myLooper() == Looper.getMainLooper()) {
            if(!this.afZ) {
                this.jn();
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    final class androidx.dynamicanimation.animation.DynamicAnimation.10 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.10(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
            this.Wwwwwwwwwwwwwww(((View)object0), f);
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.11 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.11(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.12 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.12(String s) {
            super(s, null);
        }

        public float Oooo(View view0) {
            return view0.getAlpha();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.13 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.13(String s) {
        }

        public float Oooo(View view0) {
            return (float)view0.getScrollX();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
            view0.setScrollX(((int)f));
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.14 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.14(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.1 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.1(String s) {
        }

        public float Oooo(View view0) {
            return view0.getTranslationX();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.2 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.2(String s) {
        }

        public float Oooo(View view0) {
            return view0.getTranslationY();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.3 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.3(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
            this.Wwwwwwwwwwwwwww(((View)object0), f);
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.4 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.4(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
            return this.Oooo(((View)object0));
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.5 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.5(String s) {
        }

        public float Oooo(View view0) {
            return view0.getScaleY();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.6 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.6(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
            this.Wwwwwwwwwwwwwww(((View)object0), f);
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.7 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.7(String s) {
        }

        public float Oooo(View view0) {
            return view0.getRotationX();
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
            view0.setRotationX(f);
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.8 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.8(String s) {
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
        }
    }


    final class androidx.dynamicanimation.animation.DynamicAnimation.9 extends ViewProperty {
        androidx.dynamicanimation.animation.DynamicAnimation.9(String s) {
            super(s, null);
        }

        public float Oooo(View view0) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float Www(Object object0) {
        }

        public void Wwwwwwwwwwwwwww(View view0, float f) {
        }

        @Override  // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object object0, float f) {
            this.Wwwwwwwwwwwwwww(((View)object0), f);
        }
    }

}

