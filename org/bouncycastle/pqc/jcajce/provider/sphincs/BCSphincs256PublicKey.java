package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.security.PublicKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCSPublicKeyParameters;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;

public class BCSphincs256PublicKey implements PublicKey, SPHINCSKey {
    private final SPHINCSPublicKeyParameters params;
    private static final long serialVersionUID;
    private final ASN1ObjectIdentifier treeDigest;

    public BCSphincs256PublicKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SPHINCSPublicKeyParameters sPHINCSPublicKeyParameters0) {
        this.treeDigest = aSN1ObjectIdentifier0;
        this.params = sPHINCSPublicKeyParameters0;
    }

    public BCSphincs256PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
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
        return "X.509";
    }

    @Override  // org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey
    public byte[] getKeyData() {
    }

    CipherParameters getKeyParams() {
    }

    @Override
    public int hashCode() {
    }
}

