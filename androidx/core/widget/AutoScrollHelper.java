package androidx.core.widget;

import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

public abstract class AutoScrollHelper implements View.OnTouchListener {
    static class ClampedScroller {
        private int abH;
        private int abI;
        private float abJ;
        private float abK;
        private long abL;
        private long abM;
        private float abN;
        private int abO;
        private int mDeltaX;
        private int mDeltaY;
        private long mStartTime;

        private float Kkkkkkkkkkkkkkkkkkk(float f) {
        }

        public void Mm(int v) {
        }

        private float Wwwwwwwwwwwwwwww(long v) {
        }

        public void Wwwwwwwwwwwwwwwwwwww(float f, float f1) {
        }

        public int getVerticalDirection() {
        }

        public void is() {
        }

        public boolean isFinished() {
        }

        public void iu() {
            if(this.abL != 0L) {
                long v = AnimationUtils.currentAnimationTimeMillis();
                float f = this.Kkkkkkkkkkkkkkkkkkk(this.Wwwwwwwwwwwwwwww(v));
                long v1 = v - this.abL;
                this.abL = v;
                float f1 = ((float)v1) * f;
                this.mDeltaX = (int)(this.abJ * f1);
                this.mDeltaY = (int)(f1 * this.abK);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int iv() {
        }

        public int iw() {
        }

        public int ix() {
        }

        public void start() {
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.abM = -1L;
            this.abL = this.mStartTime;
            this.abN = 0.5f;
            this.mDeltaX = 0;
            this.mDeltaY = 0;
        }

        public void tooYoung(int v) {
        }
    }

    class ScrollAnimationRunnable implements Runnable {
        final AutoScrollHelper abP;

        @Override
        public void run() {
        }
    }

    private static final int HORIZONTAL;
    private static final int VERTICAL;
    private Runnable XZ;
    private static final int abA;
    private static final float abB;
    private static final float abC;
    private static final float abD;
    private static final int abE;
    private static final int abF;
    private static final int abG;
    public static final float abd;
    public static final float abe;
    public static final float abf;
    public static final int abg;
    public static final int abh;
    public static final int abi;
    final ClampedScroller abj;
    private final Interpolator abk;
    final View abl;
    private float[] abm;
    private float[] abn;
    private int abo;
    private int abp;
    private float[] abq;
    private float[] abr;
    private float[] abs;
    private boolean abt;
    boolean abu;
    boolean abv;
    boolean abw;
    private boolean abx;
    private static final int aby;
    private static final int abz;
    private boolean oQ;

    static {
    }

    public AutoScrollHelper(View view0) {
    }

    public AutoScrollHelper IIlllllllll(boolean z) {
    }

    public AutoScrollHelper Il(boolean z) {
        if((this.oQ) && !z) {
            this.is();
        }
        this.oQ = z;
        return this;
    }

    public abstract void Kkk(int arg1, int arg2);

    public abstract boolean Mmm(int arg1);

    public abstract boolean Mmmm(int arg1);

    public AutoScrollHelper Mmmmm(int v) {
    }

    public AutoScrollHelper Mmmmmm(int v) {
    }

    public AutoScrollHelper Mmmmmmm(int v) {
    }

    public AutoScrollHelper Mmmmmmmm(int v) {
    }

    private float Wwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    public AutoScrollHelper Wwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    public AutoScrollHelper Wwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
        float[] arr_f = this.abm;
        arr_f[0] = f;
        arr_f[1] = f1;
        return this;
    }

    public AutoScrollHelper Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    public AutoScrollHelper Wwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    public AutoScrollHelper Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1, float f2) {
    }

    public boolean iq() {
        return this.abx;
    }

    private void ir() {
    }

    private void is() {
    }

    public boolean isEnabled() {
    }

    void it() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    boolean shouldAnimate() {
        int v = this.abj.getVerticalDirection();
        int v1 = this.abj.iv();
        return v != 0 && (this.Mmm(v)) || v1 != 0 && (this.Mmmm(v1));
    }
}

