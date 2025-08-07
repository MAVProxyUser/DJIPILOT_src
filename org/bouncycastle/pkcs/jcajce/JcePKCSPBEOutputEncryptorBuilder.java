package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.operator.SecretKeySizeProvider;

public class JcePKCSPBEOutputEncryptorBuilder {
    private ASN1ObjectIdentifier algorithm;
    private JcaJceHelper helper;
    private int iterationCount;
    private ASN1ObjectIdentifier keyEncAlgorithm;
    private SecretKeySizeProvider keySizeProvider;
    private SecureRandom random;

    public JcePKCSPBEOutputEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private static byte[] PKCS12PasswordToBytes(char[] arr_c) {
    }

    private static byte[] PKCS5PasswordToBytes(char[] arr_c) {
    }

    static boolean access$000(JcePKCSPBEOutputEncryptorBuilder jcePKCSPBEOutputEncryptorBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static byte[] access$100(char[] arr_c) {
    }

    static byte[] access$200(char[] arr_c) {
    }

    public OutputEncryptor build(char[] arr_c) throws OperatorCreationException {

        class org.bouncycastle.pkcs.jcajce.JcePKCSPBEOutputEncryptorBuilder.1 implements OutputEncryptor {
            final Cipher val$cipher;
            final AlgorithmIdentifier val$encryptionAlg;
            final char[] val$password;

            org.bouncycastle.pkcs.jcajce.JcePKCSPBEOutputEncryptorBuilder.1(JcePKCSPBEOutputEncryptorBuilder jcePKCSPBEOutputEncryptorBuilder0, AlgorithmIdentifier algorithmIdentifier0, Cipher cipher0, char[] arr_c) {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public GenericKey getKey() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public OutputStream getOutputStream(OutputStream outputStream0) {
                return new CipherOutputStream(outputStream0, this.val$cipher);
            }
        }

    }

    private boolean isPKCS12(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public JcePKCSPBEOutputEncryptorBuilder setIterationCount(int v) {
        this.iterationCount = v;
        return this;
    }

    public JcePKCSPBEOutputEncryptorBuilder setKeySizeProvider(SecretKeySizeProvider secretKeySizeProvider0) {
    }

    public JcePKCSPBEOutputEncryptorBuilder setProvider(String s) {
    }

    public JcePKCSPBEOutputEncryptorBuilder setProvider(Provider provider0) {
    }
}

