package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder;
import org.bouncycastle.pkcs.PKCS12MacCalculatorBuilderProvider;

public class JcePKCS12MacCalculatorBuilderProvider implements PKCS12MacCalculatorBuilderProvider {
    private JcaJceHelper helper;

    static JcaJceHelper access$000(JcePKCS12MacCalculatorBuilderProvider jcePKCS12MacCalculatorBuilderProvider0) {
    }

    @Override  // org.bouncycastle.pkcs.PKCS12MacCalculatorBuilderProvider
    public PKCS12MacCalculatorBuilder get(AlgorithmIdentifier algorithmIdentifier0) {

        class org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilderProvider.1 implements PKCS12MacCalculatorBuilder {
            final AlgorithmIdentifier val$algorithmIdentifier;

            org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilderProvider.1(JcePKCS12MacCalculatorBuilderProvider jcePKCS12MacCalculatorBuilderProvider0, AlgorithmIdentifier algorithmIdentifier0) {
            }

            @Override  // org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder
            public MacCalculator build(char[] arr_c) throws OperatorCreationException {

                class org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilderProvider.1.1 implements MacCalculator {
                    final ASN1ObjectIdentifier val$algorithm;
                    final SecretKey val$key;
                    final Mac val$mac;
                    final PKCS12PBEParams val$pbeParams;

                    org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilderProvider.1.1(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PKCS12PBEParams pKCS12PBEParams0, Mac mac0, SecretKey secretKey0) {
                        org.bouncycastle.pkcs.jcajce.JcePKCS12MacCalculatorBuilderProvider.1.this = jcePKCS12MacCalculatorBuilderProvider$10;
                        this.val$algorithm = aSN1ObjectIdentifier0;
                        this.val$pbeParams = pKCS12PBEParams0;
                        this.val$mac = mac0;
                        this.val$key = secretKey0;
                        super();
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
                    }
                }

            }

            @Override  // org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder
            public AlgorithmIdentifier getDigestAlgorithmIdentifier() {
                return new AlgorithmIdentifier(this.val$algorithmIdentifier.getAlgorithm(), DERNull.INSTANCE);
            }
        }

    }

    public JcePKCS12MacCalculatorBuilderProvider setProvider(String s) {
    }

    public JcePKCS12MacCalculatorBuilderProvider setProvider(Provider provider0) {
    }
}

