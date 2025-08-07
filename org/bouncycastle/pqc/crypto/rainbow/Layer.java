package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import org.bouncycastle.pqc.crypto.rainbow.util.RainbowUtil;

public class Layer {
    private short[][][] coeff_alpha;
    private short[][][] coeff_beta;
    private short[] coeff_eta;
    private short[][] coeff_gamma;
    private int oi;
    private int vi;
    private int viNext;

    public Layer(byte b, byte b1, short[][][] arr3_v, short[][][] arr3_v1, short[][] arr2_v, short[] arr_v) {
    }

    public Layer(int v, int v1, SecureRandom secureRandom0) {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof Layer)) && this.vi == ((Layer)object0).getVi() && this.viNext == ((Layer)object0).getViNext() && this.oi == ((Layer)object0).getOi() && (RainbowUtil.equals(this.coeff_alpha, ((Layer)object0).getCoeffAlpha())) && (RainbowUtil.equals(this.coeff_beta, ((Layer)object0).getCoeffBeta())) && (RainbowUtil.equals(this.coeff_gamma, ((Layer)object0).getCoeffGamma())) && (RainbowUtil.equals(this.coeff_eta, ((Layer)object0).getCoeffEta()));
    }

    public short[][][] getCoeffAlpha() {
    }

    public short[][][] getCoeffBeta() {
    }

    public short[] getCoeffEta() {
    }

    public short[][] getCoeffGamma() {
    }

    public int getOi() {
    }

    public int getVi() {
    }

    public int getViNext() {
    }

    @Override
    public int hashCode() {
    }

    public short[][] plugInVinegars(short[] arr_v) {
    }
}

