package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.asn1.McEliecePublicKey;
import org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePublicKeyParameters;

public class McElieceKeyFactorySpi extends KeyFactorySpi {
    public static final String OID;

    @Override
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
        SubjectPublicKeyInfo subjectPublicKeyInfo0;
        if((keySpec0 instanceof X509EncodedKeySpec)) {
            byte[] arr_b = ((X509EncodedKeySpec)keySpec0).getEncoded();
            try {
                subjectPublicKeyInfo0 = SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(arr_b));
            }
            catch(IOException iOException0) {
                throw new InvalidKeySpecException(iOException0.toString());
            }
            try {
                if(PQCObjectIdentifiers.mcEliece.equals(subjectPublicKeyInfo0.getAlgorithm().getAlgorithm())) {
                    McEliecePublicKey mcEliecePublicKey0 = McEliecePublicKey.getInstance(subjectPublicKeyInfo0.parsePublicKey());
                    return new BCMcEliecePublicKey(new McEliecePublicKeyParameters(mcEliecePublicKey0.getN(), mcEliecePublicKey0.getT(), mcEliecePublicKey0.getG()));
                }
                throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
            }
            catch(IOException iOException1) {
                throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + iOException1.getMessage());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec0.getClass() + ".");
    }

    @Override
    protected KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
    }

    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws InvalidKeySpecException {
    }

    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws InvalidKeySpecException {
        try {
            McEliecePublicKey mcEliecePublicKey0 = McEliecePublicKey.getInstance(subjectPublicKeyInfo0.parsePublicKey());
            return new BCMcEliecePublicKey(new McEliecePublicKeyParameters(mcEliecePublicKey0.getN(), mcEliecePublicKey0.getT(), mcEliecePublicKey0.getG()));
        }
        catch(IOException unused_ex) {
            throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec");
        }
    }

    private static Digest getDigest(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public KeySpec getKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }

    public Key translateKey(Key key0) throws InvalidKeyException {
        if(!(key0 instanceof BCMcEliecePrivateKey) && !(key0 instanceof BCMcEliecePublicKey)) {
            throw new InvalidKeyException("Unsupported key type.");
        }
        return key0;
    }
}

