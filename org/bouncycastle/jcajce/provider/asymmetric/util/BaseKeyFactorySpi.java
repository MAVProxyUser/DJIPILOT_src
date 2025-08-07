package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;

public abstract class BaseKeyFactorySpi extends KeyFactorySpi implements AsymmetricKeyInfoConverter {
    @Override
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }
}

