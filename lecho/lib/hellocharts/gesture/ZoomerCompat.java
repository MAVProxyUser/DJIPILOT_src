package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.os.SystemClock;
import android.view.animation.Interpolator;

public class ZoomerCompat {
    private boolean mFinished;
    private Interpolator mInterpolator;
    private static final int nFc;
    private long nFd;
    private float nFe;
    private long nFf;
    private float nFg;

    public ZoomerCompat(Context context0) {
    }

    public void abortAnimation() {
    }

    public void eU(float f) {
        this.nFf = SystemClock.elapsedRealtime();
        this.nFg = f;
        this.mFinished = false;
        this.nFe = 1.0f;
    }

    public boolean euQ() {
    }

    public float euR() {
    }

    public void forceFinished(boolean z) {
    }
}

