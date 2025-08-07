package org.bouncycastle.tsp;

import java.io.IOException;
import java.util.Date;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.ess.ESSCertID;
import org.bouncycastle.asn1.ess.ESSCertIDv2;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.IssuerSerial;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSSignedData;
import org.bouncycastle.cms.SignerId;
import org.bouncycastle.cms.SignerInformation;
import org.bouncycastle.cms.SignerInformationVerifier;
import org.bouncycastle.util.Store;

public class TimeStampToken {
    class CertID {
        private ESSCertID certID;
        private ESSCertIDv2 certIDv2;

        CertID(TimeStampToken timeStampToken0, ESSCertID eSSCertID0) {
        }

        CertID(TimeStampToken timeStampToken0, ESSCertIDv2 eSSCertIDv20) {
        }

        public byte[] getCertHash() {
        }

        public AlgorithmIdentifier getHashAlgorithm() {
        }

        public String getHashAlgorithmName() {
            if(this.certID != null) {
                return "SHA-1";
            }
            return NISTObjectIdentifiers.id_sha256.equals(this.certIDv2.getHashAlgorithm().getAlgorithm()) ? "SHA-256" : this.certIDv2.getHashAlgorithm().getAlgorithm().getId();
        }

        public IssuerSerial getIssuerSerial() {
            return this.certID == null ? this.certIDv2.getIssuerSerial() : this.certID.getIssuerSerial();
        }
    }

    CertID certID;
    Date genTime;
    CMSSignedData tsToken;
    SignerInformation tsaSignerInfo;
    TimeStampTokenInfo tstInfo;

    public TimeStampToken(ContentInfo contentInfo0) throws TSPException, IOException {
    }

    public TimeStampToken(CMSSignedData cMSSignedData0) throws TSPException, IOException {
    }

    public Store getAttributeCertificates() {
    }

    public Store getCRLs() {
        return this.tsToken.getCRLs();
    }

    public Store getCertificates() {
        return this.tsToken.getCertificates();
    }

    public byte[] getEncoded() throws IOException {
    }

    public SignerId getSID() {
    }

    public AttributeTable getSignedAttributes() {
    }

    private static CMSSignedData getSignedData(ContentInfo contentInfo0) throws TSPException {
    }

    public TimeStampTokenInfo getTimeStampInfo() {
    }

    public AttributeTable getUnsignedAttributes() {
    }

    public boolean isSignatureValid(SignerInformationVerifier signerInformationVerifier0) throws TSPException {
        try {
            return this.tsaSignerInfo.verify(signerInformationVerifier0);
        }
        catch(CMSException cMSException0) {
            throw cMSException0.getUnderlyingException() == null ? new TSPException("CMS exception: " + cMSException0, cMSException0) : new TSPException(cMSException0.getMessage(), cMSException0.getUnderlyingException());
        }
    }

    public CMSSignedData toCMSSignedData() {
    }

    public void validate(SignerInformationVerifier signerInformationVerifier0) throws TSPException, TSPValidationException {
    }
}

