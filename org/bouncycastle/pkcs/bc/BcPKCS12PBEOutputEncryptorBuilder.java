package org.bouncycastle.pkcs.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.io.CipherOutputStream;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OutputEncryptor;

public class BcPKCS12PBEOutputEncryptorBuilder {
    private ASN1ObjectIdentifier algorithm;
    private ExtendedDigest digest;
    private BufferedBlockCipher engine;
    private int iterationCount;
    private SecureRandom random;

    public BcPKCS12PBEOutputEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, BlockCipher blockCipher0) {
    }

    public BcPKCS12PBEOutputEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, BlockCipher blockCipher0, ExtendedDigest extendedDigest0) {
        this.iterationCount = 0x400;
        this.algorithm = aSN1ObjectIdentifier0;
        this.engine = new PaddedBufferedBlockCipher(blockCipher0, new PKCS7Padding());
        this.digest = extendedDigest0;
    }

    static ASN1ObjectIdentifier access$000(BcPKCS12PBEOutputEncryptorBuilder bcPKCS12PBEOutputEncryptorBuilder0) {
    }

    static BufferedBlockCipher access$100(BcPKCS12PBEOutputEncryptorBuilder bcPKCS12PBEOutputEncryptorBuilder0) {
    }

    public OutputEncryptor build(char[] arr_c) {

        class org.bouncycastle.pkcs.bc.BcPKCS12PBEOutputEncryptorBuilder.1 implements OutputEncryptor {
            final char[] val$password;
            final PKCS12PBEParams val$pbeParams;

            org.bouncycastle.pkcs.bc.BcPKCS12PBEOutputEncryptorBuilder.1(BcPKCS12PBEOutputEncryptorBuilder bcPKCS12PBEOutputEncryptorBuilder0, PKCS12PBEParams pKCS12PBEParams0, char[] arr_c) {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public GenericKey getKey() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public OutputStream getOutputStream(OutputStream outputStream0) {
                return new CipherOutputStream(outputStream0, BcPKCS12PBEOutputEncryptorBuilder.access$100(BcPKCS12PBEOutputEncryptorBuilder.this));
            }
        }

    }

    public BcPKCS12PBEOutputEncryptorBuilder setIterationCount(int v) {
        this.iterationCount = v;
        return this;
    }
}

