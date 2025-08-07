package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Axis;
import lecho.lib.hellocharts.model.AxisValue;
import lecho.lib.hellocharts.util.AxisAutoValues;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

public class AxesRenderer {
    private static final int BOTTOM;
    private static final int LEFT;
    private static final int RIGHT;
    private static final int TOP;
    private float density;
    private Chart nDR;
    private ChartComputator nED;
    private char[] nGP;
    private static final int nGT;
    private static final char[] nGU;
    private int nGV;
    private Paint[] nGW;
    private Paint[] nGX;
    private Paint[] nGY;
    private float[] nGZ;
    private float[] nHa;
    private float[] nHb;
    private int[] nHc;
    private int[] nHd;
    private int[] nHe;
    private int[] nHf;
    private int[] nHg;
    private int[] nHh;
    private int[] nHi;
    private Paint.FontMetricsInt[] nHj;
    private int[] nHk;
    private float[][] nHl;
    private float[][] nHm;
    private AxisValue[][] nHn;
    private float[][] nHo;
    private AxisAutoValues[] nHp;
    private float scaledDensity;

    static {
        AxesRenderer.nGU = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0'};
    }

    public AxesRenderer(Context context0, Chart chart0) {
    }

    public void Kkkkkkkk(Canvas canvas0) {
    }

    public void Kkkkkkkkk(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
        Typeface typeface0 = axis0.getTypeface();
        if(typeface0 != null) {
            this.nGW[v].setTypeface(typeface0);
            this.nGX[v].setTypeface(typeface0);
        }
        int v1 = axis0.getTextColor();
        this.nGW[v].setColor(v1);
        int v2 = axis0.getTextSize();
        this.nGW[v].setTextSize(((float)ChartUtils.Wwwwwwwwwwwww(this.scaledDensity, v2)));
        this.nGW[v].getFontMetricsInt(this.nHj[v]);
        int v3 = axis0.getTextColor();
        this.nGX[v].setColor(v3);
        int v4 = axis0.getTextSize();
        this.nGX[v].setTextSize(((float)ChartUtils.Wwwwwwwwwwwww(this.scaledDensity, v4)));
        int v5 = axis0.evg();
        this.nGY[v].setColor(v5);
        this.nHd[v] = Math.abs(this.nHj[v].ascent);
        this.nHe[v] = Math.abs(this.nHj[v].descent);
        int[] arr_v = this.nHc;
        int v6 = axis0.evh();
        arr_v[v] = (int)this.nGW[v].measureText(AxesRenderer.nGU, 0, v6);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Axis axis0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, float f, boolean z, int v, boolean z1) {
    }

    private void aab(int v) {
    }

    private void aac(int v) {
    }

    private boolean aad(int v) {
    }

    private void eH(int v, int v1) {
    }

    public void ewd() {
    }

    public void ewe() {
        this.ewj();
    }

    public void ewi() {
    }

    private void ewj() {
    }
}

