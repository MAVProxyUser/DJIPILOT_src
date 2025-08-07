package org.bouncycastle.cert.ocsp;

import java.util.List;
import org.bouncycastle.asn1.ocsp.Request;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;

public class OCSPReqBuilder {
    class RequestObject {
        CertificateID certId;
        Extensions extensions;

        public RequestObject(OCSPReqBuilder oCSPReqBuilder0, CertificateID certificateID0, Extensions extensions0) {
        }

        public Request toRequest() throws Exception {
        }
    }

    private List list;
    private Extensions requestExtensions;
    private GeneralName requestorName;

    public OCSPReqBuilder addRequest(CertificateID certificateID0) {
        this.list.add(new RequestObject(this, certificateID0, null));
        return this;
    }

    public OCSPReqBuilder addRequest(CertificateID certificateID0, Extensions extensions0) {
    }

    public OCSPReq build() throws OCSPException {
    }

    public OCSPReq build(ContentSigner contentSigner0, X509CertificateHolder[] arr_x509CertificateHolder) throws OCSPException, IllegalArgumentException {
    }

    private OCSPReq generateRequest(ContentSigner contentSigner0, X509CertificateHolder[] arr_x509CertificateHolder) throws OCSPException {
    }

    public OCSPReqBuilder setRequestExtensions(Extensions extensions0) {
        this.requestExtensions = extensions0;
        return this;
    }

    public OCSPReqBuilder setRequestorName(X500Name x500Name0) {
    }

    public OCSPReqBuilder setRequestorName(GeneralName generalName0) {
        this.requestorName = generalName0;
        return this;
    }
}

