package lecho.lib.hellocharts.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.animation.ChartAnimationListener;
import lecho.lib.hellocharts.animation.ChartDataAnimator;
import lecho.lib.hellocharts.animation.ChartViewportAnimator;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.gesture.ChartTouchHandler;
import lecho.lib.hellocharts.gesture.ContainerScrollType;
import lecho.lib.hellocharts.gesture.ZoomType;
import lecho.lib.hellocharts.listener.ViewportChangeListener;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.renderer.AxesRenderer;
import lecho.lib.hellocharts.renderer.ChartRenderer;
import lecho.lib.hellocharts.util.ChartUtils;

public abstract class AbstractChartView extends View implements Chart {
    protected ContainerScrollType nEN;
    protected ChartComputator nIK;
    protected AxesRenderer nIL;
    protected ChartTouchHandler nIM;
    protected ChartRenderer nIN;
    protected ChartDataAnimator nIO;
    protected ChartViewportAnimator nIP;
    protected boolean nIQ;
    protected boolean nIR;

    public AbstractChartView(Context context0) {
        this(context0, null, 0);
    }

    public AbstractChartView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public AbstractChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private Viewport Ssss(float f, float f1) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Sssss(float f, float f1) {
    }

    private Viewport Www(float f, float f1, float f2) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Wwww(float f, float f1, float f2) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Wwwww(float f, float f1, float f2) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectedValue selectedValue0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0, long v) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ContainerScrollType containerScrollType0) {
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        if((((double)this.getZoomLevel()) <= 1.0)) {
            return false;
        }
        Viewport viewport0 = this.getCurrentViewport();
        Viewport viewport1 = this.getMaximumViewport();
        return v < 0 ? viewport0.left > viewport1.left : viewport0.right < viewport1.right;
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ch(long v) {
    }

    @Override  // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if((this.nIQ) && (this.nIM.euK())) {
            ViewCompat.Wwww(this);
        }
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean euM() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean euN() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean euO() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean ewh() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ews() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewt() {
        this.nIO.tL();
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewu() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewv() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean eww() {
    }

    protected void ewx() {
        this.nIK.euw();
        this.nIN.ewe();
        this.nIL.ewe();
        ViewCompat.Wwww(this);
    }

    protected void ewy() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void fi(float f) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public AxesRenderer getAxesRenderer() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartComputator getChartComputator() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartRenderer getChartRenderer() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public Viewport getCurrentViewport() {
        return this.getChartRenderer().getCurrentViewport();
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public float getMaxZoom() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public Viewport getMaximumViewport() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public SelectedValue getSelectedValue() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartTouchHandler getTouchHandler() {
        return this.nIM;
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public float getZoomLevel() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ZoomType getZoomType() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean isInteractive() {
        return this.nIQ;
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public boolean isZoomEnabled() {
        return this.nIM.isZoomEnabled();
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void moveTo(float f, float f1) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.isEnabled()) {
            this.nIL.Kkkkkkkkk(canvas0);
            int v = canvas0.save();
            canvas0.clipRect(this.nIK.eux());
            this.nIN.draw(canvas0);
            canvas0.restoreToCount(v);
            this.nIN.Kkkkkkk(canvas0);
            this.nIL.Kkkkkkkk(canvas0);
            return;
        }
        canvas0.drawColor(ChartUtils.nIz);
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setChartRenderer(ChartRenderer chartRenderer0) {
        this.nIN = chartRenderer0;
        this.ewy();
        ViewCompat.Wwww(this);
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setCurrentViewport(Viewport viewport0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setCurrentViewportWithAnimation(Viewport viewport0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setDataAnimationListener(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setInteractive(boolean z) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setMaxZoom(float f) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setMaximumViewport(Viewport viewport0) {
        this.nIN.setMaximumViewport(viewport0);
        ViewCompat.Wwww(this);
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setScrollEnabled(boolean z) {
        this.nIM.setScrollEnabled(z);
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setValueSelectionEnabled(boolean z) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setValueTouchEnabled(boolean z) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setViewportAnimationListener(ChartAnimationListener chartAnimationListener0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setViewportCalculationEnabled(boolean z) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setViewportChangeListener(ViewportChangeListener viewportChangeListener0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setZoomEnabled(boolean z) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void setZoomType(ZoomType zoomType0) {
        this.nIM.setZoomType(zoomType0);
    }
}

