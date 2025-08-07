package lecho.lib.hellocharts.animation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import lecho.lib.hellocharts.view.Chart;

public class ChartDataAnimatorV14 implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, ChartDataAnimator {
    private ValueAnimator animator;
    private final Chart nDR;
    private ChartAnimationListener nDS;

    public ChartDataAnimatorV14(Chart chart0) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartDataAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartAnimationListener chartAnimationListener0) {
        if(chartAnimationListener0 == null) {
            this.nDS = new DummyChartAnimationListener();
            return;
        }
        this.nDS = chartAnimationListener0;
    }

    @Override  // lecho.lib.hellocharts.animation.ChartDataAnimator
    public void cg(long v) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartDataAnimator
    public boolean euv() {
        return this.animator.isStarted();
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        this.nDR.ewu();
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
        float f = valueAnimator0.getAnimatedFraction();
        this.nDR.fi(f);
    }

    @Override  // lecho.lib.hellocharts.animation.ChartDataAnimator
    public void tL() {
    }
}

