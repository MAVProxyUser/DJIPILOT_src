package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCSPrivateKeyParameters;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import org.bouncycastle.util.Arrays;

public class BCSphincs256PrivateKey implements PrivateKey, SPHINCSKey {
    private final SPHINCSPrivateKeyParameters params;
    private static final long serialVersionUID;
    private final ASN1ObjectIdentifier treeDigest;

    public BCSphincs256PrivateKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SPHINCSPrivateKeyParameters sPHINCSPrivateKeyParameters0) {
    }

    public BCSphincs256PrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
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

    @Override  // org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey
    public byte[] getKeyData() {
    }

    CipherParameters getKeyParams() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.params.getKeyData()) * 37;
        return this.treeDigest.hashCode() + v;
    }
}

