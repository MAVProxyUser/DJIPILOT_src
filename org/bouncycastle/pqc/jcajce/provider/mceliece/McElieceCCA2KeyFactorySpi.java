package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.pqc.asn1.McElieceCCA2PublicKey;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2PublicKeyParameters;

public class McElieceCCA2KeyFactorySpi extends KeyFactorySpi {
    public static final String OID;

    @Override
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
        return null;
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
    }

    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws InvalidKeySpecException {
    }

    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws InvalidKeySpecException {
        try {
            McElieceCCA2PublicKey mcElieceCCA2PublicKey0 = McElieceCCA2PublicKey.getInstance(subjectPublicKeyInfo0.parsePublicKey());
            return new BCMcElieceCCA2PublicKey(new McElieceCCA2PublicKeyParameters(mcElieceCCA2PublicKey0.getN(), mcElieceCCA2PublicKey0.getT(), mcElieceCCA2PublicKey0.getG(), Utils.getDigest(mcElieceCCA2PublicKey0.getDigest()).getAlgorithmName()));
        }
        catch(IOException unused_ex) {
            throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec");
        }
    }

    public KeySpec getKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }

    public Key translateKey(Key key0) throws InvalidKeyException {
    }
}

