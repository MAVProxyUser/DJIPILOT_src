package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.jcajce.JceGenericKey;

public class JceCMSMacCalculatorBuilder {
    class CMSMacCalculator implements MacCalculator {
        private AlgorithmIdentifier algorithmIdentifier;
        private SecretKey encKey;
        private Mac mac;

        CMSMacCalculator(JceCMSMacCalculatorBuilder jceCMSMacCalculatorBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws CMSException {
        }

        @Override  // org.bouncycastle.operator.MacCalculator
        public AlgorithmIdentifier getAlgorithmIdentifier() {
        }

        @Override  // org.bouncycastle.operator.MacCalculator
        public GenericKey getKey() {
            return new JceGenericKey(this.algorithmIdentifier, this.encKey);
        }

        @Override  // org.bouncycastle.operator.MacCalculator
        public byte[] getMac() {
        }

        @Override  // org.bouncycastle.operator.MacCalculator
        public OutputStream getOutputStream() {
        }
    }

    private AlgorithmParameters algorithmParameters;
    private EnvelopedDataHelper helper;
    private final int keySize;
    private final ASN1ObjectIdentifier macOID;
    private SecureRandom random;

    public JceCMSMacCalculatorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public JceCMSMacCalculatorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) {
    }

    static EnvelopedDataHelper access$000(JceCMSMacCalculatorBuilder jceCMSMacCalculatorBuilder0) {
        return jceCMSMacCalculatorBuilder0.helper;
    }

    public MacCalculator build() throws CMSException {
    }

    public JceCMSMacCalculatorBuilder setAlgorithmParameters(AlgorithmParameters algorithmParameters0) {
        this.algorithmParameters = algorithmParameters0;
        return this;
    }

    public JceCMSMacCalculatorBuilder setProvider(String s) {
    }

    public JceCMSMacCalculatorBuilder setProvider(Provider provider0) {
    }

    public JceCMSMacCalculatorBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

