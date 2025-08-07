package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.renderer.ChartRenderer;
import lecho.lib.hellocharts.view.Chart;

public class ChartTouchHandler {
    public class ChartGestureListener extends GestureDetector.SimpleOnGestureListener {
        protected ScrollResult nEO;
        final ChartTouchHandler nEP;

        protected ChartGestureListener() {
            this.nEO = new ScrollResult();
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
            return ChartTouchHandler.this.nEF ? ChartTouchHandler.this.nEC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, ChartTouchHandler.this.nED) : false;
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            return ChartTouchHandler.this.nEG ? ChartTouchHandler.this.nEB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((int)(-f)), ((int)(-f1)), ChartTouchHandler.this.nED) : false;
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }
    }

    public class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final ChartTouchHandler nEP;

        protected ChartScaleGestureListener(ChartTouchHandler chartTouchHandler0) {
        }

        @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
        }
    }

    protected GestureDetector gestureDetector;
    protected Chart nDR;
    protected ScaleGestureDetector nEA;
    protected ChartScroller nEB;
    protected ChartZoomer nEC;
    protected ChartComputator nED;
    protected ChartRenderer nEE;
    protected boolean nEF;
    protected boolean nEG;
    protected boolean nEH;
    protected boolean nEI;
    protected SelectedValue nEJ;
    protected SelectedValue nEK;
    protected SelectedValue nEL;
    protected ViewParent nEM;
    protected ContainerScrollType nEN;

    public ChartTouchHandler(Context context0, Chart chart0) {
    }

    private boolean Kkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
        boolean z = this.gestureDetector.onTouchEvent(motionEvent0);
        boolean z1 = (this.nEA.onTouchEvent(motionEvent0)) || (z);
        if((this.nEF) && (this.nEA.isInProgress())) {
            this.euL();
        }
        return this.nEH ? (this.Kkkkkkkkkkkkk(motionEvent0)) || (z1) : z1;
    }

    private boolean Ssssssssss(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollResult chartScroller$ScrollResult0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartTouchHandler chartTouchHandler0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartTouchHandler chartTouchHandler0, ScrollResult chartScroller$ScrollResult0) {
        chartTouchHandler0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chartScroller$ScrollResult0);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, ViewParent viewParent0, ContainerScrollType containerScrollType0) {
    }

    public void euJ() {
    }

    public boolean euK() {
    }

    private void euL() {
    }

    public boolean euM() {
    }

    public boolean euN() {
    }

    public boolean euO() {
    }

    public ZoomType getZoomType() {
    }

    public boolean isZoomEnabled() {
    }

    public void setScrollEnabled(boolean z) {
    }

    public void setValueSelectionEnabled(boolean z) {
    }

    public void setValueTouchEnabled(boolean z) {
    }

    public void setZoomEnabled(boolean z) {
    }

    public void setZoomType(ZoomType zoomType0) {
    }
}

