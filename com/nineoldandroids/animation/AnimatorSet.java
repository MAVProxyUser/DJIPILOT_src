package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public final class AnimatorSet extends Animator {
    class AnimatorSetListener implements AnimatorListener {
        final AnimatorSet iwY;
        private AnimatorSet iwZ;

        AnimatorSetListener(AnimatorSet animatorSet0, AnimatorSet animatorSet1) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }
    }

    public class Builder {
        final AnimatorSet iwY;
        private Node ixa;

        Builder(AnimatorSet animatorSet0, Animator animator0) {
        }

        public Builder Cc(long v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }
    }

    static class Dependency {
        static final int ixb;
        static final int ixc;
        public Node ixd;
        public int ixe;

        public Dependency(Node animatorSet$Node0, int v) {
        }
    }

    static class DependencyListener implements AnimatorListener {
        private AnimatorSet iwZ;
        private Node ixf;
        private int ixg;

        public DependencyListener(AnimatorSet animatorSet0, Node animatorSet$Node0, int v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            if(this.ixg == 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
            }
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            if(this.ixg == 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
            }
        }
    }

    static class Node implements Cloneable {
        public boolean done;
        public Animator ixh;
        public ArrayList ixi;
        public ArrayList ixj;
        public ArrayList ixk;
        public ArrayList ixl;

        public Node(Animator animator0) {
            this.ixi = null;
            this.ixj = null;
            this.ixk = null;
            this.ixl = null;
            this.done = false;
            this.ixh = animator0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dependency animatorSet$Dependency0) {
        }

        public Node cEG() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    private ArrayList iwQ;
    private HashMap iwR;
    private ArrayList iwS;
    private boolean iwT;
    private AnimatorSetListener iwU;
    boolean iwV;
    private ValueAnimator iwW;
    private long mDuration;
    private long mStartDelay;
    private boolean mStarted;
    private ArrayList yc;

    public AnimatorSet Ccc(long v) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Animator Cccc(long v) {
        return this.Ccc(v);
    }

    public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorSet animatorSet0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorSet animatorSet0) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorSet animatorSet0) {
        return animatorSet0.iwR;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator[] arr_animator) {
        if(arr_animator != null) {
            this.iwT = true;
            int v = 0;
            if(arr_animator.length == 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_animator[0]);
                return;
            }
            while(v < arr_animator.length - 1) {
                Builder animatorSet$Builder0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_animator[v]);
                ++v;
                animatorSet$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_animator[v]);
            }
        }
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorSet animatorSet0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorSet animatorSet0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator[] arr_animator) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Animator cED() {
    }

    public AnimatorSet cEE() {
    }

    private void cEF() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void cancel() {
        this.iwV = true;
        if(this.isStarted()) {
            ArrayList arrayList0 = null;
            if(this.mListeners != null) {
                arrayList0 = (ArrayList)this.mListeners.clone();
                for(Object object0: arrayList0) {
                    ((AnimatorListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
            }
            if(this.iwW != null && (this.iwW.isRunning())) {
                this.iwW.cancel();
            }
            else if(this.iwS.size() > 0) {
                for(Object object1: this.iwS) {
                    ((Node)object1).ixh.cancel();
                }
            }
            if(arrayList0 != null) {
                for(Object object2: arrayList0) {
                    ((AnimatorListener)object2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
            }
            this.mStarted = false;
        }
    }

    @Override  // com.nineoldandroids.animation.Animator
    public Object clone() throws CloneNotSupportedException {
        return this.cEE();
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void end() {
        this.iwV = true;
        if(this.isStarted()) {
            if(this.iwS.size() != this.yc.size()) {
                this.cEF();
                for(Object object0: this.iwS) {
                    if(this.iwU == null) {
                        this.iwU = new AnimatorSetListener(this, this);
                    }
                    ((Node)object0).ixh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iwU);
                }
            }
            ValueAnimator valueAnimator0 = this.iwW;
            if(valueAnimator0 != null) {
                valueAnimator0.cancel();
            }
            if(this.iwS.size() > 0) {
                for(Object object1: this.iwS) {
                    ((Node)object1).ixh.end();
                }
            }
            if(this.mListeners != null) {
                for(Object object2: ((ArrayList)this.mListeners.clone())) {
                    ((AnimatorListener)object2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
            }
            this.mStarted = false;
        }
    }

    public ArrayList getChildAnimations() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.yc) {
            arrayList0.add(((Node)object0).ixh);
        }
        return arrayList0;
    }

    @Override  // com.nineoldandroids.animation.Animator
    public long getDuration() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public long getStartDelay() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public boolean isRunning() {
        for(Object object0: this.yc) {
            if(!((Node)object0).ixh.isRunning()) {
                continue;
            }
            return true;
        }
        return false;
    }

    @Override  // com.nineoldandroids.animation.Animator
    public boolean isStarted() {
        return this.mStarted;
    }

    public void playSequentially(List list0) {
    }

    public void playTogether(Collection collection0) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setInterpolator(Interpolator interpolator0) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setStartDelay(long v) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setTarget(Object object0) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setupEndValues() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setupStartValues() {
        for(Object object0: this.yc) {
            ((Node)object0).ixh.setupStartValues();
        }
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void start() {

        class com.nineoldandroids.animation.AnimatorSet.1 extends AnimatorListenerAdapter {
            boolean canceled;
            final ArrayList iwX;
            final AnimatorSet iwY;

            com.nineoldandroids.animation.AnimatorSet.1(AnimatorSet animatorSet0, ArrayList arrayList0) {
            }

            @Override  // com.nineoldandroids.animation.AnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            }

            @Override  // com.nineoldandroids.animation.AnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            }
        }

    }
}

