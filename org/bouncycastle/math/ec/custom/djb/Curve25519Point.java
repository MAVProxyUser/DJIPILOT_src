package org.bouncycastle.math.ec.custom.djb;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;

public class Curve25519Point extends AbstractFp {
    public Curve25519Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public Curve25519Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    Curve25519Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1, arr_eCFieldElement);
        this.withCompression = z;
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    protected Curve25519FieldElement calculateJacobianModifiedW(Curve25519FieldElement curve25519FieldElement0, int[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    protected Curve25519FieldElement getJacobianModifiedW() {
        Curve25519FieldElement curve25519FieldElement0 = (Curve25519FieldElement)this.zs[1];
        if(curve25519FieldElement0 == null) {
            ECFieldElement[] arr_eCFieldElement = this.zs;
            Curve25519FieldElement curve25519FieldElement1 = this.calculateJacobianModifiedW(((Curve25519FieldElement)this.zs[0]), null);
            arr_eCFieldElement[1] = curve25519FieldElement1;
            return curve25519FieldElement1;
        }
        return curve25519FieldElement0;
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECFieldElement getZCoord(int v) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
        return this.isInfinity() ? this : new Curve25519Point(this.getCurve(), this.x, this.y.negate(), this.zs, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint threeTimes() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    protected Curve25519Point twiceJacobianModified(boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

