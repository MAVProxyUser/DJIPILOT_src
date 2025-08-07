package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.pqc.crypto.rainbow.util.ComputeInField;

public class RainbowKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private short[][] A1;
    private short[][] A1inv;
    private short[][] A2;
    private short[][] A2inv;
    private short[] b1;
    private short[] b2;
    private boolean initialized;
    private Layer[] layers;
    private int numOfLayers;
    private short[][] pub_quadratic;
    private short[] pub_scalar;
    private short[][] pub_singular;
    private RainbowKeyGenerationParameters rainbowParams;
    private SecureRandom sr;
    private int[] vi;

    private void compactPublicKey(short[][][] arr3_v) {
    }

    private void computePublicKey() {
    }

    public AsymmetricCipherKeyPair genKeyPair() {
    }

    private void generateF() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    private void generateL1() {
    }

    private void generateL2() {
        int v = this.vi[this.vi.length - 1];
        this.A2 = new short[v][v];
        this.A2inv = (short[][])0;
        ComputeInField computeInField0 = new ComputeInField();
        while(this.A2inv == null) {
            for(int v2 = 0; v2 < v; ++v2) {
                for(int v3 = 0; v3 < v; ++v3) {
                    short[] arr_v = this.A2[v2];
                    arr_v[v3] = (short)(this.sr.nextInt() & 0xFF);
                }
            }
            this.A2inv = computeInField0.inverse(this.A2);
        }
        this.b2 = new short[v];
        for(int v1 = 0; v1 < v; ++v1) {
            short[] arr_v1 = this.b2;
            arr_v1[v1] = (short)(this.sr.nextInt() & 0xFF);
        }
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
    }

    public void initialize(KeyGenerationParameters keyGenerationParameters0) {
    }

    private void initializeDefault() {
    }

    private void keygen() {
    }
}

