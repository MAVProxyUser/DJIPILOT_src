package org.bouncycastle.cert.crmf;

public interface EncryptedValuePadder {
    byte[] getPaddedData(byte[] arg1);

    byte[] getUnpaddedData(byte[] arg1);
}

