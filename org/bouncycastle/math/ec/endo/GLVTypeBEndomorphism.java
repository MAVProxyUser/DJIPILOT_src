package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPointMap;
import org.bouncycastle.math.ec.ScaleXPointMap;

public class GLVTypeBEndomorphism implements GLVEndomorphism {
    protected final ECCurve curve;
    protected final GLVTypeBParameters parameters;
    protected final ECPointMap pointMap;

    public GLVTypeBEndomorphism(ECCurve eCCurve0, GLVTypeBParameters gLVTypeBParameters0) {
        this.curve = eCCurve0;
        this.parameters = gLVTypeBParameters0;
        this.pointMap = new ScaleXPointMap(eCCurve0.fromBigInteger(gLVTypeBParameters0.getBeta()));
    }

    protected BigInteger calculateB(BigInteger bigInteger0, BigInteger bigInteger1, int v) {
    }

    @Override  // org.bouncycastle.math.ec.endo.GLVEndomorphism
    public BigInteger[] decomposeScalar(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.math.ec.endo.ECEndomorphism
    public ECPointMap getPointMap() {
    }

    @Override  // org.bouncycastle.math.ec.endo.ECEndomorphism
    public boolean hasEfficientPointMap() {
        return true;
    }
}

