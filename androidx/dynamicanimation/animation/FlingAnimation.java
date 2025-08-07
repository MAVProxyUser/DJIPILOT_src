package androidx.dynamicanimation.animation;

public final class FlingAnimation extends DynamicAnimation {
    static final class DragForce implements Force {
        private static final float agi;
        private static final float agj;
        private float agk;
        private float agl;
        private final MassState agm;

        void Kkkk(float f) {
            this.agk = f * -4.2f;
        }

        void Kkkkkkkkk(float f) {
        }

        @Override  // androidx.dynamicanimation.animation.Force
        public boolean Wwwwwwwwwwwwwwww(float f, float f1) {
        }

        @Override  // androidx.dynamicanimation.animation.Force
        public float Wwwwwwwwwwwwwwwww(float f, float f1) {
            return f1 * this.agk;
        }

        MassState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, long v) {
        }

        float jr() {
        }
    }

    private final DragForce agh;

    public FlingAnimation(FloatValueHolder floatValueHolder0) {
    }

    public FlingAnimation(Object object0, FloatPropertyCompat floatPropertyCompat0) {
    }

    public FlingAnimation Kkkkk(float f) {
        super.Kkkkkkkkkkkkkk(f);
        return this;
    }

    public FlingAnimation Kkkkkk(float f) {
    }

    public FlingAnimation Kkkkkkk(float f) {
    }

    public FlingAnimation Kkkkkkkk(float f) {
        if(f > 0.0f) {
            this.agh.Kkkk(f);
            return this;
        }
        throw new IllegalArgumentException("Friction must be positive");
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    void Kkkkkkkkk(float f) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    public DynamicAnimation Kkkkkkkkkkkk(float f) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    public DynamicAnimation Kkkkkkkkkkkkk(float f) {
    }

    @Override  // androidx.dynamicanimation.animation.DynamicAnimation
    public DynamicAnimation Kkkkkkkkkkkkkk(float f) {
        return this.Kkkkk(f);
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

    public float jq() {
        return this.agh.jr();
    }
}

