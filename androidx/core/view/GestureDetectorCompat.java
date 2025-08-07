package androidx.core.view;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.OnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

public final class GestureDetectorCompat {
    interface GestureDetectorCompatImpl {
        boolean isLongpressEnabled();

        boolean onTouchEvent(MotionEvent arg1);

        void setIsLongpressEnabled(boolean arg1);

        void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener arg1);
    }

    static class GestureDetectorCompatImplBase implements GestureDetectorCompatImpl {
        class GestureHandler extends Handler {
            final GestureDetectorCompatImplBase XF;

            GestureHandler(GestureDetectorCompatImplBase gestureDetectorCompat$GestureDetectorCompatImplBase0) {
            }

            GestureHandler(Handler handler0) {
                super(handler0.getLooper());
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

        private static final int LONG_PRESS;
        private static final int Wwwwwww;
        private float XA;
        private float XB;
        private float XC;
        private float XD;
        private boolean XE;
        private int Xh;
        private int Xi;
        private int Xj;
        private int Xk;
        private static final int Xl;
        private static final int Xm;
        private static final int Xn;
        private static final int Xo;
        final GestureDetector.OnGestureListener Xp;
        GestureDetector.OnDoubleTapListener Xq;
        boolean Xr;
        boolean Xs;
        private boolean Xt;
        private boolean Xu;
        private boolean Xv;
        MotionEvent Xw;
        private MotionEvent Xy;
        private boolean Xz;
        private final Handler mHandler;
        private VelocityTracker mVelocityTracker;

        static {
            GestureDetectorCompatImplBase.Xl = ViewConfiguration.getLongPressTimeout();
            GestureDetectorCompatImplBase.Xm = 100;
            GestureDetectorCompatImplBase.Wwwwwww = 300;
        }

        GestureDetectorCompatImplBase(Context context0, GestureDetector.OnGestureListener gestureDetector$OnGestureListener0, Handler handler0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, MotionEvent motionEvent1, MotionEvent motionEvent2) {
        }

        private void cancel() {
            this.mHandler.removeMessages(1);
            this.mHandler.removeMessages(2);
            this.mHandler.removeMessages(3);
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
            this.Xz = false;
            this.Xr = false;
            this.Xu = false;
            this.Xv = false;
            this.Xs = false;
            if(this.Xt) {
                this.Xt = false;
            }
        }

        private void hk() {
        }

        void hl() {
        }

        private void init(Context context0) {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public boolean isLongpressEnabled() {
            return this.XE;
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public boolean onTouchEvent(MotionEvent motionEvent0) {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public void setIsLongpressEnabled(boolean z) {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener gestureDetector$OnDoubleTapListener0) {
            this.Xq = gestureDetector$OnDoubleTapListener0;
        }
    }

    static class GestureDetectorCompatImplJellybeanMr2 implements GestureDetectorCompatImpl {
        private final GestureDetector XG;

        GestureDetectorCompatImplJellybeanMr2(Context context0, GestureDetector.OnGestureListener gestureDetector$OnGestureListener0, Handler handler0) {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public boolean isLongpressEnabled() {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public boolean onTouchEvent(MotionEvent motionEvent0) {
            return this.XG.onTouchEvent(motionEvent0);
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public void setIsLongpressEnabled(boolean z) {
        }

        @Override  // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener gestureDetector$OnDoubleTapListener0) {
        }
    }

    private final GestureDetectorCompatImpl Xg;

    public GestureDetectorCompat(Context context0, GestureDetector.OnGestureListener gestureDetector$OnGestureListener0) {
    }

    public GestureDetectorCompat(Context context0, GestureDetector.OnGestureListener gestureDetector$OnGestureListener0, Handler handler0) {
        if(Build.VERSION.SDK_INT > 17) {
            this.Xg = new GestureDetectorCompatImplJellybeanMr2(context0, gestureDetector$OnGestureListener0, handler0);
            return;
        }
        this.Xg = new GestureDetectorCompatImplBase(context0, gestureDetector$OnGestureListener0, handler0);
    }

    public boolean isLongpressEnabled() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return this.Xg.onTouchEvent(motionEvent0);
    }

    public void setIsLongpressEnabled(boolean z) {
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener gestureDetector$OnDoubleTapListener0) {
        this.Xg.setOnDoubleTapListener(gestureDetector$OnDoubleTapListener0);
    }
}

