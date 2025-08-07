package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface PKMACValuesCalculator {
    byte[] calculateDigest(byte[] arg1) throws CRMFException;

    byte[] calculateMac(byte[] arg1, byte[] arg2) throws CRMFException;

    void setup(AlgorithmIdentifier arg1, AlgorithmIdentifier arg2) throws CRMFException;
}

