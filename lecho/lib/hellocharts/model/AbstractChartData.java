package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import lecho.lib.hellocharts.util.ChartUtils;

public abstract class AbstractChartData implements ChartData {
    public static final int nFh;
    protected Axis nFi;
    protected Axis nFj;
    protected Axis nFk;
    protected Axis nFl;
    protected int nFm;
    protected int nFn;
    protected Typeface nFo;
    protected boolean nFp;
    protected boolean nFq;
    protected int nFr;

    public AbstractChartData() {
        this.nFm = -1;
        this.nFn = 12;
        this.nFp = true;
        this.nFq = true;
        this.nFr = ChartUtils.aaf(ChartUtils.nIA);
    }

    public AbstractChartData(AbstractChartData abstractChartData0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void ZB(int v) {
        this.nFm = v;
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void ZC(int v) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void ZD(int v) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public Axis euT() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public Axis euU() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public Axis euV() {
        return this.nFk;
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public Axis euW() {
        return this.nFl;
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public int euX() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public int euY() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public Typeface euZ() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public boolean eva() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public boolean evb() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public int evc() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void xA(boolean z) {
        this.nFq = z;
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void xz(boolean z) {
    }
}

