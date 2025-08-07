package com.mapbox.android.gestures;

import android.content.Context;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.OnGestureListener;
import android.view.MotionEvent;
import androidx.core.view.GestureDetectorCompat;

public class StandardGestureDetector extends BaseGesture {
    public static class SimpleStandardOnGestureListener implements StandardOnGestureListener {
        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            return false;
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onShowPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }
    }

    public interface StandardOnGestureListener extends GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {
    }

    private final GestureDetectorCompat gZE;
    final StandardOnGestureListener hXF;

    public StandardGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    @Override  // com.mapbox.android.gestures.BaseGesture
    protected boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    public boolean isLongpressEnabled() {
    }

    public void setIsLongpressEnabled(boolean z) {
        this.gZE.setIsLongpressEnabled(z);
    }

    class com.mapbox.android.gestures.StandardGestureDetector.1 implements StandardOnGestureListener {
        final StandardGestureDetector hXG;

        com.mapbox.android.gestures.StandardGestureDetector.1(StandardGestureDetector standardGestureDetector0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
            return (this.hXG.Av(9)) && (((StandardOnGestureListener)this.hXG.hWC).onDown(motionEvent0));
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onShowPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }
    }

}

