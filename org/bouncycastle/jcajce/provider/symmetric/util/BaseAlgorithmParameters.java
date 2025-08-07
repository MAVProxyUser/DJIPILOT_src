package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public abstract class BaseAlgorithmParameters extends AlgorithmParametersSpi {
    @Override
    protected AlgorithmParameterSpec engineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }

    protected boolean isASN1FormatString(String s) {
    }

    protected abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class arg1) throws InvalidParameterSpecException;
}

