package org.bouncycastle.cert.ocsp;

import java.io.OutputStream;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.ocsp.CertStatus;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.ocsp.SingleResponse;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.DigestCalculator;

public class BasicOCSPRespBuilder {
    class ResponseObject {
        CertificateID certId;
        CertStatus certStatus;
        Extensions extensions;
        ASN1GeneralizedTime nextUpdate;
        ASN1GeneralizedTime thisUpdate;

        public ResponseObject(BasicOCSPRespBuilder basicOCSPRespBuilder0, CertificateID certificateID0, CertificateStatus certificateStatus0, Date date0, Date date1, Extensions extensions0) {
        }

        public SingleResponse toResponse() throws Exception {
        }
    }

    private List list;
    private RespID responderID;
    private Extensions responseExtensions;

    public BasicOCSPRespBuilder(SubjectPublicKeyInfo subjectPublicKeyInfo0, DigestCalculator digestCalculator0) throws OCSPException {
    }

    public BasicOCSPRespBuilder(RespID respID0) {
    }

    public BasicOCSPRespBuilder addResponse(CertificateID certificateID0, CertificateStatus certificateStatus0) {
    }

    public BasicOCSPRespBuilder addResponse(CertificateID certificateID0, CertificateStatus certificateStatus0, Date date0, Date date1) {
    }

    public BasicOCSPRespBuilder addResponse(CertificateID certificateID0, CertificateStatus certificateStatus0, Date date0, Date date1, Extensions extensions0) {
    }

    public BasicOCSPRespBuilder addResponse(CertificateID certificateID0, CertificateStatus certificateStatus0, Date date0, Extensions extensions0) {
    }

    public BasicOCSPRespBuilder addResponse(CertificateID certificateID0, CertificateStatus certificateStatus0, Extensions extensions0) {
        this.addResponse(certificateID0, certificateStatus0, new Date(), null, extensions0);
        return this;
    }

    public BasicOCSPResp build(ContentSigner contentSigner0, X509CertificateHolder[] arr_x509CertificateHolder, Date date0) throws OCSPException {
        DERBitString dERBitString0;
        Iterator iterator0 = this.list.iterator();
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        while(iterator0.hasNext()) {
            try {
                Object object0 = iterator0.next();
                aSN1EncodableVector0.add(((ResponseObject)object0).toResponse());
            }
            catch(Exception exception0) {
                throw new OCSPException("exception creating Request", exception0);
            }
        }
        ResponseData responseData0 = new ResponseData(this.responderID.toASN1Primitive(), new ASN1GeneralizedTime(date0), new DERSequence(aSN1EncodableVector0), this.responseExtensions);
        try {
            OutputStream outputStream0 = contentSigner0.getOutputStream();
            outputStream0.write(responseData0.getEncoded("DER"));
            outputStream0.close();
            dERBitString0 = new DERBitString(contentSigner0.getSignature());
        }
        catch(Exception exception1) {
            throw new OCSPException("exception processing TBSRequest: " + exception1.getMessage(), exception1);
        }
        AlgorithmIdentifier algorithmIdentifier0 = contentSigner0.getAlgorithmIdentifier();
        if(arr_x509CertificateHolder != null && arr_x509CertificateHolder.length > 0) {
            ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
            for(int v = 0; v != arr_x509CertificateHolder.length; ++v) {
                aSN1EncodableVector1.add(arr_x509CertificateHolder[v].toASN1Structure());
            }
            return new BasicOCSPResp(new BasicOCSPResponse(responseData0, algorithmIdentifier0, dERBitString0, new DERSequence(aSN1EncodableVector1)));
        }
        return new BasicOCSPResp(new BasicOCSPResponse(responseData0, algorithmIdentifier0, dERBitString0, null));
    }

    public BasicOCSPRespBuilder setResponseExtensions(Extensions extensions0) {
    }
}

