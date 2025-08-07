package org.bouncycastle.asn1.cmc;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CertificationRequest extends ASN1Object {
    class CertificationRequestInfo extends ASN1Object {
        private final ASN1Set attributes;
        private final X500Name subject;
        private final ASN1Sequence subjectPublicKeyInfo;
        private final ASN1Integer version;

        private CertificationRequestInfo(CertificationRequest certificationRequest0, ASN1Sequence aSN1Sequence0) {
        }

        CertificationRequestInfo(ASN1Sequence aSN1Sequence0, org.bouncycastle.asn1.cmc.CertificationRequest.1 certificationRequest$10) {
            this(certificationRequest0, aSN1Sequence0);
        }

        private CertificationRequestInfo(CertificationRequest certificationRequest0, X500Name x500Name0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0, ASN1Set aSN1Set0) {
        }

        CertificationRequestInfo(CertificationRequest certificationRequest0, X500Name x500Name0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0, ASN1Set aSN1Set0, org.bouncycastle.asn1.cmc.CertificationRequest.1 certificationRequest$10) {
        }

        static ASN1Integer access$200(CertificationRequestInfo certificationRequest$CertificationRequestInfo0) {
        }

        static X500Name access$300(CertificationRequestInfo certificationRequest$CertificationRequestInfo0) {
        }

        static ASN1Set access$400(CertificationRequestInfo certificationRequest$CertificationRequestInfo0) {
        }

        static ASN1Sequence access$500(CertificationRequestInfo certificationRequest$CertificationRequestInfo0) {
        }

        private ASN1Set getAttributes() {
            return this.attributes;
        }

        private X500Name getSubject() {
        }

        private ASN1Sequence getSubjectPublicKeyInfo() {
        }

        private ASN1Integer getVersion() {
            return this.version;
        }

        @Override  // org.bouncycastle.asn1.ASN1Object
        public ASN1Primitive toASN1Primitive() {
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            aSN1EncodableVector0.add(this.version);
            aSN1EncodableVector0.add(this.subject);
            aSN1EncodableVector0.add(this.subjectPublicKeyInfo);
            aSN1EncodableVector0.add(new DERTaggedObject(false, 0, this.attributes));
            return new DERSequence(aSN1EncodableVector0);
        }
    }

    private static final ASN1Integer ZERO;
    private final CertificationRequestInfo certificationRequestInfo;
    private final DERBitString signature;
    private final AlgorithmIdentifier signatureAlgorithm;

    static {
        CertificationRequest.ZERO = new ASN1Integer(0L);
    }

    private CertificationRequest(ASN1Sequence aSN1Sequence0) {
    }

    public CertificationRequest(X500Name x500Name0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0, ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier1, DERBitString dERBitString1) {
    }

    static ASN1Integer access$600() {
    }

    public ASN1Set getAttributes() {
    }

    public static CertificationRequest getInstance(Object object0) {
    }

    public DERBitString getSignature() {
        return this.signature;
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public X500Name getSubject() {
    }

    public DERBitString getSubjectPublicKey() {
    }

    public AlgorithmIdentifier getSubjectPublicKeyAlgorithm() {
    }

    public BigInteger getVersion() {
    }

    public ASN1Primitive parsePublicKey() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    class org.bouncycastle.asn1.cmc.CertificationRequest.1 {
    }

}

