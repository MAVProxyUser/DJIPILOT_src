package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class SigningCertificateV2 extends ASN1Object {
    ASN1Sequence certs;
    ASN1Sequence policies;

    private SigningCertificateV2(ASN1Sequence aSN1Sequence0) {
    }

    public SigningCertificateV2(ESSCertIDv2 eSSCertIDv20) {
        this.certs = new DERSequence(eSSCertIDv20);
    }

    public SigningCertificateV2(ESSCertIDv2[] arr_eSSCertIDv2) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v = 0; v < arr_eSSCertIDv2.length; ++v) {
            aSN1EncodableVector0.add(arr_eSSCertIDv2[v]);
        }
        this.certs = new DERSequence(aSN1EncodableVector0);
    }

    public SigningCertificateV2(ESSCertIDv2[] arr_eSSCertIDv2, PolicyInformation[] arr_policyInformation) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v1 = 0; v1 < arr_eSSCertIDv2.length; ++v1) {
            aSN1EncodableVector0.add(arr_eSSCertIDv2[v1]);
        }
        this.certs = new DERSequence(aSN1EncodableVector0);
        if(arr_policyInformation != null) {
            ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
            for(int v = 0; v < arr_policyInformation.length; ++v) {
                aSN1EncodableVector1.add(arr_policyInformation[v]);
            }
            this.policies = new DERSequence(aSN1EncodableVector1);
        }
    }

    public ESSCertIDv2[] getCerts() {
    }

    public static SigningCertificateV2 getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof SigningCertificateV2)) {
            return (object0 instanceof ASN1Sequence) ? new SigningCertificateV2(((ASN1Sequence)object0)) : null;
        }
        return (SigningCertificateV2)object0;
    }

    public PolicyInformation[] getPolicies() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.certs);
        ASN1Sequence aSN1Sequence0 = this.policies;
        if(aSN1Sequence0 != null) {
            aSN1EncodableVector0.add(aSN1Sequence0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

