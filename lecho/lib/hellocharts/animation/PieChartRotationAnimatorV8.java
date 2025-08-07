package lecho.lib.hellocharts.animation;

import android.os.Handler;
import android.view.animation.Interpolator;
import lecho.lib.hellocharts.view.PieChartView;

public class PieChartRotationAnimatorV8 implements PieChartRotationAnimator {
    final Interpolator bkC;
    final long duration;
    final Handler handler;
    private ChartAnimationListener nDS;
    boolean nDT;
    final PieChartView nEa;
    private float nEb;
    private float nEc;
    private final Runnable runnable;
    long start;

    public PieChartRotationAnimatorV8(PieChartView pieChartView0) {
    }

    public PieChartRotationAnimatorV8(PieChartView pieChartView0, long v) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void QQO(float f, float f1) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PieChartRotationAnimatorV8 pieChartRotationAnimatorV80) {
        return pieChartRotationAnimatorV80.nEb;
    }

    static ChartAnimationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PieChartRotationAnimatorV8 pieChartRotationAnimatorV80) {
        return pieChartRotationAnimatorV80.nDS;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PieChartRotationAnimatorV8 pieChartRotationAnimatorV80) {
        return pieChartRotationAnimatorV80.nEc;
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PieChartRotationAnimatorV8 pieChartRotationAnimatorV80) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public boolean euv() {
        return this.nDT;
    }

    @Override  // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    public void tL() {
    }

    class lecho.lib.hellocharts.animation.PieChartRotationAnimatorV8.1 implements Runnable {
        final PieChartRotationAnimatorV8 nEd;

        lecho.lib.hellocharts.animation.PieChartRotationAnimatorV8.1(PieChartRotationAnimatorV8 pieChartRotationAnimatorV80) {
        }

        @Override
        public void run() {
        }
    }

}

