package lecho.lib.hellocharts.model;

import java.util.Arrays;
import lecho.lib.hellocharts.util.ChartUtils;

public class SubcolumnValue {
    private int color;
    private char[] nFA;
    private int nFO;
    private float nGG;
    private float nGH;
    private float value;

    public SubcolumnValue() {
        this.color = ChartUtils.nIz;
        this.nFO = ChartUtils.nIA;
        this.fe(0.0f);
    }

    public SubcolumnValue(float f) {
    }

    public SubcolumnValue(float f, int v) {
    }

    public SubcolumnValue(SubcolumnValue subcolumnValue0) {
    }

    public SubcolumnValue Ev(String s) {
        this.nFA = s.toCharArray();
        return this;
    }

    public SubcolumnValue Illlllllllllll(char[] arr_c) {
    }

    public SubcolumnValue ZZ(int v) {
        this.color = v;
        this.nFO = ChartUtils.aaf(v);
        return this;
    }

    public void eW(float f) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.color != ((SubcolumnValue)object0).color) {
                return false;
            }
            if(this.nFO != ((SubcolumnValue)object0).nFO) {
                return false;
            }
            if(Float.compare(((SubcolumnValue)object0).nGH, this.nGH) != 0) {
                return false;
            }
            if(Float.compare(((SubcolumnValue)object0).nGG, this.nGG) != 0) {
                return false;
            }
            return Float.compare(((SubcolumnValue)object0).value, this.value) != 0 ? false : Arrays.equals(this.nFA, ((SubcolumnValue)object0).nFA);
        }
        return false;
    }

    public char[] evl() {
    }

    public char[] evm() {
    }

    public int evt() {
    }

    public SubcolumnValue fe(float f) {
        this.value = f;
        this.nGG = f;
        this.nGH = 0.0f;
        return this;
    }

    public SubcolumnValue ff(float f) {
    }

    public void finish() {
    }

    public int getColor() {
    }

    public float getValue() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((this.value == 0.0f ? 0 : Float.floatToIntBits(this.value)) * 0x1F + (this.nGG == 0.0f ? 0 : Float.floatToIntBits(this.nGG))) * 0x1F + (this.nGH == 0.0f ? 0 : Float.floatToIntBits(this.nGH))) * 0x1F + this.color) * 0x1F + this.nFO) * 0x1F;
        char[] arr_c = this.nFA;
        if(arr_c != null) {
            v = Arrays.hashCode(arr_c);
        }
        return v1 + v;
    }

    @Override
    public String toString() {
    }
}

