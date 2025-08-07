package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.crmf.EncryptedValue;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.KeyWrapper;
import org.bouncycastle.operator.OutputEncryptor;

public class EncryptedValueBuilder {
    private OutputEncryptor encryptor;
    private EncryptedValuePadder padder;
    private KeyWrapper wrapper;

    public EncryptedValueBuilder(KeyWrapper keyWrapper0, OutputEncryptor outputEncryptor0) {
    }

    public EncryptedValueBuilder(KeyWrapper keyWrapper0, OutputEncryptor outputEncryptor0, EncryptedValuePadder encryptedValuePadder0) {
    }

    public EncryptedValue build(X509CertificateHolder x509CertificateHolder0) throws CRMFException {
    }

    public EncryptedValue build(char[] arr_c) throws CRMFException {
    }

    private EncryptedValue encryptData(byte[] arr_b) throws CRMFException {
    }

    private byte[] padData(byte[] arr_b) {
        return this.padder == null ? arr_b : this.padder.getPaddedData(arr_b);
    }
}

