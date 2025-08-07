package org.bouncycastle.pqc.jcajce.provider.rainbow;

import java.security.PublicKey;
import org.bouncycastle.pqc.crypto.rainbow.RainbowParameters;
import org.bouncycastle.pqc.crypto.rainbow.RainbowPublicKeyParameters;
import org.bouncycastle.pqc.crypto.rainbow.util.RainbowUtil;
import org.bouncycastle.pqc.jcajce.spec.RainbowPublicKeySpec;

public class BCRainbowPublicKey implements PublicKey {
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;
    private RainbowParameters rainbowParams;
    private static final long serialVersionUID;

    public BCRainbowPublicKey(int v, short[][] arr2_v, short[][] arr2_v1, short[] arr_v) {
    }

    public BCRainbowPublicKey(RainbowPublicKeyParameters rainbowPublicKeyParameters0) {
    }

    public BCRainbowPublicKey(RainbowPublicKeySpec rainbowPublicKeySpec0) {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof BCRainbowPublicKey)) && this.docLength == ((BCRainbowPublicKey)object0).getDocLength() && (RainbowUtil.equals(this.coeffquadratic, ((BCRainbowPublicKey)object0).getCoeffQuadratic())) && (RainbowUtil.equals(this.coeffsingular, ((BCRainbowPublicKey)object0).getCoeffSingular())) && (RainbowUtil.equals(this.coeffscalar, ((BCRainbowPublicKey)object0).getCoeffScalar()));
    }

    @Override
    public final String getAlgorithm() {
    }

    public short[][] getCoeffQuadratic() {
    }

    public short[] getCoeffScalar() {
    }

    public short[][] getCoeffSingular() {
    }

    public int getDocLength() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
        return "X.509";
    }

    @Override
    public int hashCode() {
    }
}

