package lecho.lib.hellocharts.animation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import lecho.lib.hellocharts.view.PieChartView;

public class PieChartRotationAnimatorV14 implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, PieChartRotationAnimator {
    private ValueAnimator animator;
    private ChartAnimationListener nDS;
    private final PieChartView nEa;
    private float nEb;
    private float nEc;

    public PieChartRotationAnimatorV14(PieChartView pieChartView0) {
    }

    public PieChartRotationAnimatorV14(PieChartView pieChartView0, long v) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void QQO(float f, float f1) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public boolean euv() {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        this.nEa.Illllllllllllllllllllllllll(((int)this.nEc), false);
        this.nDS.euu();
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void tL() {
    }
}

