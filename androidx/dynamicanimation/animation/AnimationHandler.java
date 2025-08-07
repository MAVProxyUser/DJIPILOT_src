package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

class AnimationHandler {
    class AnimationCallbackDispatcher {
        final AnimationHandler afu;

        AnimationCallbackDispatcher(AnimationHandler animationHandler0) {
        }

        void jk() {
        }
    }

    interface AnimationFrameCallback {
        boolean Wwwwwwwwwwwwww(long arg1);
    }

    static abstract class AnimationFrameCallbackProvider {
        final AnimationCallbackDispatcher afv;

        AnimationFrameCallbackProvider(AnimationCallbackDispatcher animationHandler$AnimationCallbackDispatcher0) {
        }

        abstract void jl();
    }

    static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {
        private final Runnable XZ;
        private final Handler mHandler;
        long mLastFrameTime;

        FrameCallbackProvider14(AnimationCallbackDispatcher animationHandler$AnimationCallbackDispatcher0) {
            super(animationHandler$AnimationCallbackDispatcher0);
            this.mLastFrameTime = -1L;
            this.XZ = new Runnable() {
                final FrameCallbackProvider14 afw;

                @Override
                public void run() {
                }
            };
            this.mHandler = new Handler(Looper.myLooper());
        }

        @Override  // androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider
        void jl() {
            long v = SystemClock.uptimeMillis();
            this.mHandler.postDelayed(this.XZ, Math.max(10L - (v - this.mLastFrameTime), 0L));
        }
    }

    static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {
        private final Choreographer afx;
        private final Choreographer.FrameCallback afy;

        FrameCallbackProvider16(AnimationCallbackDispatcher animationHandler$AnimationCallbackDispatcher0) {

            class androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider16.1 implements Choreographer.FrameCallback {
                final FrameCallbackProvider16 afz;

                androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider16.1(FrameCallbackProvider16 animationHandler$FrameCallbackProvider160) {
                }

                @Override  // android.view.Choreographer$FrameCallback
                public void doFrame(long v) {
                    this.afz.afv.jk();
                }
            }

        }

        @Override  // androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider
        void jl() {
        }
    }

    private static final long afm;
    public static final ThreadLocal afn;
    private final SimpleArrayMap afo;
    final ArrayList afp;
    private final AnimationCallbackDispatcher afq;
    private AnimationFrameCallbackProvider afr;
    long afs;
    private boolean aft;

    static {
    }

    void Wwwwwwwwwwwwwww(long v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationFrameCallback animationHandler$AnimationFrameCallback0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationFrameCallback animationHandler$AnimationFrameCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationFrameCallback animationHandler$AnimationFrameCallback0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationFrameCallbackProvider animationHandler$AnimationFrameCallbackProvider0) {
    }

    public static AnimationHandler getInstance() {
    }

    public static long jh() {
    }

    AnimationFrameCallbackProvider ji() {
    }

    private void jj() {
    }
}

