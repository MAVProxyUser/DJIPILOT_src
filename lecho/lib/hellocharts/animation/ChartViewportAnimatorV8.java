package lecho.lib.hellocharts.animation;

import android.os.Handler;
import android.view.animation.Interpolator;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

public class ChartViewportAnimatorV8 implements ChartViewportAnimator {
    final Interpolator bkC;
    private long duration;
    final Handler handler;
    final Chart nDR;
    private ChartAnimationListener nDS;
    boolean nDT;
    private Viewport nDW;
    private Viewport nDX;
    private Viewport nDY;
    private final Runnable runnable;
    long start;

    public ChartViewportAnimatorV8(Chart chart0) {
    }

    static Viewport Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    static Viewport Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    static ChartAnimationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    static Viewport Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0, Viewport viewport1) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0, Viewport viewport1, long v) {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public boolean euv() {
    }

    @Override  // lecho.lib.hellocharts.animation.ChartViewportAnimator
    public void tL() {
        this.nDT = false;
        this.handler.removeCallbacks(this.runnable);
        this.nDR.setCurrentViewport(this.nDX);
        this.nDS.euu();
    }

    class lecho.lib.hellocharts.animation.ChartViewportAnimatorV8.1 implements Runnable {
        final ChartViewportAnimatorV8 nDZ;

        lecho.lib.hellocharts.animation.ChartViewportAnimatorV8.1(ChartViewportAnimatorV8 chartViewportAnimatorV80) {
        }

        @Override
        public void run() {
        }
    }

}

