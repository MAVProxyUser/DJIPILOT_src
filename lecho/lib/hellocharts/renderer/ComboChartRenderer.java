package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import java.util.List;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

public class ComboChartRenderer extends AbstractChartRenderer {
    protected List nHO;
    protected Viewport nHP;

    public ComboChartRenderer(Context context0, Chart chart0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Kkkkkkk(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean Ssssssssss(float f, float f1) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void draw(Canvas canvas0) {
        for(Object object0: this.nHO) {
            ((ChartRenderer)object0).draw(canvas0);
        }
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewe() {
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewg() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewi() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewk() {
    }
}

