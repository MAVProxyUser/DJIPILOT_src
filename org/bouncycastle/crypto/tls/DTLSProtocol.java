package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Vector;

public abstract class DTLSProtocol {
    protected final SecureRandom secureRandom;

    protected DTLSProtocol(SecureRandom secureRandom0) {
    }

    protected static void applyMaxFragmentLengthExtension(DTLSRecordLayer dTLSRecordLayer0, short v) throws IOException {
    }

    protected static short evaluateMaxFragmentLengthExtension(boolean z, Hashtable hashtable0, Hashtable hashtable1, short v) throws IOException {
    }

    protected static byte[] generateCertificate(Certificate certificate0) throws IOException {
    }

    protected static byte[] generateSupplementalData(Vector vector0) throws IOException {
    }

    protected void processFinished(byte[] arr_b, byte[] arr_b1) throws IOException {
    }

    protected static void validateSelectedCipherSuite(int v, short v1) throws IOException {
        switch(TlsUtils.getEncryptionAlgorithm(v)) {
            case 1: 
            case 2: {
                throw new TlsFatalAlert(v1);
            }
            default: {
                return;
            }
        }
    }
}

