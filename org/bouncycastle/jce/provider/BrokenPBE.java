package org.bouncycastle.jce.provider;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;

public interface BrokenPBE {
    public static class Util {
        private static PBEParametersGenerator makePBEGenerator(int v, int v1) {
        }

        static CipherParameters makePBEMacParameters(BCPBEKey bCPBEKey0, AlgorithmParameterSpec algorithmParameterSpec0, int v, int v1, int v2) {
            if(algorithmParameterSpec0 != null && ((algorithmParameterSpec0 instanceof PBEParameterSpec))) {
                PBEParametersGenerator pBEParametersGenerator0 = Util.makePBEGenerator(v, v1);
                byte[] arr_b = bCPBEKey0.getEncoded();
                pBEParametersGenerator0.init(arr_b, ((PBEParameterSpec)algorithmParameterSpec0).getSalt(), ((PBEParameterSpec)algorithmParameterSpec0).getIterationCount());
                CipherParameters cipherParameters0 = pBEParametersGenerator0.generateDerivedMacParameters(v2);
                for(int v3 = 0; v3 != arr_b.length; ++v3) {
                    arr_b[v3] = 0;
                }
                return cipherParameters0;
            }
            throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
        }

        static CipherParameters makePBEParameters(BCPBEKey bCPBEKey0, AlgorithmParameterSpec algorithmParameterSpec0, int v, int v1, String s, int v2, int v3) {
        }

        private static void setOddParity(byte[] arr_b) {
        }
    }

    public static final int MD5;
    public static final int OLD_PKCS12;
    public static final int PKCS12;
    public static final int PKCS5S1;
    public static final int PKCS5S2;
    public static final int RIPEMD160;
    public static final int SHA1;

}

