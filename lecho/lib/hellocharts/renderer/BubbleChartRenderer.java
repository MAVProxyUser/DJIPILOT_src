package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import lecho.lib.hellocharts.formatter.BubbleChartValueFormatter;
import lecho.lib.hellocharts.model.BubbleChartData;
import lecho.lib.hellocharts.model.BubbleValue;
import lecho.lib.hellocharts.model.ValueShape;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.BubbleChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

public class BubbleChartRenderer extends AbstractChartRenderer {
    private boolean nFE;
    private boolean nFF;
    private PointF nHA;
    private Paint nHB;
    private RectF nHC;
    private BubbleChartValueFormatter nHD;
    private Viewport nHE;
    private static final int nHq;
    private static final int nHr;
    private static final int nHs;
    private BubbleChartDataProvider nHt;
    private int nHu;
    private float nHv;
    private float nHw;
    private boolean nHx;
    private float nHy;
    private float nHz;

    public BubbleChartRenderer(Context context0, Chart chart0, BubbleChartDataProvider bubbleChartDataProvider0) {
        super(context0, chart0);
        this.nHx = true;
        this.nHA = new PointF();
        this.nHB = new Paint();
        this.nHC = new RectF();
        this.nHE = new Viewport();
        this.nHt = bubbleChartDataProvider0;
        this.nHu = ChartUtils.Wwwwwwwwwwwwwww(this.density, 4);
        this.nHB.setAntiAlias(true);
        this.nHB.setStyle(Paint.Style.FILL);
    }

    private void Kkkkk(Canvas canvas0) {
    }

    private void Kkkkkk(Canvas canvas0) {
        for(Object object0: this.nHt.getBubbleChartData().getValues()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, ((BubbleValue)object0));
        }
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Kkkkkkk(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean Ssssssssss(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, BubbleValue bubbleValue0) {
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bubbleValue0, this.nHA);
        int v = bubbleValue0.evt();
        this.nHB.setColor(v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, bubbleValue0, f, 1);
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleValue bubbleValue0, PointF pointF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, BubbleValue bubbleValue0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, BubbleValue bubbleValue0, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, BubbleValue bubbleValue0, float f, int v) {
        if(ValueShape.SQUARE.equals(bubbleValue0.evu())) {
            canvas0.drawRect(this.nHC, this.nHB);
            goto label_5;
        }
        if(ValueShape.CIRCLE.equals(bubbleValue0.evu())) {
            canvas0.drawCircle(this.nHA.x, this.nHA.y, f, this.nHB);
        label_5:
            if(1 == v) {
                if(!this.nFE && !this.nFF) {
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, bubbleValue0, this.nHA.x, this.nHA.y);
                return;
            }
            if(v == 0) {
                if(this.nFE) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, bubbleValue0, this.nHA.x, this.nHA.y);
                }
                return;
            }
            throw new IllegalStateException("Cannot process bubble in mode: " + v);
        }
        throw new IllegalArgumentException("Invalid bubble shape: " + bubbleValue0.evu());
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void draw(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewe() {
        super.ewe();
        BubbleChartData bubbleChartData0 = this.nHt.getBubbleChartData();
        this.nFE = bubbleChartData0.evo();
        this.nFF = bubbleChartData0.evp();
        this.nHD = bubbleChartData0.evs();
        this.ewk();
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewi() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewk() {
        if(this.nGO) {
            this.ewm();
            this.nED.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nHE);
            this.nED.setCurrentViewport(this.nED.getMaximumViewport());
        }
    }

    public void ewl() {
    }

    private void ewm() {
    }
}

