package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.GOST3410PrivateKeySpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeySpec;

public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
        if((class0.isAssignableFrom(GOST3410PublicKeySpec.class)) && ((key0 instanceof GOST3410PublicKey))) {
            GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec0 = ((GOST3410PublicKey)key0).getParameters().getPublicKeyParameters();
            return new GOST3410PublicKeySpec(((GOST3410PublicKey)key0).getY(), gOST3410PublicKeyParameterSetSpec0.getP(), gOST3410PublicKeyParameterSetSpec0.getQ(), gOST3410PublicKeyParameterSetSpec0.getA());
        }
        if((class0.isAssignableFrom(GOST3410PrivateKeySpec.class)) && ((key0 instanceof GOST3410PrivateKey))) {
            GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec1 = ((GOST3410PrivateKey)key0).getParameters().getPublicKeyParameters();
            return new GOST3410PrivateKeySpec(((GOST3410PrivateKey)key0).getX(), gOST3410PublicKeyParameterSetSpec1.getP(), gOST3410PublicKeyParameterSetSpec1.getQ(), gOST3410PublicKeyParameterSetSpec1.getA());
        }
        return super.engineGetKeySpec(key0, class0);
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
        if((key0 instanceof GOST3410PublicKey)) {
            return new BCGOST3410PublicKey(((GOST3410PublicKey)key0));
        }
        if((key0 instanceof GOST3410PrivateKey)) {
            return new BCGOST3410PrivateKey(((GOST3410PrivateKey)key0));
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws IOException {
    }
}

