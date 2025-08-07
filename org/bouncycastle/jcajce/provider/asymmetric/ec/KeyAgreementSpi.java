package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.x9.X9IntegerConverter;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.agreement.ECDHCBasicAgreement;
import org.bouncycastle.crypto.agreement.ECMQVBasicAgreement;
import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.jcajce.spec.MQVParameterSpec;
import org.bouncycastle.jcajce.spec.UserKeyingMaterialSpec;

public class KeyAgreementSpi extends BaseAgreementSpi {
    public static class CDHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class CDHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class CDHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA256KDFAndSharedInfo() {
            super("ECCDHwithSHA256KDF", new ECDHCBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA256()));
        }
    }

    public static class CDHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class CDHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class DH extends KeyAgreementSpi {
        public DH() {
            super("ECDH", new ECDHBasicAgreement(), null);
        }
    }

    public static class DHC extends KeyAgreementSpi {
    }

    public static class DHwithSHA1CKDF extends KeyAgreementSpi {
    }

    public static class DHwithSHA1KDF extends KeyAgreementSpi {
    }

    public static class DHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class DHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class DHwithSHA256CKDF extends KeyAgreementSpi {
    }

    public static class DHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA256KDFAndSharedInfo() {
            super("ECDHwithSHA256KDF", new ECDHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA256()));
        }
    }

    public static class DHwithSHA384CKDF extends KeyAgreementSpi {
    }

    public static class DHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA384KDFAndSharedInfo() {
            super("ECDHwithSHA384KDF", new ECDHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA384()));
        }
    }

    public static class DHwithSHA512CKDF extends KeyAgreementSpi {
    }

    public static class DHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA512KDFAndSharedInfo() {
            super("ECDHwithSHA512KDF", new ECDHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA512()));
        }
    }

    public static class MQV extends KeyAgreementSpi {
        public MQV() {
            super("ECMQV", new ECMQVBasicAgreement(), null);
        }
    }

    public static class MQVwithSHA1CKDF extends KeyAgreementSpi {
    }

    public static class MQVwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA1KDFAndSharedInfo() {
            super("ECMQVwithSHA1KDF", new ECMQVBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()));
        }
    }

    public static class MQVwithSHA224CKDF extends KeyAgreementSpi {
    }

    public static class MQVwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class MQVwithSHA256CKDF extends KeyAgreementSpi {
        public MQVwithSHA256CKDF() {
            super("ECMQVwithSHA256CKDF", new ECMQVBasicAgreement(), new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
        }
    }

    public static class MQVwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class MQVwithSHA384CKDF extends KeyAgreementSpi {
        public MQVwithSHA384CKDF() {
            super("ECMQVwithSHA384CKDF", new ECMQVBasicAgreement(), new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
        }
    }

    public static class MQVwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
    }

    public static class MQVwithSHA512CKDF extends KeyAgreementSpi {
    }

    public static class MQVwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
    }

    private BasicAgreement agreement;
    private static final X9IntegerConverter converter;
    private String kaAlgorithm;
    private MQVParameterSpec mqvParameters;
    private ECDomainParameters parameters;
    private BigInteger result;

    static {
    }

    protected KeyAgreementSpi(String s, BasicAgreement basicAgreement0, DerivationFunction derivationFunction0) {
    }

    protected byte[] bigIntToBytes(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] calcSecret() {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected Key engineDoPhase(Key key0, boolean z) throws InvalidKeyException, IllegalStateException {

        class org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi.1 extends InvalidKeyException {
            final Exception val$e;

            org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi.1(KeyAgreementSpi keyAgreementSpi0, String s, Exception exception0) {
            }

            @Override
            public Throwable getCause() {
                return this.val$e;
            }
        }

    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if(algorithmParameterSpec0 != null && !(algorithmParameterSpec0 instanceof MQVParameterSpec) && !(algorithmParameterSpec0 instanceof UserKeyingMaterialSpec)) {
            throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
        }
        this.initFromKey(key0, algorithmParameterSpec0);
    }

    private static String getSimpleName(Class class0) {
    }

    private void initFromKey(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException {
    }
}

