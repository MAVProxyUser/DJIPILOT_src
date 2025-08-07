package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;

public class AlgorithmParametersSpi extends BaseAlgorithmParameters {
    ElGamalParameterSpec currentSpec;

    @Override
    protected byte[] engineGetEncoded() {
        ElGamalParameter elGamalParameter0 = new ElGamalParameter(this.currentSpec.getP(), this.currentSpec.getG());
        try {
            return elGamalParameter0.getEncoded("DER");
        }
        catch(IOException unused_ex) {
            throw new RuntimeException("Error encoding ElGamalParameters");
        }
    }

    @Override
    protected byte[] engineGetEncoded(String s) {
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
        return "ElGamal Parameters";
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
    public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }
}

