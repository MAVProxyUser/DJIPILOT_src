package org.bouncycastle.jce.spec;

import org.bouncycastle.math.ec.ECPoint;

public class ECPublicKeySpec extends ECKeySpec {
    private ECPoint q;

    public ECPublicKeySpec(ECPoint eCPoint0, ECParameterSpec eCParameterSpec0) {
        super(eCParameterSpec0);
        if(eCPoint0.getCurve() != null) {
            eCPoint0 = eCPoint0.normalize();
        }
        this.q = eCPoint0;
    }

    public ECPoint getQ() {
        return this.q;
    }
}

