package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSABase;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder;

public class GMSignatureSpi extends DSABase {
    static class PlainDSAEncoder implements DSAEncoder {
        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public BigInteger[] decode(byte[] arr_b) throws IOException {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public byte[] encode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
        }

        private byte[] makeUnsigned(BigInteger bigInteger0) {
            byte[] arr_b = bigInteger0.toByteArray();
            if(arr_b[0] == 0) {
                byte[] arr_b1 = new byte[arr_b.length - 1];
                System.arraycopy(arr_b, 1, arr_b1, 0, arr_b1.length);
                return arr_b1;
            }
            return arr_b;
        }
    }

    static class StdDSAEncoder implements DSAEncoder {
        private StdDSAEncoder() {
        }

        StdDSAEncoder(org.bouncycastle.jcajce.provider.asymmetric.ec.GMSignatureSpi.1 gMSignatureSpi$10) {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public BigInteger[] decode(byte[] arr_b) throws IOException {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public byte[] encode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
        }
    }

    public static class sm3WithSM2 extends GMSignatureSpi {
    }

    GMSignatureSpi(Digest digest0, DSA dSA0, DSAEncoder dSAEncoder0) {
        super(digest0, dSA0, dSAEncoder0);
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
    }

    class org.bouncycastle.jcajce.provider.asymmetric.ec.GMSignatureSpi.1 {
    }

}

