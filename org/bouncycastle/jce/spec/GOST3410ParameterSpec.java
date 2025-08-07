package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.GOST3410NamedParameters;
import org.bouncycastle.asn1.cryptopro.GOST3410ParamSetParameters;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.jce.interfaces.GOST3410Params;

public class GOST3410ParameterSpec implements AlgorithmParameterSpec, GOST3410Params {
    private String digestParamSetOID;
    private String encryptionParamSetOID;
    private String keyParamSetOID;
    private GOST3410PublicKeyParameterSetSpec keyParameters;

    public GOST3410ParameterSpec(String s) {
    }

    public GOST3410ParameterSpec(String s, String s1) {
        this(s, s1, null);
    }

    public GOST3410ParameterSpec(String s, String s1, String s2) {
        GOST3410ParamSetParameters gOST3410ParamSetParameters0;
        try {
            gOST3410ParamSetParameters0 = GOST3410NamedParameters.getByOID(new ASN1ObjectIdentifier(s));
        }
        catch(IllegalArgumentException unused_ex) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = GOST3410NamedParameters.getOID(s);
            if(aSN1ObjectIdentifier0 == null) {
                gOST3410ParamSetParameters0 = null;
            }
            else {
                s = aSN1ObjectIdentifier0.getId();
                gOST3410ParamSetParameters0 = GOST3410NamedParameters.getByOID(aSN1ObjectIdentifier0);
            }
        }
        if(gOST3410ParamSetParameters0 != null) {
            this.keyParameters = new GOST3410PublicKeyParameterSetSpec(gOST3410ParamSetParameters0.getP(), gOST3410ParamSetParameters0.getQ(), gOST3410ParamSetParameters0.getA());
            this.keyParamSetOID = s;
            this.digestParamSetOID = s1;
            this.encryptionParamSetOID = s2;
            return;
        }
        throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
    }

    public GOST3410ParameterSpec(GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static GOST3410ParameterSpec fromPublicKeyAlg(GOST3410PublicKeyAlgParameters gOST3410PublicKeyAlgParameters0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Params
    public String getDigestParamSetOID() {
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Params
    public String getEncryptionParamSetOID() {
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Params
    public String getPublicKeyParamSetOID() {
        return this.keyParamSetOID;
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Params
    public GOST3410PublicKeyParameterSetSpec getPublicKeyParameters() {
    }

    @Override
    public int hashCode() {
    }
}

