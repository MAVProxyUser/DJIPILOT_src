package org.bouncycastle.jcajce.provider.symmetric.util;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;

public class IvAlgorithmParameters extends BaseAlgorithmParameters {
    private byte[] iv;

    @Override
    protected byte[] engineGetEncoded() throws IOException {
    }

    @Override
    protected byte[] engineGetEncoded(String s) throws IOException {
    }

    @Override
    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
    }

    @Override
    protected void engineInit(byte[] arr_b) throws IOException {
    }

    @Override
    protected void engineInit(byte[] arr_b, String s) throws IOException {
        if(this.isASN1FormatString(s)) {
            try {
                this.engineInit(((ASN1OctetString)ASN1Primitive.fromByteArray(arr_b)).getOctets());
                return;
            }
            catch(Exception exception0) {
                throw new IOException("Exception decoding: " + exception0);
            }
        }
        if(s.equals("RAW")) {
            this.engineInit(arr_b);
            return;
        }
        throw new IOException("Unknown parameters format in IV parameters object");
    }

    @Override
    protected String engineToString() {
        return "IV Parameters";
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }
}

