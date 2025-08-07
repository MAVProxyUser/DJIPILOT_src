package org.bouncycastle.cert.ocsp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ocsp.OCSPRequest;
import org.bouncycastle.asn1.ocsp.Request;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentVerifierProvider;

public class OCSPReq {
    private static final X509CertificateHolder[] EMPTY_CERTS;
    private Extensions extensions;
    private OCSPRequest req;

    static {
    }

    private OCSPReq(ASN1InputStream aSN1InputStream0) throws IOException {
    }

    public OCSPReq(OCSPRequest oCSPRequest0) {
        this.req = oCSPRequest0;
        this.extensions = oCSPRequest0.getTbsRequest().getRequestExtensions();
    }

    public OCSPReq(byte[] arr_b) throws IOException {
    }

    public X509CertificateHolder[] getCerts() {
    }

    public Set getCriticalExtensionOIDs() {
    }

    public byte[] getEncoded() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        new ASN1OutputStream(byteArrayOutputStream0).writeObject(this.req);
        return byteArrayOutputStream0.toByteArray();
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public List getExtensionOIDs() {
    }

    public Set getNonCriticalExtensionOIDs() {
    }

    public Req[] getRequestList() {
        ASN1Sequence aSN1Sequence0 = this.req.getTbsRequest().getRequestList();
        Req[] arr_req = new Req[aSN1Sequence0.size()];
        for(int v = 0; v != arr_req.length; ++v) {
            arr_req[v] = new Req(Request.getInstance(aSN1Sequence0.getObjectAt(v)));
        }
        return arr_req;
    }

    public GeneralName getRequestorName() {
    }

    public byte[] getSignature() {
    }

    public ASN1ObjectIdentifier getSignatureAlgOID() {
    }

    public int getVersionNumber() {
    }

    public boolean hasExtensions() {
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws OCSPException {
    }

    public boolean isSigned() {
    }
}

