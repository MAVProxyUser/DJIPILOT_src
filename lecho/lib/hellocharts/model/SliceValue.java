package lecho.lib.hellocharts.model;

import lecho.lib.hellocharts.util.ChartUtils;

public class SliceValue {
    private int color;
    private char[] nFA;
    private int nFO;
    private int nGF;
    private float nGG;
    private float nGH;
    private static final int nGm;
    private float value;

    public SliceValue() {
    }

    public SliceValue(float f) {
    }

    public SliceValue(float f, int v) {
    }

    public SliceValue(float f, int v, int v1) {
        this.nGF = 2;
        this.color = ChartUtils.nIz;
        this.nFO = ChartUtils.nIA;
        this.fc(f);
        this.ZX(v);
        this.nGF = v1;
    }

    public SliceValue(SliceValue sliceValue0) {
    }

    public SliceValue Eu(String s) {
    }

    @Deprecated
    public SliceValue Illllllllllllll(char[] arr_c) {
        this.nFA = arr_c;
        return this;
    }

    public SliceValue ZX(int v) {
        this.color = v;
        this.nFO = ChartUtils.aaf(v);
        return this;
    }

    @Deprecated
    public SliceValue ZY(int v) {
        this.nGF = v;
        return this;
    }

    public void eW(float f) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public char[] evl() {
    }

    public char[] evm() {
    }

    public int evt() {
    }

    @Deprecated
    public int ewc() {
        return this.nGF;
    }

    public SliceValue fc(float f) {
    }

    public SliceValue fd(float f) {
    }

    public void finish() {
    }

    public int getColor() {
    }

    public float getValue() {
        return this.value;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "SliceValue [value=" + this.value + "]";
    }
}

