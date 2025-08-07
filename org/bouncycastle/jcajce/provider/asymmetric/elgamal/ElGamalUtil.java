package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPublicKey;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;

public class ElGamalUtil {
    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey0) throws InvalidKeyException {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey0) throws InvalidKeyException {
        if((publicKey0 instanceof ElGamalPublicKey)) {
            return new ElGamalPublicKeyParameters(((ElGamalPublicKey)publicKey0).getY(), new ElGamalParameters(((ElGamalPublicKey)publicKey0).getParameters().getP(), ((ElGamalPublicKey)publicKey0).getParameters().getG()));
        }
        if((publicKey0 instanceof DHPublicKey)) {
            return new ElGamalPublicKeyParameters(((DHPublicKey)publicKey0).getY(), new ElGamalParameters(((DHPublicKey)publicKey0).getParams().getP(), ((DHPublicKey)publicKey0).getParams().getG()));
        }
        throw new InvalidKeyException("can\'t identify public key for El Gamal.");
    }
}

