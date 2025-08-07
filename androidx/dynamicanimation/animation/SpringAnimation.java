package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;

public final class SpringAnimation extends DynamicAnimation {
    private static final float afS;
    private SpringForce agp;
    private float agq;
    private boolean agr;

    public SpringAnimation(FloatValueHolder floatValueHolder0) {
    }

    public SpringAnimation(Object object0, FloatPropertyCompat floatPropertyCompat0) {
    }

    public SpringAnimation(Object object0, FloatPropertyCompat floatPropertyCompat0, float f) {
    }

    public void Kkk(float f) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    void Kkkkkkkkk(float f) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    boolean Wwwwwwwwwwwww(long v) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    boolean Wwwwwwwwwwwwwwww(float f, float f1) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    float Wwwwwwwwwwwwwwwww(float f, float f1) {
    }

    public SpringAnimation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpringForce springForce0) {
        this.agp = springForce0;
        return this;
    }

    public SpringForce js() {
        return this.agp;
    }

    public void jt() {
        if(this.ju()) {
            if(Looper.myLooper() == Looper.getMainLooper()) {
                if(this.afZ) {
                    this.agr = true;
                }
                return;
            }
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
    }

    public boolean ju() {
    }

    private void jv() {
        SpringForce springForce0 = this.agp;
        if(springForce0 != null) {
            double f = (double)springForce0.jy();
            if(f <= ((double)this.aga)) {
                if(f >= ((double)this.agb)) {
                    return;
                }
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    public void start() {
    }
}

