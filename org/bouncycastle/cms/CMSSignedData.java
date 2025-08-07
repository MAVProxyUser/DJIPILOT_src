package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.SignedData;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Store;

public class CMSSignedData implements Encodable {
    private static final CMSSignedHelper HELPER;
    ContentInfo contentInfo;
    private Map hashes;
    CMSTypedData signedContent;
    SignedData signedData;
    SignerInformationStore signerInfoStore;

    static {
    }

    public CMSSignedData(InputStream inputStream0) throws CMSException {
    }

    public CMSSignedData(Map map0, ContentInfo contentInfo0) throws CMSException {
    }

    public CMSSignedData(Map map0, byte[] arr_b) throws CMSException {
    }

    public CMSSignedData(ContentInfo contentInfo0) throws CMSException {
    }

    public CMSSignedData(CMSProcessable cMSProcessable0, InputStream inputStream0) throws CMSException {
    }

    public CMSSignedData(CMSProcessable cMSProcessable0, ContentInfo contentInfo0) throws CMSException {

        class org.bouncycastle.cms.CMSSignedData.1 implements CMSTypedData {
            final CMSProcessable val$signedContent;

            org.bouncycastle.cms.CMSSignedData.1(CMSSignedData cMSSignedData0, CMSProcessable cMSProcessable0) {
            }

            @Override  // org.bouncycastle.cms.CMSProcessable
            public Object getContent() {
            }

            @Override  // org.bouncycastle.cms.CMSTypedData
            public ASN1ObjectIdentifier getContentType() {
                return CMSSignedData.this.signedData.getEncapContentInfo().getContentType();
            }

            @Override  // org.bouncycastle.cms.CMSProcessable
            public void write(OutputStream outputStream0) throws IOException, CMSException {
            }
        }

    }

    public CMSSignedData(CMSProcessable cMSProcessable0, byte[] arr_b) throws CMSException {
    }

    private CMSSignedData(CMSSignedData cMSSignedData0) {
    }

    public CMSSignedData(byte[] arr_b) throws CMSException {
    }

    public Store getAttributeCertificates() {
    }

    public Store getCRLs() {
    }

    public Store getCertificates() {
    }

    public Set getDigestAlgorithmIDs() {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public Store getOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public CMSTypedData getSignedContent() {
        return this.signedContent;
    }

    public String getSignedContentTypeOID() {
    }

    private SignedData getSignedData() throws CMSException {
    }

    public SignerInformationStore getSignerInfos() {
    }

    public int getVersion() {
    }

    public boolean isCertificateManagementMessage() {
    }

    public boolean isDetachedSignature() {
    }

    public static CMSSignedData replaceCertificatesAndCRLs(CMSSignedData cMSSignedData0, Store store0, Store store1, Store store2) throws CMSException {
        ASN1Set aSN1Set3;
        ASN1Set aSN1Set1;
        CMSSignedData cMSSignedData1 = new CMSSignedData(cMSSignedData0);
        if(store0 != null || store1 != null) {
            ArrayList arrayList0 = new ArrayList();
            if(store0 != null) {
                arrayList0.addAll(CMSUtils.getCertificatesFromStore(store0));
            }
            if(store1 != null) {
                arrayList0.addAll(CMSUtils.getAttributeCertificatesFromStore(store1));
            }
            ASN1Set aSN1Set0 = CMSUtils.createBerSetFromList(arrayList0);
            aSN1Set1 = aSN1Set0.size() == 0 ? null : aSN1Set0;
        }
        else {
            aSN1Set1 = null;
        }
        if(store2 == null) {
            aSN1Set3 = null;
        }
        else {
            ASN1Set aSN1Set2 = CMSUtils.createBerSetFromList(CMSUtils.getCRLsFromStore(store2));
            aSN1Set3 = aSN1Set2.size() == 0 ? null : aSN1Set2;
        }
        cMSSignedData1.signedData = new SignedData(cMSSignedData0.signedData.getDigestAlgorithms(), cMSSignedData0.signedData.getEncapContentInfo(), aSN1Set1, aSN1Set3, cMSSignedData0.signedData.getSignerInfos());
        cMSSignedData1.contentInfo = new ContentInfo(cMSSignedData1.contentInfo.getContentType(), cMSSignedData1.signedData);
        return cMSSignedData1;
    }

    public static CMSSignedData replaceSigners(CMSSignedData cMSSignedData0, SignerInformationStore signerInformationStore0) {
    }

    public ContentInfo toASN1Structure() {
    }

    private boolean verifyCounterSignature(SignerInformation signerInformation0, SignerInformationVerifierProvider signerInformationVerifierProvider0) throws OperatorCreationException, CMSException {
    }

    public boolean verifySignatures(SignerInformationVerifierProvider signerInformationVerifierProvider0) throws CMSException {
    }

    public boolean verifySignatures(SignerInformationVerifierProvider signerInformationVerifierProvider0, boolean z) throws CMSException {
    }
}

