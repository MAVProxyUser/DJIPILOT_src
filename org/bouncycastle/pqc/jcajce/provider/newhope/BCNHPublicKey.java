package org.bouncycastle.pqc.jcajce.provider.newhope;

import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.newhope.NHPublicKeyParameters;
import org.bouncycastle.pqc.jcajce.interfaces.NHPublicKey;

public class BCNHPublicKey implements NHPublicKey {
    private final NHPublicKeyParameters params;
    private static final long serialVersionUID;

    public BCNHPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public BCNHPublicKey(NHPublicKeyParameters nHPublicKeyParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public final String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    CipherParameters getKeyParams() {
        return this.params;
    }

    @Override  // org.bouncycastle.pqc.jcajce.interfaces.NHPublicKey
    public byte[] getPublicData() {
        return this.params.getPubData();
    }

    @Override
    public int hashCode() {
    }
}

