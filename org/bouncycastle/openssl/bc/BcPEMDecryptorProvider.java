package org.bouncycastle.openssl.bc;

import org.bouncycastle.openssl.PEMDecryptor;
import org.bouncycastle.openssl.PEMDecryptorProvider;
import org.bouncycastle.openssl.PEMException;

public class BcPEMDecryptorProvider implements PEMDecryptorProvider {
    private final char[] password;

    public BcPEMDecryptorProvider(char[] arr_c) {
    }

    static char[] access$000(BcPEMDecryptorProvider bcPEMDecryptorProvider0) {
        return bcPEMDecryptorProvider0.password;
    }

    @Override  // org.bouncycastle.openssl.PEMDecryptorProvider
    public PEMDecryptor get(String s) {

        class org.bouncycastle.openssl.bc.BcPEMDecryptorProvider.1 implements PEMDecryptor {
            final String val$dekAlgName;

            org.bouncycastle.openssl.bc.BcPEMDecryptorProvider.1(String s) {
                BcPEMDecryptorProvider.this = bcPEMDecryptorProvider0;
                this.val$dekAlgName = s;
                super();
            }

            @Override  // org.bouncycastle.openssl.PEMDecryptor
            public byte[] decrypt(byte[] arr_b, byte[] arr_b1) throws PEMException {
            }
        }

    }
}

