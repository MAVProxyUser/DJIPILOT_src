package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.graphics.RectF;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import androidx.core.widget.ScrollerCompat;
import lecho.lib.hellocharts.view.PieChartView;

public class PieChartTouchHandler extends ChartTouchHandler {
    class ChartGestureListener extends GestureDetector.SimpleOnGestureListener {
        final PieChartTouchHandler nEZ;

        private ChartGestureListener(PieChartTouchHandler pieChartTouchHandler0) {
        }

        ChartGestureListener(PieChartTouchHandler pieChartTouchHandler0, lecho.lib.hellocharts.gesture.PieChartTouchHandler.1 pieChartTouchHandler$10) {
        }

        private float Wwwwwwwwwww(float f, float f1, float f2, float f3) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            if(this.nEZ.nEY) {
                RectF rectF0 = this.nEZ.nEX.getCircleOval();
                float f2 = rectF0.centerX();
                float f3 = rectF0.centerY();
                float f4 = this.Wwwwwwwwwww(f, f1, motionEvent1.getX() - f2, motionEvent1.getY() - f3);
                this.nEZ.nEx.abortAnimation();
                this.nEZ.nEx.fling(0, this.nEZ.nEX.getChartRotation(), 0, ((int)f4) / 4, 0, 0, 0x80000000, 0x7FFFFFFF);
                return true;
            }
            return false;
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }
    }

    class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final PieChartTouchHandler nEZ;

        private ChartScaleGestureListener(PieChartTouchHandler pieChartTouchHandler0) {
        }

        ChartScaleGestureListener(PieChartTouchHandler pieChartTouchHandler0, lecho.lib.hellocharts.gesture.PieChartTouchHandler.1 pieChartTouchHandler$10) {
        }

        @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            return false;
        }
    }

    public static final int nEW;
    protected PieChartView nEX;
    private boolean nEY;
    protected ScrollerCompat nEx;

    public PieChartTouchHandler(Context context0, PieChartView pieChartView0) {
    }

    @Override  // lecho.lib.hellocharts.gesture.ChartTouchHandler
    public boolean Kkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    @Override  // lecho.lib.hellocharts.gesture.ChartTouchHandler
    public boolean euK() {
    }

    public boolean euP() {
        return this.nEY;
    }

    public void xy(boolean z) {
    }

    class lecho.lib.hellocharts.gesture.PieChartTouchHandler.1 {
    }

}

