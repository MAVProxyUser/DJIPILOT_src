package androidx.transition;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.collection.ArrayMap;
import java.util.ArrayList;

public class TransitionManager {
    static class MultiListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
        Transition aOY;
        ViewGroup mSceneRoot;

        MultiListener(Transition transition0, ViewGroup viewGroup0) {
        }

        @Override  // android.view.ViewTreeObserver$OnPreDrawListener
        public boolean onPreDraw() {

            class androidx.transition.TransitionManager.MultiListener.1 extends TransitionListenerAdapter {
                final ArrayMap aPg;
                final MultiListener aPh;

                androidx.transition.TransitionManager.MultiListener.1(MultiListener transitionManager$MultiListener0, ArrayMap arrayMap0) {
                }

                @Override  // androidx.transition.TransitionListenerAdapter
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                }
            }

        }

        @Override  // android.view.View$OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view0) {
        }

        @Override  // android.view.View$OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view0) {
            this.qE();
            TransitionManager.aPf.remove(this.mSceneRoot);
            ArrayList arrayList0 = (ArrayList)TransitionManager.qD().get(this.mSceneRoot);
            if(arrayList0 != null && arrayList0.size() > 0) {
                for(Object object0: arrayList0) {
                    ((Transition)object0).resume(this.mSceneRoot);
                }
            }
            this.aOY.clearValues(true);
        }

        private void qE() {
        }
    }

    private static final String LOG_TAG;
    private static Transition aPb;
    private ArrayMap aPc;
    private ArrayMap aPd;
    private static ThreadLocal aPe;
    static ArrayList aPf;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Transition transition0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0) {
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scene0, TransitionManager.aPb);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0, Transition transition0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Transition transition0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0, Transition transition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0) {
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scene0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scene0));
    }

    private Transition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Transition transition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0, Scene scene1, Transition transition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0, Transition transition0) {
    }

    public static void beginDelayedTransition(ViewGroup viewGroup0) {
    }

    public static void endTransitions(ViewGroup viewGroup0) {
    }

    static ArrayMap qD() {
    }
}

