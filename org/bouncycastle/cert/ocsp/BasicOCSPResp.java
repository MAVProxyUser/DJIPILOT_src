package org.bouncycastle.cert.ocsp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.util.Encodable;

public class BasicOCSPResp implements Encodable {
    private ResponseData data;
    private Extensions extensions;
    private BasicOCSPResponse resp;

    public BasicOCSPResp(BasicOCSPResponse basicOCSPResponse0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof BasicOCSPResp) ? this.resp.equals(((BasicOCSPResp)object0).resp) : false;
    }

    public X509CertificateHolder[] getCerts() {
        if(this.resp.getCerts() != null) {
            ASN1Sequence aSN1Sequence0 = this.resp.getCerts();
            if(aSN1Sequence0 != null) {
                X509CertificateHolder[] arr_x509CertificateHolder = new X509CertificateHolder[aSN1Sequence0.size()];
                for(int v = 0; v != arr_x509CertificateHolder.length; ++v) {
                    arr_x509CertificateHolder[v] = new X509CertificateHolder(Certificate.getInstance(aSN1Sequence0.getObjectAt(v)));
                }
                return arr_x509CertificateHolder;
            }
            return OCSPUtils.EMPTY_CERTS;
        }
        return OCSPUtils.EMPTY_CERTS;
    }

    public Set getCriticalExtensionOIDs() {
        return OCSPUtils.getCriticalExtensionOIDs(this.extensions);
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public List getExtensionOIDs() {
    }

    public Set getNonCriticalExtensionOIDs() {
    }

    public Date getProducedAt() {
        return OCSPUtils.extractDate(this.data.getProducedAt());
    }

    public RespID getResponderId() {
        return new RespID(this.data.getResponderID());
    }

    public SingleResp[] getResponses() {
    }

    public byte[] getSignature() {
        return this.resp.getSignature().getOctets();
    }

    public ASN1ObjectIdentifier getSignatureAlgOID() {
        return this.resp.getSignatureAlgorithm().getAlgorithm();
    }

    public AlgorithmIdentifier getSignatureAlgorithmID() {
    }

    public byte[] getTBSResponseData() {
    }

    public int getVersion() {
    }

    public boolean hasExtensions() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws OCSPException {
        try {
            ContentVerifier contentVerifier0 = contentVerifierProvider0.get(this.resp.getSignatureAlgorithm());
            OutputStream outputStream0 = contentVerifier0.getOutputStream();
            outputStream0.write(this.resp.getTbsResponseData().getEncoded("DER"));
            outputStream0.close();
            return contentVerifier0.verify(this.getSignature());
        }
        catch(Exception exception0) {
            throw new OCSPException("exception processing sig: " + exception0, exception0);
        }
    }
}

