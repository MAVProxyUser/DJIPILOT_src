package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.operator.OperatorCreationException;

public class PEMEncryptedKeyPair {
    private final String dekAlgName;
    private final byte[] iv;
    private final byte[] keyBytes;
    private final PEMKeyPairParser parser;

    PEMEncryptedKeyPair(String s, byte[] arr_b, byte[] arr_b1, PEMKeyPairParser pEMKeyPairParser0) {
    }

    public PEMKeyPair decryptKeyPair(PEMDecryptorProvider pEMDecryptorProvider0) throws IOException {
        try {
            byte[] arr_b = pEMDecryptorProvider0.get(this.dekAlgName).decrypt(this.keyBytes, this.iv);
            return this.parser.parse(arr_b);
        }
        catch(IOException iOException0) {
            throw iOException0;
        }
        catch(OperatorCreationException operatorCreationException0) {
            throw new PEMException("cannot create extraction operator: " + operatorCreationException0.getMessage(), operatorCreationException0);
        }
        catch(Exception exception0) {
            throw new PEMException("exception processing key pair: " + exception0.getMessage(), exception0);
        }
    }
}

