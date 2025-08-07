package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.BERSequenceGenerator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OutputEncryptor;

public class CMSEnvelopedDataStreamGenerator extends CMSEnvelopedGenerator {
    class CmsEnvelopedDataOutputStream extends OutputStream {
        private BERSequenceGenerator _cGen;
        private BERSequenceGenerator _eiGen;
        private BERSequenceGenerator _envGen;
        private OutputStream _out;

        public CmsEnvelopedDataOutputStream(CMSEnvelopedDataStreamGenerator cMSEnvelopedDataStreamGenerator0, OutputStream outputStream0, BERSequenceGenerator bERSequenceGenerator0, BERSequenceGenerator bERSequenceGenerator1, BERSequenceGenerator bERSequenceGenerator2) {
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private boolean _berEncodeRecipientSet;
    private int _bufferSize;
    private ASN1Set _unprotectedAttributes;

    private OutputStream doOpen(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, OutputEncryptor outputEncryptor0) throws IOException, CMSException {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        GenericKey genericKey0 = outputEncryptor0.getKey();
        for(Object object0: this.recipientInfoGenerators) {
            aSN1EncodableVector0.add(((RecipientInfoGenerator)object0).generate(genericKey0));
        }
        return this.open(aSN1ObjectIdentifier0, outputStream0, aSN1EncodableVector0, outputEncryptor0);
    }

    private ASN1Integer getVersion() {
    }

    protected OutputStream open(OutputStream outputStream0, ASN1EncodableVector aSN1EncodableVector0, OutputEncryptor outputEncryptor0) throws CMSException {
    }

    public OutputStream open(OutputStream outputStream0, OutputEncryptor outputEncryptor0) throws CMSException, IOException {
    }

    protected OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, ASN1EncodableVector aSN1EncodableVector0, OutputEncryptor outputEncryptor0) throws IOException {
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, OutputEncryptor outputEncryptor0) throws CMSException, IOException {
    }

    public void setBEREncodeRecipients(boolean z) {
    }

    public void setBufferSize(int v) {
    }
}

