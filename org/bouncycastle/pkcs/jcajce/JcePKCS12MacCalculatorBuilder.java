package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.MacOutputStream;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder;

public class JcePKCS12MacCalculatorBuilder implements PKCS12MacCalculatorBuilder {
    private ASN1ObjectIdentifier algorithm;
    private JcaJceHelper helper;
    private int iterationCount;
    private SecureRandom random;
    private int saltLength;

    public JcePKCS12MacCalculatorBuilder() {
        this(OIWObjectIdentifiers.idSHA1);
    }

    public JcePKCS12MacCalculatorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static ASN1ObjectIdentifier access$000(JcePKCS12MacCalculatorBuilder jcePKCS12MacCalculatorBuilder0) {
    }

    static int access$100(JcePKCS12MacCalculatorBuilder jcePKCS12MacCalculatorBuilder0) {
    }

    @Override  // org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder
    public MacCalculator build(char[] arr_c) throws OperatorCreationException {

        class org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilder.1 implements MacCalculator {
            final SecretKey val$key;
            final Mac val$mac;
            final byte[] val$salt;

            org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilder.1(JcePKCS12MacCalculatorBuilder jcePKCS12MacCalculatorBuilder0, byte[] arr_b, Mac mac0, SecretKey secretKey0) {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public GenericKey getKey() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public byte[] getMac() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public OutputStream getOutputStream() {
                return new MacOutputStream(this.val$mac);
            }
        }

    }

    @Override  // org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder
    public AlgorithmIdentifier getDigestAlgorithmIdentifier() {
    }

    public JcePKCS12MacCalculatorBuilder setIterationCount(int v) {
    }

    public JcePKCS12MacCalculatorBuilder setProvider(String s) {
    }

    public JcePKCS12MacCalculatorBuilder setProvider(Provider provider0) {
    }
}

