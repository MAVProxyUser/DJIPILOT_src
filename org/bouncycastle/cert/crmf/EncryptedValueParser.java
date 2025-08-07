package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.crmf.EncryptedValue;
import org.bouncycastle.cert.X509CertificateHolder;

public class EncryptedValueParser {
    private EncryptedValuePadder padder;
    private EncryptedValue value;

    public EncryptedValueParser(EncryptedValue encryptedValue0) {
    }

    public EncryptedValueParser(EncryptedValue encryptedValue0, EncryptedValuePadder encryptedValuePadder0) {
    }

    private byte[] decryptValue(ValueDecryptorGenerator valueDecryptorGenerator0) throws CRMFException {
    }

    public X509CertificateHolder readCertificateHolder(ValueDecryptorGenerator valueDecryptorGenerator0) throws CRMFException {
    }

    public char[] readPassphrase(ValueDecryptorGenerator valueDecryptorGenerator0) throws CRMFException {
    }
}

