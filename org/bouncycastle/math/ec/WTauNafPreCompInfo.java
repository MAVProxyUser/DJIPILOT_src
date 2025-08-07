package org.bouncycastle.math.ec;

public class WTauNafPreCompInfo implements PreCompInfo {
    protected AbstractF2m[] preComp;

    public WTauNafPreCompInfo() {
        this.preComp = null;
    }

    public AbstractF2m[] getPreComp() {
        return this.preComp;
    }

    public void setPreComp(AbstractF2m[] arr_eCPoint$AbstractF2m) {
        this.preComp = arr_eCPoint$AbstractF2m;
    }
}

