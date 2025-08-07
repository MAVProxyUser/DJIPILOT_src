package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public abstract class Visibility extends Transition {
    static class DisappearListener extends AnimatorListenerAdapter implements AnimatorPauseListenerCompat, TransitionListener {
        private final boolean aQB;
        private boolean aQC;
        private final ViewGroup aov;
        boolean jC;
        private final int jD;
        private final View mView;

        DisappearListener(View view0, int v, boolean z) {
        }

        @Override  // androidx.transition.Transition$TransitionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.Transition$TransitionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            this.suppressLayout(true);
        }

        @Override  // androidx.transition.Transition$TransitionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.Transition$TransitionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.Transition$TransitionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter, androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat
        public void onAnimationPause(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationRepeat(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter, androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat
        public void onAnimationResume(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }

        private void qP() {
        }

        private void suppressLayout(boolean z) {
        }
    }

    public @interface Mode {
    }

    static class VisibilityInfo {
        ViewGroup aNx;
        boolean aQD;
        boolean aQE;
        int aQF;
        int aQG;
        ViewGroup aQH;

    }

    public static final int MODE_IN;
    public static final int MODE_OUT;
    private static final String aMg;
    private static final String[] aMj;
    static final String aQv;
    private static final String aQw;
    private int aQx;

    static {
    }

    public Visibility() {
    }

    public Visibility(Context context0, AttributeSet attributeSet0) {
    }

    private VisibilityInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, TransitionValues transitionValues0, int v, TransitionValues transitionValues1, int v1) {
        if((this.aQx & 2) != 2) {
            return null;
        }
        View view0 = transitionValues0 == null ? null : transitionValues0.view;
        View view1 = transitionValues1 == null ? null : transitionValues1.view;
        if(view1 == null || view1.getParent() == null) {
            if(view1 != null) {
                view0 = view1;
            }
            else if(view0 == null) {
            label_44:
                view0 = null;
            }
            else if(view0.getParent() != null) {
                if(!(view0.getParent() instanceof View)) {
                    goto label_44;
                }
                View view2 = (View)view0.getParent();
                if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getTransitionValues(view2, true), this.getMatchedTransitionValues(view2, true)).aQD) {
                    view0 = TransitionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, view0, view2);
                }
                else if(view2.getParent() == null) {
                    int v2 = view2.getId();
                    if(v2 == -1 || viewGroup0.findViewById(v2) == null || !this.mCanRemoveViews) {
                        view0 = null;
                    }
                }
                else {
                    view0 = null;
                    view1 = null;
                    goto label_46;
                }
            }
            view1 = null;
        }
        else if(v1 == 4 || view0 == view1) {
            view0 = null;
        }
        else {
            if(!this.mCanRemoveViews) {
                view0 = TransitionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, view0, ((View)view0.getParent()));
            }
            view1 = null;
        }
    label_46:
        if(view0 != null && transitionValues0 != null) {
            int[] arr_v = (int[])transitionValues0.values.get("android:visibility:screenLocation");
            int v3 = arr_v[0];
            int v4 = arr_v[1];
            int[] arr_v1 = new int[2];
            viewGroup0.getLocationOnScreen(arr_v1);
            view0.offsetLeftAndRight(v3 - arr_v1[0] - view0.getLeft());
            view0.offsetTopAndBottom(v4 - arr_v1[1] - view0.getTop());
            ViewGroupOverlayImpl viewGroupOverlayImpl0 = ViewGroupUtils.Wwwwwwwwwwwwww(viewGroup0);
            viewGroupOverlayImpl0.add(view0);
            Animator animator0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, view0, transitionValues0, transitionValues1);
            if(animator0 == null) {
                viewGroupOverlayImpl0.remove(view0);
                return null;
            }
            animator0.addListener(new AnimatorListenerAdapter(viewGroupOverlayImpl0, view0) {
                final Visibility aQA;
                final ViewGroupOverlayImpl aQy;
                final View aQz;

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                }
            });
            return animator0;
        }
        if(view1 != null) {
            int v5 = view1.getVisibility();
            ViewUtils.Kkkkkkkkkkkkkkkkk(view1, 0);
            Animator animator1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, view1, transitionValues0, transitionValues1);
            if(animator1 != null) {
                DisappearListener visibility$DisappearListener0 = new DisappearListener(view1, v1, true);
                animator1.addListener(visibility$DisappearListener0);
                AnimatorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator1, visibility$DisappearListener0);
                this.addListener(visibility$DisappearListener0);
                return animator1;
            }
            ViewUtils.Kkkkkkkkkkkkkkkkk(view1, v5);
            return null;
        }
        return null;
    }

    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, TransitionValues transitionValues0, int v, TransitionValues transitionValues1, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues0) {
    }

    private void captureValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public int getMode() {
    }

    @Override  // androidx.transition.Transition
    public String[] getTransitionProperties() {
    }

    @Override  // androidx.transition.Transition
    public boolean isTransitionRequired(TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public void setMode(int v) {
    }
}

