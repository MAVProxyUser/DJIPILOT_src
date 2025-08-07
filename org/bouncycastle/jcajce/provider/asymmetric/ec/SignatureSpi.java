package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.crypto.signers.ECDSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSABase;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder;

public class SignatureSpi extends DSABase {
    static class PlainDSAEncoder implements DSAEncoder {
        private PlainDSAEncoder() {
        }

        PlainDSAEncoder(org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi.1 signatureSpi$10) {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public BigInteger[] decode(byte[] arr_b) throws IOException {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public byte[] encode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
        }

        private byte[] makeUnsigned(BigInteger bigInteger0) {
        }
    }

    static class StdDSAEncoder implements DSAEncoder {
        private StdDSAEncoder() {
        }

        StdDSAEncoder(org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi.1 signatureSpi$10) {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public BigInteger[] decode(byte[] arr_b) throws IOException {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.DSAEncoder
        public byte[] encode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
        }
    }

    public static class ecCVCDSA224 extends SignatureSpi {
    }

    public static class ecCVCDSA256 extends SignatureSpi {
    }

    public static class ecCVCDSA384 extends SignatureSpi {
    }

    public static class ecCVCDSA512 extends SignatureSpi {
        public ecCVCDSA512() {
            super(DigestFactory.createSHA512(), new ECDSASigner(), new PlainDSAEncoder(null));
        }
    }

    public static class ecCVCDSA extends SignatureSpi {
        public ecCVCDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(), new PlainDSAEncoder(null));
        }
    }

    public static class ecDSA224 extends SignatureSpi {
    }

    public static class ecDSA256 extends SignatureSpi {
    }

    public static class ecDSA384 extends SignatureSpi {
        public ecDSA384() {
            super(DigestFactory.createSHA384(), new ECDSASigner(), new StdDSAEncoder(null));
        }
    }

    public static class ecDSA512 extends SignatureSpi {
    }

    public static class ecDSA extends SignatureSpi {
        public ecDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(), new StdDSAEncoder(null));
        }
    }

    public static class ecDSARipeMD160 extends SignatureSpi {
    }

    public static class ecDSASha3_224 extends SignatureSpi {
    }

    public static class ecDSASha3_256 extends SignatureSpi {
    }

    public static class ecDSASha3_384 extends SignatureSpi {
    }

    public static class ecDSASha3_512 extends SignatureSpi {
    }

    public static class ecDSAnone extends SignatureSpi {
        public ecDSAnone() {
            super(new NullDigest(), new ECDSASigner(), new StdDSAEncoder(null));
        }
    }

    public static class ecDetDSA224 extends SignatureSpi {
        public ecDetDSA224() {
            super(DigestFactory.createSHA224(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA224())), new StdDSAEncoder(null));
        }
    }

    public static class ecDetDSA256 extends SignatureSpi {
    }

    public static class ecDetDSA384 extends SignatureSpi {
    }

    public static class ecDetDSA512 extends SignatureSpi {
    }

    public static class ecDetDSA extends SignatureSpi {
        public ecDetDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA1())), new StdDSAEncoder(null));
        }
    }

    public static class ecDetDSASha3_224 extends SignatureSpi {
    }

    public static class ecDetDSASha3_256 extends SignatureSpi {
    }

    public static class ecDetDSASha3_384 extends SignatureSpi {
    }

    public static class ecDetDSASha3_512 extends SignatureSpi {
    }

    public static class ecNR224 extends SignatureSpi {
    }

    public static class ecNR256 extends SignatureSpi {
    }

    public static class ecNR384 extends SignatureSpi {
    }

    public static class ecNR512 extends SignatureSpi {
    }

    public static class ecNR extends SignatureSpi {
    }

    public static class ecPlainDSARP160 extends SignatureSpi {
    }

    SignatureSpi(Digest digest0, DSA dSA0, DSAEncoder dSAEncoder0) {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
    }

    class org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi.1 {
    }

}

