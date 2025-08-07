package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.x509.DSAParameter;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    DSAParameterSpec currentSpec;

    @Override
    protected byte[] engineGetEncoded() {
        DSAParameter dSAParameter0 = new DSAParameter(this.currentSpec.getP(), this.currentSpec.getQ(), this.currentSpec.getG());
        try {
            return dSAParameter0.getEncoded("DER");
        }
        catch(IOException unused_ex) {
            throw new RuntimeException("Error encoding DSAParameters");
        }
    }

    @Override
    protected byte[] engineGetEncoded(String s) {
        return this.isASN1FormatString(s) ? this.engineGetEncoded() : null;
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

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        if(class0 != DSAParameterSpec.class && class0 != AlgorithmParameterSpec.class) {
            throw new InvalidParameterSpecException("unknown parameter spec passed to DSA parameters object.");
        }
        return this.currentSpec;
    }
}

