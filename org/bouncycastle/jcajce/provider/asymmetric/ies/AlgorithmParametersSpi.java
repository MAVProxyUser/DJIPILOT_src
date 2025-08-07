package org.bouncycastle.jcajce.provider.asymmetric.ies;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.jce.spec.IESParameterSpec;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    IESParameterSpec currentSpec;

    @Override
    protected byte[] engineGetEncoded() {
        try {
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            if(this.currentSpec.getDerivationV() != null) {
                aSN1EncodableVector0.add(new DERTaggedObject(false, 0, new DEROctetString(this.currentSpec.getDerivationV())));
            }
            if(this.currentSpec.getEncodingV() != null) {
                aSN1EncodableVector0.add(new DERTaggedObject(false, 1, new DEROctetString(this.currentSpec.getEncodingV())));
            }
            aSN1EncodableVector0.add(new ASN1Integer(((long)this.currentSpec.getMacKeySize())));
            if(this.currentSpec.getNonce() != null) {
                ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
                aSN1EncodableVector1.add(new ASN1Integer(((long)this.currentSpec.getCipherKeySize())));
                aSN1EncodableVector1.add(new ASN1Integer(this.currentSpec.getNonce()));
                aSN1EncodableVector0.add(new DERSequence(aSN1EncodableVector1));
            }
            return new DERSequence(aSN1EncodableVector0).getEncoded("DER");
        }
        catch(IOException unused_ex) {
            throw new RuntimeException("Error encoding IESParameters");
        }
    }

    @Override
    protected byte[] engineGetEncoded(String s) {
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
        if(!this.isASN1FormatString(s) && !s.equalsIgnoreCase("X.509")) {
            throw new IOException("Unknown parameter format " + s);
        }
        this.engineInit(arr_b);
    }

    @Override
    protected String engineToString() {
    }

    protected boolean isASN1FormatString(String s) {
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
    }
}

