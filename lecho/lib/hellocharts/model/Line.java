package lecho.lib.hellocharts.model;

import android.graphics.PathEffect;
import java.util.List;
import lecho.lib.hellocharts.formatter.LineChartValueFormatter;
import lecho.lib.hellocharts.util.ChartUtils;

public class Line {
    public static final int UNINITIALIZED;
    private int color;
    private boolean nFE;
    private boolean nFF;
    private int nFO;
    private ValueShape nFP;
    private static final int nFX;
    private static final int nFY;
    private static final int nFZ;
    private boolean nFv;
    private int nGa;
    private int nGb;
    private int nGc;
    private boolean nGd;
    private boolean nGe;
    private boolean nGf;
    private boolean nGg;
    private PathEffect nGh;
    private LineChartValueFormatter nGi;
    private int strokeWidth;
    private List values;

    public Line() {
    }

    public Line(List list0) {
    }

    public Line(Line line0) {
    }

    public Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueShape valueShape0) {
    }

    public Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineChartValueFormatter lineChartValueFormatter0) {
        if(lineChartValueFormatter0 != null) {
            this.nGi = lineChartValueFormatter0;
        }
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathEffect pathEffect0) {
    }

    public Line ZK(int v) {
    }

    public Line ZL(int v) {
        this.nGa = v;
        if(v == 0) {
            this.nFO = ChartUtils.aaf(this.color);
            return this;
        }
        this.nFO = ChartUtils.aaf(v);
        return this;
    }

    public Line ZM(int v) {
    }

    public Line ZN(int v) {
    }

    public Line ZO(int v) {
    }

    public void eW(float f) {
    }

    public int evA() {
    }

    public int evB() {
    }

    public boolean evC() {
    }

    public int evD() {
    }

    public boolean evE() {
        return this.nGe;
    }

    public boolean evF() {
    }

    public boolean evG() {
    }

    public LineChartValueFormatter evH() {
    }

    public boolean eve() {
        return this.nFv;
    }

    public boolean evo() {
        return this.nFE;
    }

    public boolean evp() {
    }

    public int evt() {
    }

    public ValueShape evu() {
        return this.nFP;
    }

    public void finish() {
        for(Object object0: this.values) {
            ((PointValue)object0).finish();
        }
    }

    public int getColor() {
    }

    public PathEffect getPathEffect() {
    }

    public int getStrokeWidth() {
    }

    public List getValues() {
        return this.values;
    }

    public void setValues(List list0) {
    }

    public Line xL(boolean z) {
        this.nGd = z;
        return this;
    }

    public Line xM(boolean z) {
    }

    public Line xN(boolean z) {
    }

    public Line xO(boolean z) {
        this.nFF = z;
        if(z) {
            this.nFE = false;
        }
        return this;
    }

    public Line xP(boolean z) {
    }

    public Line xQ(boolean z) {
    }

    public Line xR(boolean z) {
    }
}

