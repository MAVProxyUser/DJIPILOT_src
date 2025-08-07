package dji.publics.widget.djiviewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

public class OutlineContainer extends FrameLayout implements Animatable {
    private static final long ANIMATION_DURATION;
    private static final long hVA;
    private final Runnable hVB;
    private Paint hVz;
    private float mAlpha;
    private final Interpolator mInterpolator;
    private boolean mIsRunning;
    private long mStartTime;

    public OutlineContainer(Context context0) {
        super(context0);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() {
            final OutlineContainer lBO;

            @Override  // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
            }
        };
        this.hVB = new Runnable() {
            final OutlineContainer lBO;

            @Override
            public void run() {
                long v = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                if(v >= 500L) {
                    OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, 0.0f);
                    this.lBO.invalidate();
                    this.lBO.stop();
                    return;
                }
                float f = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO).getInterpolation(1.0f - ((float)v) / 500.0f);
                OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, f);
                this.lBO.invalidate();
                Runnable runnable0 = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                this.lBO.postDelayed(runnable0, 16L);
            }
        };
        this.init();
    }

    public OutlineContainer(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() {
            final OutlineContainer lBO;

            @Override  // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
            }
        };
        this.hVB = new Runnable() {
            final OutlineContainer lBO;

            @Override
            public void run() {
                long v = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                if(v >= 500L) {
                    OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, 0.0f);
                    this.lBO.invalidate();
                    this.lBO.stop();
                    return;
                }
                float f = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO).getInterpolation(1.0f - ((float)v) / 500.0f);
                OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, f);
                this.lBO.invalidate();
                Runnable runnable0 = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                this.lBO.postDelayed(runnable0, 16L);
            }
        };
        this.init();
    }

    public OutlineContainer(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() {
            final OutlineContainer lBO;

            @Override  // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
            }
        };
        this.hVB = new Runnable() {
            final OutlineContainer lBO;

            @Override
            public void run() {
                long v = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                if(v >= 500L) {
                    OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, 0.0f);
                    this.lBO.invalidate();
                    this.lBO.stop();
                    return;
                }
                float f = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO).getInterpolation(1.0f - ((float)v) / 500.0f);
                OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO, f);
                this.lBO.invalidate();
                Runnable runnable0 = OutlineContainer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBO);
                this.lBO.postDelayed(runnable0, 16L);
            }
        };
        this.init();
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
        return outlineContainer0.hVB;
    }

    static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0, float f) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
        return outlineContainer0.mStartTime;
    }

    @Override  // android.view.ViewGroup
    protected void dispatchDraw(Canvas canvas0) {
    }

    private void init() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mIsRunning;
    }

    public void setOutlineAlpha(float f) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }
}

