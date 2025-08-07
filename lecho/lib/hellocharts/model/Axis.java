package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import lecho.lib.hellocharts.formatter.AxisValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleAxisValueFormatter;
import lecho.lib.hellocharts.util.ChartUtils;

public class Axis {
    private int mwN;
    public static final int nFh;
    public static final int nFs;
    private int nFt;
    private boolean nFu;
    private boolean nFv;
    private boolean nFw;
    private AxisValueFormatter nFx;
    private boolean nFy;
    private boolean nFz;
    private String name;
    private int textColor;
    private int textSize;
    private Typeface typeface;
    private List values;

    public Axis() {
    }

    public Axis(List list0) {
        this.textSize = 12;
        this.nFt = 3;
        this.values = new ArrayList();
        this.nFu = true;
        this.nFv = false;
        this.nFw = false;
        this.textColor = 0xFFCCCCCC;
        this.mwN = ChartUtils.nIA;
        this.nFx = new SimpleAxisValueFormatter();
        this.nFy = true;
        this.nFz = false;
        this.hg(list0);
    }

    public Axis(Axis axis0) {
        this.textSize = 12;
        this.nFt = 3;
        this.values = new ArrayList();
        this.nFu = true;
        this.nFv = false;
        this.nFw = false;
        this.textColor = 0xFFCCCCCC;
        this.mwN = ChartUtils.nIA;
        this.nFx = new SimpleAxisValueFormatter();
        this.nFy = true;
        this.nFz = false;
        this.name = axis0.name;
        this.nFu = axis0.nFu;
        this.nFv = axis0.nFv;
        this.nFw = axis0.nFw;
        this.textColor = axis0.textColor;
        this.mwN = axis0.mwN;
        this.textSize = axis0.textSize;
        this.nFt = axis0.nFt;
        this.typeface = axis0.typeface;
        this.nFx = axis0.nFx;
        this.nFy = axis0.nFy;
        for(Object object0: axis0.values) {
            this.values.add(new AxisValue(((AxisValue)object0)));
        }
    }

    public Axis Eo(String s) {
    }

    public static Axis Wwwwwwww(float f, float f1, float f2) {
        ArrayList arrayList0 = new ArrayList();
        while((f <= f1)) {
            arrayList0.add(new AxisValue(f));
            f += f2;
        }
        return new Axis(arrayList0);
    }

    public static Axis Wwwwwwwwwww(List list0, List list1) {
        if(list0.size() == list1.size()) {
            ArrayList arrayList0 = new ArrayList();
            int v = 0;
            for(Object object0: list0) {
                String s = (String)list1.get(v);
                arrayList0.add(new AxisValue(((float)(((Float)object0)))).Ep(s));
                ++v;
            }
            return new Axis(arrayList0);
        }
        throw new IllegalArgumentException("Values and labels lists must have the same size!");
    }

    public Axis Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
        this.typeface = typeface0;
        return this;
    }

    public Axis Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AxisValueFormatter axisValueFormatter0) {
    }

    public Axis ZE(int v) {
    }

    public Axis ZF(int v) {
    }

    public Axis ZG(int v) {
    }

    public Axis ZH(int v) {
    }

    public boolean evd() {
    }

    public boolean eve() {
    }

    public boolean evf() {
    }

    public int evg() {
    }

    public int evh() {
    }

    public AxisValueFormatter evi() {
    }

    public boolean evj() {
    }

    public boolean evk() {
    }

    public String getName() {
        return this.name;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public int getTextSize() {
    }

    public Typeface getTypeface() {
    }

    public List getValues() {
    }

    public static Axis hf(List list0) {
    }

    public Axis hg(List list0) {
    }

    public Axis xB(boolean z) {
    }

    public Axis xC(boolean z) {
    }

    public Axis xD(boolean z) {
    }

    public Axis xE(boolean z) {
    }

    public Axis xF(boolean z) {
    }
}

