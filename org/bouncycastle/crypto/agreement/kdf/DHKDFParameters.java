package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.DerivationParameters;

public class DHKDFParameters implements DerivationParameters {
    private ASN1ObjectIdentifier algorithm;
    private byte[] extraInfo;
    private int keySize;
    private byte[] z;

    public DHKDFParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, byte[] arr_b) {
    }

    public DHKDFParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, byte[] arr_b, byte[] arr_b1) {
    }

    public ASN1ObjectIdentifier getAlgorithm() {
    }

    public byte[] getExtraInfo() {
    }

    public int getKeySize() {
    }

    public byte[] getZ() {
    }
}

