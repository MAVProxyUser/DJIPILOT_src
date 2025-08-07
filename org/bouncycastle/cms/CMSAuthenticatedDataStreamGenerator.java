package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.BERSequenceGenerator;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.MacCalculator;

public class CMSAuthenticatedDataStreamGenerator extends CMSAuthenticatedGenerator {
    class CmsAuthenticatedDataOutputStream extends OutputStream {
        private BERSequenceGenerator cGen;
        private ASN1ObjectIdentifier contentType;
        private OutputStream dataStream;
        private DigestCalculator digestCalculator;
        private BERSequenceGenerator eiGen;
        private BERSequenceGenerator envGen;
        private MacCalculator macCalculator;

        public CmsAuthenticatedDataOutputStream(CMSAuthenticatedDataStreamGenerator cMSAuthenticatedDataStreamGenerator0, MacCalculator macCalculator0, DigestCalculator digestCalculator0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, BERSequenceGenerator bERSequenceGenerator0, BERSequenceGenerator bERSequenceGenerator1, BERSequenceGenerator bERSequenceGenerator2) {
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
            this.dataStream.write(v);
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
            this.dataStream.write(arr_b, v, v1);
        }
    }

    private boolean berEncodeRecipientSet;
    private int bufferSize;
    private MacCalculator macCalculator;

    public OutputStream open(OutputStream outputStream0, MacCalculator macCalculator0) throws CMSException {
        return this.open(CMSObjectIdentifiers.data, outputStream0, macCalculator0);
    }

    public OutputStream open(OutputStream outputStream0, MacCalculator macCalculator0, DigestCalculator digestCalculator0) throws CMSException {
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, MacCalculator macCalculator0) throws CMSException {
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, MacCalculator macCalculator0, DigestCalculator digestCalculator0) throws CMSException {
    }

    public void setBEREncodeRecipients(boolean z) {
    }

    public void setBufferSize(int v) {
    }
}

