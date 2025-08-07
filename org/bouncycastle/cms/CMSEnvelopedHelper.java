package org.bouncycastle.cms;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.RecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculator;

class CMSEnvelopedHelper {
    static class CMSAuthenticatedSecureReadable implements CMSSecureReadable {
        private AlgorithmIdentifier algorithm;
        private CMSReadable readable;

        CMSAuthenticatedSecureReadable(AlgorithmIdentifier algorithmIdentifier0, CMSReadable cMSReadable0) {
        }

        @Override  // org.bouncycastle.cms.CMSSecureReadable
        public InputStream getInputStream() throws IOException, CMSException {
            return this.readable.getInputStream();
        }
    }

    static class CMSDigestAuthenticatedSecureReadable implements CMSSecureReadable {
        private DigestCalculator digestCalculator;
        private CMSReadable readable;

        public CMSDigestAuthenticatedSecureReadable(DigestCalculator digestCalculator0, CMSReadable cMSReadable0) {
        }

        static DigestCalculator access$000(CMSDigestAuthenticatedSecureReadable cMSEnvelopedHelper$CMSDigestAuthenticatedSecureReadable0) {
            return cMSEnvelopedHelper$CMSDigestAuthenticatedSecureReadable0.digestCalculator;
        }

        public byte[] getDigest() {
        }

        @Override  // org.bouncycastle.cms.CMSSecureReadable
        public InputStream getInputStream() throws IOException, CMSException {
            return new FilterInputStream(this.readable.getInputStream()) {
                {
                    CMSDigestAuthenticatedSecureReadable.this = cMSEnvelopedHelper$CMSDigestAuthenticatedSecureReadable0;
                    super(inputStream0);
                }

                @Override
                public int read() throws IOException {
                }

                @Override
                public int read(byte[] arr_b, int v, int v1) throws IOException {
                }
            };
        }
    }

    static class CMSEnvelopedSecureReadable implements CMSSecureReadable {
        private AlgorithmIdentifier algorithm;
        private CMSReadable readable;

        CMSEnvelopedSecureReadable(AlgorithmIdentifier algorithmIdentifier0, CMSReadable cMSReadable0) {
        }

        @Override  // org.bouncycastle.cms.CMSSecureReadable
        public InputStream getInputStream() throws IOException, CMSException {
        }
    }

    static RecipientInformationStore buildRecipientInformationStore(ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0) {
    }

    static RecipientInformationStore buildRecipientInformationStore(ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }

    private static void readRecipientInfo(List list0, RecipientInfo recipientInfo0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }
}

