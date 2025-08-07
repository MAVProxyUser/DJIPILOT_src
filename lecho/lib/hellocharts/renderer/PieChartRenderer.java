package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import lecho.lib.hellocharts.formatter.PieChartValueFormatter;
import lecho.lib.hellocharts.model.PieChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SliceValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.PieChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

public class PieChartRenderer extends AbstractChartRenderer {
    private boolean nFE;
    private boolean nFF;
    private float nGp;
    private boolean nGs;
    private boolean nGt;
    private Viewport nHE;
    private Bitmap nHZ;
    private static final int nHq;
    private static final int nHr;
    private static final int nHs;
    private int nHu;
    private Canvas nIa;
    private static final float nIb;
    private static final int nIc;
    private static final float nId;
    private static final float nIe;
    private PieChartDataProvider nIf;
    private Paint nIg;
    private float nIh;
    private RectF nIi;
    private RectF nIj;
    private PointF nIk;
    private float nIl;
    private Paint nIm;
    private Paint nIn;
    private Paint.FontMetricsInt nIo;
    private Paint nIp;
    private Paint.FontMetricsInt nIq;
    private Paint nIr;
    private PieChartValueFormatter nIs;
    private int rotation;

    public PieChartRenderer(Context context0, Chart chart0, PieChartDataProvider pieChartDataProvider0) {
    }

    public void Illlllllllllllllllllllll(Canvas canvas0) {
    }

    private void Illllllllllllllllllllllll(Canvas canvas0) {
        PieChartData pieChartData0 = this.nIf.getPieChartData();
        if(pieChartData0.getValues().size() < 2) {
            return;
        }
        int v = ChartUtils.Wwwwwwwwwwwwwww(this.density, pieChartData0.evX());
        if(v < 1) {
            return;
        }
        float f = 360.0f / this.nIh;
        float f1 = (float)this.rotation;
        float f2 = this.nIi.width() / 2.0f;
        this.nIr.setStrokeWidth(((float)v));
        for(Object object0: pieChartData0.getValues()) {
            this.nIk.set(((float)Math.cos(Math.toRadians(f1))), ((float)Math.sin(Math.toRadians(f1))));
            this.Wwwwwwwwwww(this.nIk);
            float f3 = this.nIk.x * (((float)this.nHu) + f2) + this.nIi.centerX();
            float f4 = this.nIk.y * (((float)this.nHu) + f2) + this.nIi.centerY();
            canvas0.drawLine(this.nIi.centerX(), this.nIi.centerY(), f3, f4, this.nIr);
            f1 += Math.abs(((SliceValue)object0).getValue()) * f;
        }
    }

    private void Illlllllllllllllllllllllll(Canvas canvas0) {
    }

    private void Illllllllllllllllllllllllll(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Kkkkkkk(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean Ssssssssss(float f, float f1) {
    }

    private float Wwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    private void Wwwwwwwwwww(PointF pointF0) {
        float f = pointF0.length();
        pointF0.set(pointF0.x / f, pointF0.y / f);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, SliceValue sliceValue0, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, SliceValue sliceValue0, float f, float f1, int v) {
    }

    public SliceValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SelectedValue selectedValue0) {
    }

    public void aae(int v) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void draw(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewe() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewi() {
        this.ewp();
        if(this.nED.euC() > 0 && this.nED.euD() > 0) {
            this.nHZ = Bitmap.createBitmap(this.nED.euC(), this.nED.euD(), Bitmap.Config.ARGB_8888);
            this.nIa.setBitmap(this.nHZ);
        }
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewk() {
    }

    private void ewm() {
    }

    private void ewp() {
    }

    public int getChartRotation() {
    }

    public float getCircleFillRatio() {
    }

    public RectF getCircleOval() {
    }

    public void setCircleFillRatio(float f) {
        if((f < 0.0f)) {
            f = 0.0f;
        }
        else if((f > 1.0f)) {
            f = 1.0f;
        }
        this.nIl = f;
        this.ewp();
    }

    public void setCircleOval(RectF rectF0) {
    }
}

