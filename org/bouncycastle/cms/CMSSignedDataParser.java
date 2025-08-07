package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Generator;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetStringParser;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1SetParser;
import org.bouncycastle.asn1.cms.ContentInfoParser;
import org.bouncycastle.asn1.cms.SignedDataParser;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Store;

public class CMSSignedDataParser extends CMSContentInfoParser {
    private static final CMSSignedHelper HELPER;
    private ASN1Set _certSet;
    private ASN1Set _crlSet;
    private boolean _isCertCrlParsed;
    private CMSTypedStream _signedContent;
    private ASN1ObjectIdentifier _signedContentType;
    private SignedDataParser _signedData;
    private SignerInformationStore _signerInfoStore;
    private Set digestAlgorithms;
    private Map digests;

    static {
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider0, InputStream inputStream0) throws CMSException {
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider0, CMSTypedStream cMSTypedStream0, InputStream inputStream0) throws CMSException {
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider0, CMSTypedStream cMSTypedStream0, byte[] arr_b) throws CMSException {
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b) throws CMSException {
    }

    private static ASN1Set getASN1Set(ASN1SetParser aSN1SetParser0) {
    }

    public Store getAttributeCertificates() throws CMSException {
    }

    public Store getCRLs() throws CMSException {
        this.populateCertCrlSets();
        return CMSSignedDataParser.HELPER.getCRLs(this._crlSet);
    }

    public Store getCertificates() throws CMSException {
    }

    public Set getDigestAlgorithmIDs() {
    }

    public Store getOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    public CMSTypedStream getSignedContent() {
    }

    public String getSignedContentTypeOID() {
    }

    public SignerInformationStore getSignerInfos() throws CMSException {
    }

    public int getVersion() {
    }

    private static void pipeEncapsulatedOctetString(ContentInfoParser contentInfoParser0, OutputStream outputStream0) throws IOException {
    }

    private static void pipeOctetString(ASN1OctetStringParser aSN1OctetStringParser0, OutputStream outputStream0) throws IOException {
    }

    private void populateCertCrlSets() throws CMSException {
    }

    public static OutputStream replaceCertificatesAndCRLs(InputStream inputStream0, Store store0, Store store1, Store store2, OutputStream outputStream0) throws CMSException, IOException {
    }

    public static OutputStream replaceSigners(InputStream inputStream0, SignerInformationStore signerInformationStore0, OutputStream outputStream0) throws CMSException, IOException {
    }

    private static void writeSetToGeneratorTagged(ASN1Generator aSN1Generator0, ASN1SetParser aSN1SetParser0, int v) throws IOException {
    }
}

