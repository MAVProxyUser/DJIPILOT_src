package org.bouncycastle.pkcs;

import java.io.IOException;
import java.util.ArrayList;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.pkcs.Attribute;
import org.bouncycastle.asn1.pkcs.CertificationRequest;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.ContentVerifierProvider;

public class PKCS10CertificationRequest {
    private static Attribute[] EMPTY_ARRAY;
    private CertificationRequest certificationRequest;

    static {
    }

    public PKCS10CertificationRequest(CertificationRequest certificationRequest0) {
        this.certificationRequest = certificationRequest0;
    }

    public PKCS10CertificationRequest(byte[] arr_b) throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof PKCS10CertificationRequest) ? this.toASN1Structure().equals(((PKCS10CertificationRequest)object0).toASN1Structure()) : false;
    }

    public Attribute[] getAttributes() {
    }

    public Attribute[] getAttributes(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        ASN1Set aSN1Set0 = this.certificationRequest.getCertificationRequestInfo().getAttributes();
        if(aSN1Set0 == null) {
            return PKCS10CertificationRequest.EMPTY_ARRAY;
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v != aSN1Set0.size(); ++v) {
            Attribute attribute0 = Attribute.getInstance(aSN1Set0.getObjectAt(v));
            if(attribute0.getAttrType().equals(aSN1ObjectIdentifier0)) {
                arrayList0.add(attribute0);
            }
        }
        return arrayList0.size() == 0 ? PKCS10CertificationRequest.EMPTY_ARRAY : ((Attribute[])arrayList0.toArray(new Attribute[arrayList0.size()]));
    }

    public byte[] getEncoded() throws IOException {
    }

    public byte[] getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws PKCSException {
    }

    private static CertificationRequest parseBytes(byte[] arr_b) throws IOException {
    }

    public CertificationRequest toASN1Structure() {
        return this.certificationRequest;
    }
}

