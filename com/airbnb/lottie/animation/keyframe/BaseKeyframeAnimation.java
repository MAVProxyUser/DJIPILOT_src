package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseKeyframeAnimation {
    public interface AnimationListener {
        void uu();
    }

    static final class EmptyKeyframeWrapper implements KeyframesWrapper {
        private EmptyKeyframeWrapper() {
        }

        EmptyKeyframeWrapper(com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.1 baseKeyframeAnimation$10) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illllllll(float f) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illlllllll(float f) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean isEmpty() {
            return true;
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public Keyframe uI() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uL() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uM() {
        }
    }

    interface KeyframesWrapper {
        boolean Illllllll(float arg1);

        boolean Illlllllll(float arg1);

        boolean isEmpty();

        Keyframe uI();

        float uL();

        float uM();
    }

    static final class KeyframesWrapperImpl implements KeyframesWrapper {
        private final List bfN;
        private Keyframe bfO;
        private Keyframe bfP;
        private float bfQ;

        KeyframesWrapperImpl(List list0) {
        }

        private Keyframe Illlllll(float f) {
            Keyframe keyframe0 = (Keyframe)this.bfN.get(this.bfN.size() - 1);
            if((f >= keyframe0.wi())) {
                return keyframe0;
            }
            for(int v = this.bfN.size() - 2; v >= 1; --v) {
                Keyframe keyframe1 = (Keyframe)this.bfN.get(v);
                if(this.bfO != keyframe1 && (keyframe1.IIllllllll(f))) {
                    return keyframe1;
                }
            }
            return (Keyframe)this.bfN.get(0);
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illllllll(float f) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illlllllll(float f) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean isEmpty() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public Keyframe uI() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uL() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uM() {
        }
    }

    static final class SingleKeyframeWrapper implements KeyframesWrapper {
        private float bfQ;
        private final Keyframe bfR;

        SingleKeyframeWrapper(List list0) {
            this.bfQ = -1.0f;
            this.bfR = (Keyframe)list0.get(0);
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illllllll(float f) {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean Illlllllll(float f) {
            return this.bfR.isStatic() ^ 1;
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public boolean isEmpty() {
            return false;
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public Keyframe uI() {
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uL() {
            return this.bfR.wi();
        }

        @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapper
        public float uM() {
        }
    }

    private float bcx;
    private boolean bfH;
    private final KeyframesWrapper bfI;
    protected LottieValueCallback bfJ;
    private Object bfK;
    private float bfL;
    private float bfM;
    final List listeners;

    BaseKeyframeAnimation(List list0) {
        this.listeners = new ArrayList(1);
        this.bfH = false;
        this.bcx = 0.0f;
        this.bfK = null;
        this.bfL = -1.0f;
        this.bfM = -1.0f;
        this.bfI = BaseKeyframeAnimation.Wwwwwwwwwwww(list0);
    }

    private static KeyframesWrapper Wwwwwwwwwwww(List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationListener baseKeyframeAnimation$AnimationListener0) {
        this.listeners.add(baseKeyframeAnimation$AnimationListener0);
    }

    abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe arg1, float arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieValueCallback lottieValueCallback0) {
    }

    public float getProgress() {
    }

    public Object getValue() {
    }

    public void setProgress(float f) {
    }

    public void uH() {
    }

    protected Keyframe uI() {
    }

    float uJ() {
    }

    protected float uK() {
    }

    private float uL() {
    }

    float uM() {
    }

    public void up() {
    }

    class com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.1 {
    }

}

