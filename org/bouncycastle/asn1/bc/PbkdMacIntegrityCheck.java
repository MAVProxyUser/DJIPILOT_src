package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.KeyDerivationFunc;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PbkdMacIntegrityCheck extends ASN1Object {
    private final ASN1OctetString mac;
    private final AlgorithmIdentifier macAlgorithm;
    private final KeyDerivationFunc pbkdAlgorithm;

    private PbkdMacIntegrityCheck(ASN1Sequence aSN1Sequence0) {
        this.macAlgorithm = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
        this.pbkdAlgorithm = KeyDerivationFunc.getInstance(aSN1Sequence0.getObjectAt(1));
        this.mac = ASN1OctetString.getInstance(aSN1Sequence0.getObjectAt(2));
    }

    public PbkdMacIntegrityCheck(AlgorithmIdentifier algorithmIdentifier0, KeyDerivationFunc keyDerivationFunc0, byte[] arr_b) {
    }

    public static PbkdMacIntegrityCheck getInstance(Object object0) {
    }

    public byte[] getMac() {
    }

    public AlgorithmIdentifier getMacAlgorithm() {
    }

    public KeyDerivationFunc getPbkdAlgorithm() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

