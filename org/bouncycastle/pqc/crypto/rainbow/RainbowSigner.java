package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.MessageSigner;
import org.bouncycastle.pqc.crypto.rainbow.util.ComputeInField;
import org.bouncycastle.pqc.crypto.rainbow.util.GF2Field;

public class RainbowSigner implements MessageSigner {
    private ComputeInField cf;
    RainbowKeyParameters key;
    private SecureRandom random;
    int signableDocumentLength;
    private short[] x;

    public RainbowSigner() {
        this.cf = new ComputeInField();
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public byte[] generateSignature(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private short[] initSign(Layer[] arr_layer, short[] arr_v) {
    }

    private short[] makeMessageRepresentative(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public boolean verifySignature(byte[] arr_b, byte[] arr_b1) {
    }

    private short[] verifySignatureIntern(short[] arr_v) {
        short[][] arr2_v = ((RainbowPublicKeyParameters)this.key).getCoeffQuadratic();
        short[][] arr2_v1 = ((RainbowPublicKeyParameters)this.key).getCoeffSingular();
        short[] arr_v1 = ((RainbowPublicKeyParameters)this.key).getCoeffScalar();
        short[] arr_v2 = new short[arr2_v.length];
        for(int v = 0; v < arr2_v.length; ++v) {
            int v1 = 0;
            for(int v2 = 0; v1 < arr2_v1[0].length; v2 = v3) {
                int v3 = v2;
                for(int v4 = v1; v4 < arr2_v1[0].length; ++v4) {
                    int v5 = GF2Field.multElem(arr2_v[v][v3], GF2Field.multElem(arr_v[v1], arr_v[v4]));
                    arr_v2[v] = GF2Field.addElem(arr_v2[v], ((short)v5));
                    ++v3;
                }
                int v6 = GF2Field.multElem(arr2_v1[v][v1], arr_v[v1]);
                arr_v2[v] = GF2Field.addElem(arr_v2[v], ((short)v6));
                ++v1;
            }
            arr_v2[v] = GF2Field.addElem(arr_v2[v], arr_v1[v]);
        }
        return arr_v2;
    }
}

