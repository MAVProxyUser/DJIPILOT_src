package org.bouncycastle.pkcs.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.InputDecryptor;
import org.bouncycastle.operator.InputDecryptorProvider;

public class BcPKCS12PBEInputDecryptorProviderBuilder {
    private ExtendedDigest digest;

    public BcPKCS12PBEInputDecryptorProviderBuilder() {
    }

    public BcPKCS12PBEInputDecryptorProviderBuilder(ExtendedDigest extendedDigest0) {
        this.digest = extendedDigest0;
    }

    static ExtendedDigest access$000(BcPKCS12PBEInputDecryptorProviderBuilder bcPKCS12PBEInputDecryptorProviderBuilder0) {
        return bcPKCS12PBEInputDecryptorProviderBuilder0.digest;
    }

    public InputDecryptorProvider build(char[] arr_c) {
        return new InputDecryptorProvider(arr_c) {
            final char[] val$password;

            @Override  // org.bouncycastle.operator.InputDecryptorProvider
            public InputDecryptor get(AlgorithmIdentifier algorithmIdentifier0) {

                class org.bouncycastle.pkcs.bc.BcPKCS12PBEInputDecryptorProviderBuilder.1.1 implements InputDecryptor {
                    final AlgorithmIdentifier val$algorithmIdentifier;
                    final PaddedBufferedBlockCipher val$engine;

                    org.bouncycastle.pkcs.bc.BcPKCS12PBEInputDecryptorProviderBuilder.1.1(AlgorithmIdentifier algorithmIdentifier0, PaddedBufferedBlockCipher paddedBufferedBlockCipher0) {
                        org.bouncycastle.pkcs.bc.BcPKCS12PBEInputDecryptorProviderBuilder.1.this = bcPKCS12PBEInputDecryptorProviderBuilder$10;
                        this.val$algorithmIdentifier = algorithmIdentifier0;
                        this.val$engine = paddedBufferedBlockCipher0;
                        super();
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public AlgorithmIdentifier getAlgorithmIdentifier() {
                        return this.val$algorithmIdentifier;
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public InputStream getInputStream(InputStream inputStream0) {
                    }

                    public GenericKey getKey() {
                    }
                }

            }
        };
    }
}

