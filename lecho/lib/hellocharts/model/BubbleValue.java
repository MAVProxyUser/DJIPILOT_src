package lecho.lib.hellocharts.model;

import lecho.lib.hellocharts.util.ChartUtils;

public class BubbleValue {
    private int color;
    private char[] nFA;
    private float nFI;
    private float nFJ;
    private float nFK;
    private float nFL;
    private float nFM;
    private float nFN;
    private int nFO;
    private ValueShape nFP;
    private float x;
    private float y;
    private float z;

    public BubbleValue() {
    }

    public BubbleValue(float f, float f1, float f2) {
        this.color = ChartUtils.nIz;
        this.nFO = ChartUtils.nIA;
        this.nFP = ValueShape.CIRCLE;
        this.Wwwwwww(f, f1, f2);
    }

    public BubbleValue(float f, float f1, float f2, int v) {
    }

    public BubbleValue(BubbleValue bubbleValue0) {
        this.color = ChartUtils.nIz;
        this.nFO = ChartUtils.nIA;
        this.nFP = ValueShape.CIRCLE;
        this.Wwwwwww(bubbleValue0.x, bubbleValue0.y, bubbleValue0.z);
        this.ZJ(bubbleValue0.color);
        this.nFA = bubbleValue0.nFA;
    }

    public BubbleValue Eq(String s) {
    }

    public BubbleValue Illllllllllllllll(char[] arr_c) {
    }

    public BubbleValue Wwwwww(float f, float f1, float f2) {
    }

    public BubbleValue Wwwwwww(float f, float f1, float f2) {
    }

    public BubbleValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueShape valueShape0) {
        this.nFP = valueShape0;
        return this;
    }

    public BubbleValue ZJ(int v) {
        this.color = v;
        this.nFO = ChartUtils.aaf(v);
        return this;
    }

    public void eW(float f) {
        this.x = this.nFI + this.nFL * f;
        this.y = this.nFJ + this.nFM * f;
        this.z = this.nFK + this.nFN * f;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public char[] evl() {
    }

    public char[] evm() {
        return this.nFA;
    }

    public int evt() {
    }

    public ValueShape evu() {
    }

    public void finish() {
    }

    public int getColor() {
    }

    public float getX() {
    }

    public float getY() {
    }

    public float getZ() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "BubbleValue [x=" + this.x + ", y=" + this.y + ", z=" + this.z + "]";
    }
}

