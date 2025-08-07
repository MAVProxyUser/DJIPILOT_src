package org.bouncycastle.openssl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.util.io.pem.PemGenerationException;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemObjectGenerator;

public class PKCS8Generator implements PemObjectGenerator {
    public static final ASN1ObjectIdentifier AES_128_CBC;
    public static final ASN1ObjectIdentifier AES_192_CBC;
    public static final ASN1ObjectIdentifier AES_256_CBC;
    public static final ASN1ObjectIdentifier DES3_CBC;
    public static final ASN1ObjectIdentifier PBE_SHA1_2DES;
    public static final ASN1ObjectIdentifier PBE_SHA1_3DES;
    public static final ASN1ObjectIdentifier PBE_SHA1_RC2_128;
    public static final ASN1ObjectIdentifier PBE_SHA1_RC2_40;
    public static final ASN1ObjectIdentifier PBE_SHA1_RC4_128;
    public static final ASN1ObjectIdentifier PBE_SHA1_RC4_40;
    private PrivateKeyInfo key;
    private OutputEncryptor outputEncryptor;

    static {
    }

    public PKCS8Generator(PrivateKeyInfo privateKeyInfo0, OutputEncryptor outputEncryptor0) {
    }

    private PemObject generate(PrivateKeyInfo privateKeyInfo0, OutputEncryptor outputEncryptor0) throws PemGenerationException {
        try {
            byte[] arr_b = privateKeyInfo0.getEncoded();
            if(outputEncryptor0 == null) {
                return new PemObject("PRIVATE KEY", arr_b);
            }
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            OutputStream outputStream0 = outputEncryptor0.getOutputStream(byteArrayOutputStream0);
            outputStream0.write(privateKeyInfo0.getEncoded());
            outputStream0.close();
            return new PemObject("ENCRYPTED PRIVATE KEY", new EncryptedPrivateKeyInfo(outputEncryptor0.getAlgorithmIdentifier(), byteArrayOutputStream0.toByteArray()).getEncoded());
        }
        catch(IOException iOException0) {
            throw new PemGenerationException("unable to process encoded key data: " + iOException0.getMessage(), iOException0);
        }
    }

    @Override  // org.bouncycastle.util.io.pem.PemObjectGenerator
    public PemObject generate() throws PemGenerationException {
        OutputEncryptor outputEncryptor0 = this.outputEncryptor;
        return outputEncryptor0 == null ? this.generate(this.key, null) : this.generate(this.key, outputEncryptor0);
    }
}

