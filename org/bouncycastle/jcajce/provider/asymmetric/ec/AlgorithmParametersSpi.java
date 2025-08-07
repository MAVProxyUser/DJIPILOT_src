package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    private String curveName;
    private ECParameterSpec ecParameterSpec;

    @Override
    protected byte[] engineGetEncoded() throws IOException {
    }

    @Override
    protected byte[] engineGetEncoded(String s) throws IOException {
    }

    @Override
    protected AlgorithmParameterSpec engineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }

    @Override
    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
    }

    @Override
    protected void engineInit(byte[] arr_b) throws IOException {
    }

    @Override
    protected void engineInit(byte[] arr_b, String s) throws IOException {
    }

    @Override
    protected String engineToString() {
    }

    protected boolean isASN1FormatString(String s) {
    }
}

