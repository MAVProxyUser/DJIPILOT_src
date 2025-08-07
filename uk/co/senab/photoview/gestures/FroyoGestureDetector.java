package uk.co.senab.photoview.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.OnScaleGestureListener;
import android.view.ScaleGestureDetector;

public class FroyoGestureDetector extends EclairGestureDetector {
    protected final ScaleGestureDetector nLd;

    public FroyoGestureDetector(Context context0) {
        super(context0);
        this.nLd = new ScaleGestureDetector(context0, new ScaleGestureDetector.OnScaleGestureListener() {
            final FroyoGestureDetector nLe;

            {
                FroyoGestureDetector.this = froyoGestureDetector0;
                super();
            }

            @Override  // android.view.ScaleGestureDetector$OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            }

            @Override  // android.view.ScaleGestureDetector$OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector0) {
                return true;
            }

            @Override  // android.view.ScaleGestureDetector$OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector0) {
            }
        });
    }

    @Override  // uk.co.senab.photoview.gestures.CupcakeGestureDetector
    public boolean exb() {
    }

    @Override  // uk.co.senab.photoview.gestures.EclairGestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

