package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.newhope.NHPrivateKeyParameters;
import org.bouncycastle.pqc.jcajce.interfaces.NHPrivateKey;

public class BCNHPrivateKey implements NHPrivateKey {
    private final NHPrivateKeyParameters params;
    private static final long serialVersionUID;

    public BCNHPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        this.params = new NHPrivateKeyParameters(BCNHPrivateKey.convert(ASN1OctetString.getInstance(privateKeyInfo0.parsePrivateKey()).getOctets()));
    }

    public BCNHPrivateKey(NHPrivateKeyParameters nHPrivateKeyParameters0) {
    }

    private static short[] convert(byte[] arr_b) {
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

    @Override  // org.bouncycastle.pqc.jcajce.interfaces.NHPrivateKey
    public short[] getSecretData() {
    }

    @Override
    public int hashCode() {
    }
}

