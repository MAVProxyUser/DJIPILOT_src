package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.asn1.pkcs.DHParameter;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    DHParameterSpec currentSpec;

    @Override
    protected byte[] engineGetEncoded() {
        DHParameter dHParameter0 = new DHParameter(this.currentSpec.getP(), this.currentSpec.getG(), this.currentSpec.getL());
        try {
            return dHParameter0.getEncoded("DER");
        }
        catch(IOException unused_ex) {
            throw new RuntimeException("Error encoding DHParameters");
        }
    }

    @Override
    protected byte[] engineGetEncoded(String s) {
        return this.isASN1FormatString(s) ? this.engineGetEncoded() : null;
    }

    @Override
    protected AlgorithmParameterSpec engineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        if(class0 != null) {
            return this.localEngineGetParameterSpec(class0);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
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
        return s == null || (s.equals("ASN.1"));
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }
}

