package lecho.lib.hellocharts.model;

import java.util.Arrays;

public class PointValue {
    private char[] nFA;
    private float nFI;
    private float nFJ;
    private float nFL;
    private float nFM;
    private float x;
    private float y;

    public PointValue() {
    }

    public PointValue(float f, float f1) {
    }

    public PointValue(PointValue pointValue0) {
    }

    public PointValue Et(String s) {
    }

    public PointValue Illlllllllllllll(char[] arr_c) {
    }

    public PointValue Ssssssss(float f, float f1) {
    }

    public PointValue Sssssssss(float f, float f1) {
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

    public void finish() {
        this.Sssssssss(this.nFI + this.nFL, this.nFJ + this.nFM);
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.x == 0.0f ? 0 : Float.floatToIntBits(this.x);
        int v2 = this.y == 0.0f ? 0 : Float.floatToIntBits(this.y);
        int v3 = this.nFI == 0.0f ? 0 : Float.floatToIntBits(this.nFI);
        int v4 = this.nFJ == 0.0f ? 0 : Float.floatToIntBits(this.nFJ);
        int v5 = this.nFL == 0.0f ? 0 : Float.floatToIntBits(this.nFL);
        int v6 = this.nFM == 0.0f ? 0 : Float.floatToIntBits(this.nFM);
        char[] arr_c = this.nFA;
        if(arr_c != null) {
            v = Arrays.hashCode(arr_c);
        }
        return (((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v;
    }

    @Override
    public String toString() {
    }
}

