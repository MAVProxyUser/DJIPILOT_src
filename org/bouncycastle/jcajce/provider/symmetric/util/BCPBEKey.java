package org.bouncycastle.jcajce.provider.symmetric.util;

import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.CipherParameters;

public class BCPBEKey implements PBEKey {
    String algorithm;
    int digest;
    int ivSize;
    int keySize;
    ASN1ObjectIdentifier oid;
    CipherParameters param;
    PBEKeySpec pbeKeySpec;
    boolean tryWrong;
    int type;

    public BCPBEKey(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, int v1, int v2, int v3, PBEKeySpec pBEKeySpec0, CipherParameters cipherParameters0) {
    }

    @Override
    public String getAlgorithm() {
    }

    int getDigest() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
    }

    public int getIvSize() {
    }

    int getKeySize() {
    }

    public ASN1ObjectIdentifier getOID() {
    }

    public CipherParameters getParam() {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
    }

    int getType() {
    }

    public void setTryWrongPKCS12Zero(boolean z) {
    }

    boolean shouldTryWrongPKCS12() {
    }
}

