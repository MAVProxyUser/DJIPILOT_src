package org.bouncycastle.math.ec;

public class FixedPointPreCompInfo implements PreCompInfo {
    protected ECPoint offset;
    protected ECPoint[] preComp;
    protected int width;

    public ECPoint getOffset() {
    }

    public ECPoint[] getPreComp() {
    }

    public int getWidth() {
    }

    public void setOffset(ECPoint eCPoint0) {
        this.offset = eCPoint0;
    }

    public void setPreComp(ECPoint[] arr_eCPoint) {
    }

    public void setWidth(int v) {
        this.width = v;
    }
}

