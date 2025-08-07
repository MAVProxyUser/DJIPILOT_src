package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.BERSequenceGenerator;
import org.bouncycastle.asn1.BERTaggedObject;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CMSSignedDataStreamGenerator extends CMSSignedGenerator {
    class CmsSignedDataOutputStream extends OutputStream {
        private ASN1ObjectIdentifier _contentOID;
        private BERSequenceGenerator _eiGen;
        private OutputStream _out;
        private BERSequenceGenerator _sGen;
        private BERSequenceGenerator _sigGen;

        public CmsSignedDataOutputStream(CMSSignedDataStreamGenerator cMSSignedDataStreamGenerator0, OutputStream outputStream0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, BERSequenceGenerator bERSequenceGenerator0, BERSequenceGenerator bERSequenceGenerator1, BERSequenceGenerator bERSequenceGenerator2) {
        }

        @Override
        public void close() throws IOException {
            this._out.close();
            this._eiGen.close();
            CMSSignedDataStreamGenerator.this.digests.clear();
            if(CMSSignedDataStreamGenerator.this.certs.size() != 0) {
                ASN1Set aSN1Set0 = CMSUtils.createBerSetFromList(CMSSignedDataStreamGenerator.this.certs);
                this._sigGen.getRawOutputStream().write(new BERTaggedObject(false, 0, aSN1Set0).getEncoded());
            }
            if(CMSSignedDataStreamGenerator.this.crls.size() != 0) {
                ASN1Set aSN1Set1 = CMSUtils.createBerSetFromList(CMSSignedDataStreamGenerator.this.crls);
                this._sigGen.getRawOutputStream().write(new BERTaggedObject(false, 1, aSN1Set1).getEncoded());
            }
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            for(Object object0: CMSSignedDataStreamGenerator.this.signerGens) {
                SignerInfoGenerator signerInfoGenerator0 = (SignerInfoGenerator)object0;
                try {
                    aSN1EncodableVector0.add(signerInfoGenerator0.generate(this._contentOID));
                    byte[] arr_b = signerInfoGenerator0.getCalculatedDigest();
                    CMSSignedDataStreamGenerator.this.digests.put(signerInfoGenerator0.getDigestAlgorithm().getAlgorithm().getId(), arr_b);
                }
                catch(CMSException cMSException0) {
                    throw new CMSStreamException("exception generating signers: " + cMSException0.getMessage(), cMSException0);
                }
            }
            for(Object object1: CMSSignedDataStreamGenerator.this._signers) {
                aSN1EncodableVector0.add(((SignerInformation)object1).toASN1Structure());
            }
            this._sigGen.getRawOutputStream().write(new DERSet(aSN1EncodableVector0).getEncoded());
            this._sigGen.close();
            this._sGen.close();
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
            this._out.write(arr_b, v, v1);
        }
    }

    private int _bufferSize;

    private ASN1Integer calculateVersion(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private boolean checkForVersion3(List list0, List list1) {
    }

    public OutputStream open(OutputStream outputStream0) throws IOException {
        return this.open(outputStream0, false);
    }

    public OutputStream open(OutputStream outputStream0, boolean z) throws IOException {
    }

    public OutputStream open(OutputStream outputStream0, boolean z, OutputStream outputStream1) throws IOException {
        return this.open(CMSObjectIdentifiers.data, outputStream0, z, outputStream1);
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, boolean z) throws IOException {
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, boolean z, OutputStream outputStream1) throws IOException {
        BERSequenceGenerator bERSequenceGenerator0 = new BERSequenceGenerator(outputStream0);
        bERSequenceGenerator0.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bERSequenceGenerator1 = new BERSequenceGenerator(bERSequenceGenerator0.getRawOutputStream(), 0, true);
        bERSequenceGenerator1.addObject(this.calculateVersion(aSN1ObjectIdentifier0));
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(Object object0: this._signers) {
            AlgorithmIdentifier algorithmIdentifier0 = ((SignerInformation)object0).getDigestAlgorithmID();
            aSN1EncodableVector0.add(CMSSignedHelper.INSTANCE.fixAlgID(algorithmIdentifier0));
        }
        for(Object object1: this.signerGens) {
            aSN1EncodableVector0.add(((SignerInfoGenerator)object1).getDigestAlgorithm());
        }
        bERSequenceGenerator1.getRawOutputStream().write(new DERSet(aSN1EncodableVector0).getEncoded());
        BERSequenceGenerator bERSequenceGenerator2 = new BERSequenceGenerator(bERSequenceGenerator1.getRawOutputStream());
        bERSequenceGenerator2.addObject(aSN1ObjectIdentifier0);
        OutputStream outputStream2 = CMSUtils.getSafeTeeOutputStream(outputStream1, (z ? CMSUtils.createBEROctetOutputStream(bERSequenceGenerator2.getRawOutputStream(), 0, true, this._bufferSize) : null));
        return new CmsSignedDataOutputStream(this, CMSUtils.attachSignersToOutputStream(this.signerGens, outputStream2), aSN1ObjectIdentifier0, bERSequenceGenerator0, bERSequenceGenerator1, bERSequenceGenerator2);
    }

    public void setBufferSize(int v) {
    }
}

