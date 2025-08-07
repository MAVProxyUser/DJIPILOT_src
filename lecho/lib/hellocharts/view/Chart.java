package lecho.lib.hellocharts.view;

import lecho.lib.hellocharts.animation.ChartAnimationListener;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.gesture.ChartTouchHandler;
import lecho.lib.hellocharts.gesture.ContainerScrollType;
import lecho.lib.hellocharts.gesture.ZoomType;
import lecho.lib.hellocharts.listener.ViewportChangeListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.renderer.AxesRenderer;
import lecho.lib.hellocharts.renderer.ChartRenderer;

public interface Chart {
    void Sssss(float arg1, float arg2);

    void Wwww(float arg1, float arg2, float arg3);

    void Wwwww(float arg1, float arg2, float arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectedValue arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, ContainerScrollType arg2);

    void ch(long arg1);

    boolean euM();

    boolean euN();

    boolean euO();

    boolean ewh();

    void ews();

    void ewt();

    void ewu();

    void ewv();

    boolean eww();

    void ewz();

    void fi(float arg1);

    AxesRenderer getAxesRenderer();

    ChartComputator getChartComputator();

    ChartData getChartData();

    ChartRenderer getChartRenderer();

    Viewport getCurrentViewport();

    float getMaxZoom();

    Viewport getMaximumViewport();

    SelectedValue getSelectedValue();

    ChartTouchHandler getTouchHandler();

    float getZoomLevel();

    ZoomType getZoomType();

    boolean isInteractive();

    boolean isZoomEnabled();

    void moveTo(float arg1, float arg2);

    void setChartRenderer(ChartRenderer arg1);

    void setCurrentViewport(Viewport arg1);

    void setCurrentViewportWithAnimation(Viewport arg1);

    void setDataAnimationListener(ChartAnimationListener arg1);

    void setInteractive(boolean arg1);

    void setMaxZoom(float arg1);

    void setMaximumViewport(Viewport arg1);

    void setScrollEnabled(boolean arg1);

    void setValueSelectionEnabled(boolean arg1);

    void setValueTouchEnabled(boolean arg1);

    void setViewportAnimationListener(ChartAnimationListener arg1);

    void setViewportCalculationEnabled(boolean arg1);

    void setViewportChangeListener(ViewportChangeListener arg1);

    void setZoomEnabled(boolean arg1);

    void setZoomType(ZoomType arg1);
}

