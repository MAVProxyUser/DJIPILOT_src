package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.RectF;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

public abstract class AbstractChartRenderer implements ChartRenderer {
    protected float density;
    protected Chart nDR;
    protected ChartComputator nED;
    protected SelectedValue nEK;
    protected boolean nFp;
    public int nGJ;
    protected Paint nGK;
    protected Paint nGL;
    protected RectF nGM;
    protected Paint.FontMetricsInt nGN;
    protected boolean nGO;
    protected char[] nGP;
    protected int nGQ;
    protected int nGR;
    protected boolean nGS;
    protected float scaledDensity;

    public AbstractChartRenderer(Context context0, Chart chart0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectedValue selectedValue0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, char[] arr_c, int v, int v1, int v2) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewd() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewe() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean ewf() {
        return this.nEK.isSet();
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewg() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean ewh() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public Viewport getCurrentViewport() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public Viewport getMaximumViewport() {
        return this.nED.getMaximumViewport();
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public SelectedValue getSelectedValue() {
        return this.nEK;
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void setCurrentViewport(Viewport viewport0) {
        if(viewport0 != null) {
            this.nED.setCurrentViewport(viewport0);
        }
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void setMaximumViewport(Viewport viewport0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void setViewportCalculationEnabled(boolean z) {
    }
}

