package lecho.lib.hellocharts.animation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

public class ChartViewportAnimatorV14 implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, ChartViewportAnimator {
    private ValueAnimator animator;
    private final Chart nDR;
    private ChartAnimationListener nDS;
    private Viewport nDW;
    private Viewport nDX;
    private Viewport nDY;

    public ChartViewportAnimatorV14(Chart chart0) {
        this.nDW = new Viewport();
        this.nDX = new Viewport();
        this.nDY = new Viewport();
        this.nDS = new DummyChartAnimationListener();
        this.nDR = chart0;
        this.animator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.animator.addListener(this);
        this.animator.addUpdateListener(this);
        this.animator.setDuration(300L);
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0, Viewport viewport1) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0, Viewport viewport1, long v) {
        this.nDW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewport0);
        this.nDX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewport1);
        this.animator.setDuration(v);
        this.animator.start();
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public boolean euv() {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
        this.nDS.eut();
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float f = valueAnimator0.getAnimatedFraction();
        this.nDY.set(this.nDW.left + (this.nDX.left - this.nDW.left) * f, this.nDW.top + (this.nDX.top - this.nDW.top) * f, this.nDW.right + (this.nDX.right - this.nDW.right) * f, this.nDW.bottom + (this.nDX.bottom - this.nDW.bottom) * f);
        this.nDR.setCurrentViewport(this.nDY);
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void tL() {
    }
}

