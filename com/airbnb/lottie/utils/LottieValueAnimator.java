package com.airbnb.lottie.utils;

import android.view.Choreographer.FrameCallback;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;

public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {
    private LottieComposition bct;
    private boolean bkn;
    private long bko;
    private float bkp;
    private float bkq;
    private float bkr;
    protected boolean bks;
    private int repeatCount;
    private float speed;

    public LottieValueAnimator() {
        this.speed = 1.0f;
        this.bkn = false;
        this.bko = 0L;
        this.bkp = 0.0f;
        this.repeatCount = 0;
        this.bkq = -2147483648.0f;
        this.bkr = 2147483648.0f;
        this.bks = false;
    }

    public void Il(float f) {
    }

    public void Ill(float f) {
        if(this.bkp == f) {
            return;
        }
        this.bkp = MiscUtils.clamp(f, this.getMinFrame(), this.getMaxFrame());
        this.bko = 0L;
        this.wL();
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    protected void Xxxxxxxxx(boolean z) {
    }

    @Override  // android.animation.ValueAnimator
    public void cancel() {
        this.wK();
        this.wP();
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        this.jl();
        if(this.bct != null && (this.isRunning())) {
            L.beginSection("LottieValueAnimator#doFrame");
            float f = ((float)(this.bko == 0L ? 0L : v - this.bko)) / this.wO();
            float f1 = this.bkp;
            if(this.isReversed()) {
                f = -f;
            }
            this.bkp = f1 + f;
            float f2 = this.getMinFrame();
            float f3 = this.getMaxFrame();
            int v1 = MiscUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bkp, f2, f3) ^ 1;
            float f4 = this.getMinFrame();
            float f5 = this.getMaxFrame();
            this.bkp = MiscUtils.clamp(this.bkp, f4, f5);
            this.bko = v;
            this.wL();
            if(v1 != 0) {
                if(this.getRepeatCount() != -1 && this.repeatCount >= this.getRepeatCount()) {
                    this.bkp = this.speed < 0.0f ? this.getMinFrame() : this.getMaxFrame();
                    this.wP();
                    this.Xxxxxxxxxx(this.isReversed());
                }
                else {
                    this.wJ();
                    ++this.repeatCount;
                    if(this.getRepeatMode() == 2) {
                        this.bkn ^= 1;
                        this.tJ();
                    }
                    else {
                        this.bkp = this.isReversed() ? this.getMaxFrame() : this.getMinFrame();
                    }
                    this.bko = v;
                }
            }
            this.wQ();
            L.OO0000("LottieValueAnimator#doFrame");
        }
    }

    @Override  // android.animation.ValueAnimator
    public float getAnimatedFraction() {
    }

    @Override  // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return this.wM();
    }

    @Override  // android.animation.ValueAnimator
    public long getDuration() {
    }

    public float getMaxFrame() {
    }

    public float getMinFrame() {
    }

    public float getSpeed() {
    }

    private boolean isReversed() {
        return this.getSpeed() < 0.0f;
    }

    @Override  // android.animation.ValueAnimator
    public boolean isRunning() {
    }

    protected void jl() {
    }

    public void setComposition(LottieComposition lottieComposition0) {
        int v = this.bct == null ? 1 : 0;
        this.bct = lottieComposition0;
        if(v == 0) {
            this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(((float)(((int)lottieComposition0.tV()))), ((float)(((int)lottieComposition0.tW()))));
        }
        else {
            this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(((float)(((int)Math.max(this.bkq, lottieComposition0.tV())))), ((float)(((int)Math.min(this.bkr, lottieComposition0.tW())))));
        }
        float f = this.bkp;
        this.bkp = 0.0f;
        this.Ill(((float)(((int)f))));
    }

    public void setMinFrame(int v) {
    }

    @Override  // android.animation.ValueAnimator
    public void setRepeatMode(int v) {
    }

    public void setSpeed(float f) {
    }

    public void tH() {
    }

    public void tI() {
    }

    public void tJ() {
    }

    public void tM() {
        this.wP();
    }

    public void tN() {
    }

    public void ui() {
    }

    public float wM() {
        return this.bct == null ? 0.0f : (this.bkp - this.bct.tV()) / (this.bct.tW() - this.bct.tV());
    }

    public float wN() {
    }

    private float wO() {
    }

    protected void wP() {
        this.Xxxxxxxxx(true);
    }

    private void wQ() {
    }
}

