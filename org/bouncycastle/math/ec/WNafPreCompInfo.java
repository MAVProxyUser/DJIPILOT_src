package org.bouncycastle.math.ec;

public class WNafPreCompInfo implements PreCompInfo {
    protected ECPoint[] preComp;
    protected ECPoint[] preCompNeg;
    protected ECPoint twice;

    public ECPoint[] getPreComp() {
    }

    public ECPoint[] getPreCompNeg() {
        return this.preCompNeg;
    }

    public ECPoint getTwice() {
    }

    public void setPreComp(ECPoint[] arr_eCPoint) {
    }

    public void setPreCompNeg(ECPoint[] arr_eCPoint) {
    }

    public void setTwice(ECPoint eCPoint0) {
    }
}

