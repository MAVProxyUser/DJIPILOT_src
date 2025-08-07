package org.bouncycastle.pqc.jcajce.provider.rainbow;

import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.rainbow.Layer;
import org.bouncycastle.pqc.crypto.rainbow.RainbowPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.rainbow.util.RainbowUtil;
import org.bouncycastle.pqc.jcajce.spec.RainbowPrivateKeySpec;

public class BCRainbowPrivateKey implements PrivateKey {
    private short[][] A1inv;
    private short[][] A2inv;
    private short[] b1;
    private short[] b2;
    private Layer[] layers;
    private static final long serialVersionUID;
    private int[] vi;

    public BCRainbowPrivateKey(RainbowPrivateKeyParameters rainbowPrivateKeyParameters0) {
    }

    public BCRainbowPrivateKey(RainbowPrivateKeySpec rainbowPrivateKeySpec0) {
        this(rainbowPrivateKeySpec0.getInvA1(), rainbowPrivateKeySpec0.getB1(), rainbowPrivateKeySpec0.getInvA2(), rainbowPrivateKeySpec0.getB2(), rainbowPrivateKeySpec0.getVi(), rainbowPrivateKeySpec0.getLayers());
    }

    public BCRainbowPrivateKey(short[][] arr2_v, short[] arr_v, short[][] arr2_v1, short[] arr_v1, int[] arr_v2, Layer[] arr_layer) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof BCRainbowPrivateKey))) {
            int v = !RainbowUtil.equals(this.A1inv, ((BCRainbowPrivateKey)object0).getInvA1()) || !RainbowUtil.equals(this.A2inv, ((BCRainbowPrivateKey)object0).getInvA2()) || !RainbowUtil.equals(this.b1, ((BCRainbowPrivateKey)object0).getB1()) || !RainbowUtil.equals(this.b2, ((BCRainbowPrivateKey)object0).getB2()) || !Arrays.equals(this.vi, ((BCRainbowPrivateKey)object0).getVi()) ? 0 : 1;
            if(this.layers.length != ((BCRainbowPrivateKey)object0).getLayers().length) {
                return false;
            }
            for(int v1 = this.layers.length - 1; v1 >= 0; --v1) {
                v &= this.layers[v1].equals(((BCRainbowPrivateKey)object0).getLayers()[v1]);
            }
            return v != 0;
        }
        return false;
    }

    @Override
    public final String getAlgorithm() {
    }

    public short[] getB1() {
    }

    public short[] getB2() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
        return "PKCS#8";
    }

    public short[][] getInvA1() {
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public Layer[] getLayers() {
    }

    public int[] getVi() {
    }

    @Override
    public int hashCode() {
    }
}

