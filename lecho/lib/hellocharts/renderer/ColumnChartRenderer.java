package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import lecho.lib.hellocharts.model.Column;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.SubcolumnValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;
import lecho.lib.hellocharts.view.Chart;

public class ColumnChartRenderer extends AbstractChartRenderer {
    private float fUz;
    private float nFT;
    private Viewport nHE;
    public static final int nHF;
    public static final int nHG;
    private static final int nHH;
    private ColumnChartDataProvider nHI;
    private int nHJ;
    private int nHK;
    private Paint nHL;
    private RectF nHM;
    private PointF nHN;
    private static final int nHr;
    private static final int nHs;

    public ColumnChartRenderer(Context context0, Chart chart0, ColumnChartDataProvider columnChartDataProvider0) {
    }

    private void Illllllllllllllllllllllllllll(Canvas canvas0) {
    }

    private void Kk(Canvas canvas0) {
    }

    private void Kkk(Canvas canvas0) {
        ColumnChartData columnChartData0 = this.nHI.getColumnChartData();
        float f = this.ewn();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, ((Column)columnChartData0.evx().get(this.nEK.evZ())), f, this.nEK.evZ(), 2);
    }

    private void Kkkk(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Kkkkkkk(Canvas canvas0) {
    }

    private void Ssssss(float f, float f1) {
    }

    private void Sssssss(float f, float f1) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean Ssssssssss(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Column column0, float f, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColumnChartData columnChartData0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Column column0, float f, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Column column0, SubcolumnValue subcolumnValue0, int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Column column0, SubcolumnValue subcolumnValue0, boolean z) {
        canvas0.drawRect(this.nHM, this.nHL);
        if(column0.evo()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, column0, subcolumnValue0, z, ((float)this.nGQ));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Column column0, SubcolumnValue subcolumnValue0, boolean z, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColumnChartData columnChartData0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubcolumnValue subcolumnValue0, float f, float f1, float f2, float f3) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void draw(Canvas canvas0) {
    }

    private void eI(int v, int v1) {
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewe() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewi() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewk() {
    }

    private void ewm() {
    }

    private float ewn() {
        float f = this.nFT * ((float)this.nED.eux().width()) / this.nED.euz().width();
        return f < 2.0f ? 2.0f : f;
    }
}

