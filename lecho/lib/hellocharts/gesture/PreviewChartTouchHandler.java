package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import lecho.lib.hellocharts.view.Chart;

public class PreviewChartTouchHandler extends ChartTouchHandler {
    public class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final PreviewChartTouchHandler nFa;

        protected ChartScaleGestureListener(PreviewChartTouchHandler previewChartTouchHandler0) {
        }

        @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            if(this.nFa.nEF) {
                float f = scaleGestureDetector0.getCurrentSpan() / scaleGestureDetector0.getPreviousSpan();
                if(Float.isInfinite(f)) {
                    f = 1.0f;
                }
                return this.nFa.nEC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nFa.nED, scaleGestureDetector0.getFocusX(), scaleGestureDetector0.getFocusY(), f);
            }
            return false;
        }
    }

    public class PreviewChartGestureListener extends ChartGestureListener {
        final PreviewChartTouchHandler nFa;

        @Override  // lecho.lib.hellocharts.gesture.ChartTouchHandler$ChartGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // lecho.lib.hellocharts.gesture.ChartTouchHandler$ChartGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }
    }

    public PreviewChartTouchHandler(Context context0, Chart chart0) {
    }
}

