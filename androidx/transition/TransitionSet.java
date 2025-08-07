package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public class TransitionSet extends Transition {
    static class TransitionSetListener extends TransitionListenerAdapter {
        TransitionSet aPs;

        TransitionSetListener(TransitionSet transitionSet0) {
        }

        @Override  // androidx.transition.TransitionListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.TransitionListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }
    }

    public static final int ORDERING_SEQUENTIAL;
    public static final int ORDERING_TOGETHER;
    private static final int aPi;
    private static final int aPj;
    private static final int aPk;
    private static final int aPl;
    private ArrayList aPm;
    private boolean aPn;
    int aPo;
    private int aPp;
    boolean mStarted;

    public TransitionSet() {
        this.aPm = new ArrayList();
        this.aPn = true;
        this.mStarted = false;
        this.aPp = 0;
    }

    public TransitionSet(Context context0, AttributeSet attributeSet0) {
    }

    public TransitionSet Illllllllllllllllllll(String s) {
    }

    public TransitionSet Illlllllllllllllllllll(String s) {
        for(int v = 0; v < this.aPm.size(); ++v) {
            ((Transition)this.aPm.get(v)).addTarget(s);
        }
        return (TransitionSet)super.addTarget(s);
    }

    public TransitionSet Kkkkkkkkkkkkkkkkkkkkkkkkkk(long v) {
    }

    public TransitionSet Www(long v) {
    }

    public TransitionSet Wwwwwwwwwwwwww(Class class0) {
    }

    public TransitionSet Wwwwwwwwwwwwwww(Class class0) {
        for(int v = 0; v < this.aPm.size(); ++v) {
            ((Transition)this.aPm.get(v)).addTarget(class0);
        }
        return (TransitionSet)super.addTarget(class0);
    }

    TransitionSet Wwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public TransitionSet Wwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
    }

    public TransitionSet Wwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
    }

    public TransitionSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionListener transition$TransitionListener0) {
    }

    public TransitionSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeInterpolator timeInterpolator0) {
    }

    public TransitionSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionListener transition$TransitionListener0) {
    }

    @Override  // androidx.transition.Transition
    public Transition addListener(TransitionListener transition$TransitionListener0) {
    }

    @Override  // androidx.transition.Transition
    public Transition addTarget(int v) {
    }

    @Override  // androidx.transition.Transition
    public Transition addTarget(View view0) {
    }

    @Override  // androidx.transition.Transition
    public Transition addTarget(Class class0) {
        return this.Wwwwwwwwwwwwwww(class0);
    }

    @Override  // androidx.transition.Transition
    public Transition addTarget(String s) {
    }

    @Override  // androidx.transition.Transition
    protected void cancel() {
    }

    @Override  // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    void capturePropagationValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public Transition clone() {
    }

    @Override  // androidx.transition.Transition
    public Object clone() throws CloneNotSupportedException {
    }

    public TransitionSet cm(int v) {
    }

    public Transition cn(int v) {
    }

    public TransitionSet co(int v) {
    }

    public TransitionSet cp(int v) {
    }

    @Override  // androidx.transition.Transition
    protected void createAnimators(ViewGroup viewGroup0, TransitionValuesMaps transitionValuesMaps0, TransitionValuesMaps transitionValuesMaps1, ArrayList arrayList0, ArrayList arrayList1) {
    }

    public TransitionSet d(View view0) {
    }

    public TransitionSet e(View view0) {
    }

    @Override  // androidx.transition.Transition
    public Transition excludeTarget(int v, boolean z) {
        for(int v1 = 0; v1 < this.aPm.size(); ++v1) {
            ((Transition)this.aPm.get(v1)).excludeTarget(v, z);
        }
        return super.excludeTarget(v, z);
    }

    @Override  // androidx.transition.Transition
    public Transition excludeTarget(View view0, boolean z) {
    }

    @Override  // androidx.transition.Transition
    public Transition excludeTarget(Class class0, boolean z) {
    }

    @Override  // androidx.transition.Transition
    public Transition excludeTarget(String s, boolean z) {
    }

    @Override  // androidx.transition.Transition
    void forceToEnd(ViewGroup viewGroup0) {
        super.forceToEnd(viewGroup0);
        int v = this.aPm.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Transition)this.aPm.get(v1)).forceToEnd(viewGroup0);
        }
    }

    public int getOrdering() {
    }

    public int getTransitionCount() {
        return this.aPm.size();
    }

    @Override  // androidx.transition.Transition
    public void pause(View view0) {
    }

    private void qF() {
    }

    @Override  // androidx.transition.Transition
    public Transition removeListener(TransitionListener transition$TransitionListener0) {
    }

    @Override  // androidx.transition.Transition
    public Transition removeTarget(int v) {
    }

    @Override  // androidx.transition.Transition
    public Transition removeTarget(View view0) {
    }

    @Override  // androidx.transition.Transition
    public Transition removeTarget(Class class0) {
        return this.Wwwwwwwwwwwwww(class0);
    }

    @Override  // androidx.transition.Transition
    public Transition removeTarget(String s) {
    }

    @Override  // androidx.transition.Transition
    public void resume(View view0) {
        super.resume(view0);
        int v = this.aPm.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Transition)this.aPm.get(v1)).resume(view0);
        }
    }

    @Override  // androidx.transition.Transition
    protected void runAnimators() {

        class androidx.transition.TransitionSet.1 extends TransitionListenerAdapter {
            final Transition aPq;
            final TransitionSet aPr;

            androidx.transition.TransitionSet.1(Transition transition0) {
                TransitionSet.this = transitionSet0;
                this.aPq = transition0;
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        }

    }

    @Override  // androidx.transition.Transition
    void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int v = this.aPm.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Transition)this.aPm.get(v1)).setCanRemoveViews(z);
        }
    }

    @Override  // androidx.transition.Transition
    public Transition setDuration(long v) {
    }

    @Override  // androidx.transition.Transition
    public void setEpicenterCallback(EpicenterCallback transition$EpicenterCallback0) {
    }

    @Override  // androidx.transition.Transition
    public Transition setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    @Override  // androidx.transition.Transition
    public void setPathMotion(PathMotion pathMotion0) {
    }

    @Override  // androidx.transition.Transition
    public void setPropagation(TransitionPropagation transitionPropagation0) {
        super.setPropagation(transitionPropagation0);
        this.aPp |= 2;
        int v = this.aPm.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Transition)this.aPm.get(v1)).setPropagation(transitionPropagation0);
        }
    }

    @Override  // androidx.transition.Transition
    Transition setSceneRoot(ViewGroup viewGroup0) {
        return this.Wwwwwwwwwwwwwwww(viewGroup0);
    }

    @Override  // androidx.transition.Transition
    public Transition setStartDelay(long v) {
    }

    @Override  // androidx.transition.Transition
    String toString(String s) {
    }
}

