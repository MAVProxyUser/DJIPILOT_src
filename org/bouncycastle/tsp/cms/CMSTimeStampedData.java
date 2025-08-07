package org.bouncycastle.tsp.cms;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.TimeStampedData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.tsp.TimeStampToken;

public class CMSTimeStampedData {
    private ContentInfo contentInfo;
    private TimeStampedData timeStampedData;
    private TimeStampDataUtil util;

    public CMSTimeStampedData(InputStream inputStream0) throws IOException {
    }

    public CMSTimeStampedData(ContentInfo contentInfo0) {
    }

    public CMSTimeStampedData(byte[] arr_b) throws IOException {
    }

    public CMSTimeStampedData addTimeStamp(TimeStampToken timeStampToken0) throws CMSException {
    }

    public byte[] calculateNextHash(DigestCalculator digestCalculator0) throws CMSException {
    }

    public byte[] getContent() {
    }

    public URI getDataUri() throws URISyntaxException {
        DERIA5String dERIA5String0 = this.timeStampedData.getDataUri();
        return dERIA5String0 == null ? null : new URI(dERIA5String0.getString());
    }

    public byte[] getEncoded() throws IOException {
    }

    public String getFileName() {
    }

    public String getMediaType() {
    }

    public DigestCalculator getMessageImprintDigestCalculator(DigestCalculatorProvider digestCalculatorProvider0) throws OperatorCreationException {
        return this.util.getMessageImprintDigestCalculator(digestCalculatorProvider0);
    }

    public AttributeTable getOtherMetaData() {
    }

    public TimeStampToken[] getTimeStampTokens() throws CMSException {
    }

    public void initialiseMessageImprintDigestCalculator(DigestCalculator digestCalculator0) throws CMSException {
    }

    private void initialize(ContentInfo contentInfo0) {
    }

    public void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b) throws ImprintDigestInvalidException, CMSException {
        this.util.validate(digestCalculatorProvider0, arr_b);
    }

    public void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b, TimeStampToken timeStampToken0) throws ImprintDigestInvalidException, CMSException {
    }
}

