package org.bouncycastle.cert.ocsp;

import org.bouncycastle.asn1.ocsp.ResponderID;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.DigestCalculator;

public class RespID {
    public static final AlgorithmIdentifier HASH_SHA1;
    ResponderID id;

    static {
    }

    public RespID(ResponderID responderID0) {
    }

    public RespID(X500Name x500Name0) {
    }

    public RespID(SubjectPublicKeyInfo subjectPublicKeyInfo0, DigestCalculator digestCalculator0) throws OCSPException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public ResponderID toASN1Primitive() {
    }
}

