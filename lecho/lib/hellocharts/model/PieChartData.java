package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import java.util.List;
import lecho.lib.hellocharts.formatter.PieChartValueFormatter;

public class PieChartData extends AbstractChartData {
    private boolean nFE;
    private boolean nFF;
    private String nGA;
    public static final int nGj;
    public static final int nGk;
    public static final float nGl;
    private static final int nGm;
    private int nGn;
    private int nGo;
    private float nGp;
    private int nGq;
    private PieChartValueFormatter nGr;
    private boolean nGs;
    private boolean nGt;
    private int nGu;
    private int nGv;
    private Typeface nGw;
    private String nGx;
    private int nGy;
    private Typeface nGz;
    private List values;

    public PieChartData() {
    }

    public PieChartData(List list0) {
    }

    public PieChartData(PieChartData pieChartData0) {
    }

    public PieChartData Er(String s) {
        this.nGx = s;
        return this;
    }

    public PieChartData Es(String s) {
    }

    public PieChartData Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
    }

    public PieChartData Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
    }

    @Override  // lecho.lib.hellocharts.model.AbstractChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    public PieChartData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PieChartValueFormatter pieChartValueFormatter0) {
    }

    @Override  // lecho.lib.hellocharts.model.AbstractChartData
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {
    }

    public PieChartData ZP(int v) {
    }

    public PieChartData ZQ(int v) {
    }

    public PieChartData ZR(int v) {
        this.nGn = v;
        return this;
    }

    public PieChartData ZS(int v) {
    }

    public PieChartData ZT(int v) {
    }

    public PieChartData ZU(int v) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void eW(float f) {
        for(Object object0: this.values) {
            ((SliceValue)object0).eW(f);
        }
    }

    public static PieChartData evK() {
    }

    public boolean evL() {
    }

    public boolean evM() {
    }

    public int evN() {
    }

    public float evO() {
    }

    public int evP() {
    }

    public int evQ() {
    }

    public Typeface evR() {
    }

    public String evS() {
    }

    public String evT() {
        return this.nGA;
    }

    public int evU() {
    }

    public int evV() {
    }

    public Typeface evW() {
        return this.nGz;
    }

    public int evX() {
        return this.nGq;
    }

    public PieChartValueFormatter evY() {
    }

    public boolean evo() {
        return this.nFE;
    }

    public boolean evp() {
    }

    public PieChartData fb(float f) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        for(Object object0: this.values) {
            ((SliceValue)object0).finish();
        }
    }

    public List getValues() {
        return this.values;
    }

    public PieChartData hl(List list0) {
    }

    public PieChartData xS(boolean z) {
    }

    public PieChartData xT(boolean z) {
        this.nFF = z;
        if(z) {
            this.nFE = false;
        }
        return this;
    }

    public PieChartData xU(boolean z) {
    }

    public PieChartData xV(boolean z) {
    }
}

