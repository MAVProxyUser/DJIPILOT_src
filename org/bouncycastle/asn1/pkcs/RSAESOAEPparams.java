package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class RSAESOAEPparams extends ASN1Object {
    public static final AlgorithmIdentifier DEFAULT_HASH_ALGORITHM;
    public static final AlgorithmIdentifier DEFAULT_MASK_GEN_FUNCTION;
    public static final AlgorithmIdentifier DEFAULT_P_SOURCE_ALGORITHM;
    private AlgorithmIdentifier hashAlgorithm;
    private AlgorithmIdentifier maskGenAlgorithm;
    private AlgorithmIdentifier pSourceAlgorithm;

    static {
    }

    public RSAESOAEPparams() {
    }

    public RSAESOAEPparams(ASN1Sequence aSN1Sequence0) {
        this.hashAlgorithm = RSAESOAEPparams.DEFAULT_HASH_ALGORITHM;
        this.maskGenAlgorithm = RSAESOAEPparams.DEFAULT_MASK_GEN_FUNCTION;
        this.pSourceAlgorithm = RSAESOAEPparams.DEFAULT_P_SOURCE_ALGORITHM;
        for(int v = 0; v != aSN1Sequence0.size(); ++v) {
            ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(v);
            int v1 = aSN1TaggedObject0.getTagNo();
            switch(v1) {
                case 0: {
                    this.hashAlgorithm = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, true);
                    break;
                }
                case 1: {
                    this.maskGenAlgorithm = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, true);
                    break;
                }
                default: {
                    if(v1 == 2) {
                        this.pSourceAlgorithm = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, true);
                        break;
                    }
                    throw new IllegalArgumentException("unknown tag");
                }
            }
        }
    }

    public RSAESOAEPparams(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, AlgorithmIdentifier algorithmIdentifier2) {
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public static RSAESOAEPparams getInstance(Object object0) {
    }

    public AlgorithmIdentifier getMaskGenAlgorithm() {
    }

    public AlgorithmIdentifier getPSourceAlgorithm() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

