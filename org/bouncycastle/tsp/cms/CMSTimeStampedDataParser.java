package org.bouncycastle.tsp.cms;

import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.ContentInfoParser;
import org.bouncycastle.asn1.cms.TimeStampedDataParser;
import org.bouncycastle.cms.CMSContentInfoParser;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.tsp.TimeStampToken;

public class CMSTimeStampedDataParser extends CMSContentInfoParser {
    private TimeStampedDataParser timeStampedData;
    private TimeStampDataUtil util;

    public CMSTimeStampedDataParser(InputStream inputStream0) throws CMSException {
    }

    public CMSTimeStampedDataParser(byte[] arr_b) throws CMSException {
    }

    public byte[] calculateNextHash(DigestCalculator digestCalculator0) throws CMSException {
        return this.util.calculateNextHash(digestCalculator0);
    }

    public InputStream getContent() {
        return this.timeStampedData.getContent() == null ? null : this.timeStampedData.getContent().getOctetStream();
    }

    public URI getDataUri() throws URISyntaxException {
        DERIA5String dERIA5String0 = this.timeStampedData.getDataUri();
        return dERIA5String0 == null ? null : new URI(dERIA5String0.getString());
    }

    public String getFileName() {
    }

    public String getMediaType() {
        return this.util.getMediaType();
    }

    public DigestCalculator getMessageImprintDigestCalculator(DigestCalculatorProvider digestCalculatorProvider0) throws OperatorCreationException {
    }

    public AttributeTable getOtherMetaData() {
    }

    public TimeStampToken[] getTimeStampTokens() throws CMSException {
    }

    public void initialiseMessageImprintDigestCalculator(DigestCalculator digestCalculator0) throws CMSException {
        this.util.initialiseMessageImprintDigestCalculator(digestCalculator0);
    }

    private void initialize(ContentInfoParser contentInfoParser0) throws CMSException {
    }

    private void parseTimeStamps() throws CMSException {
    }

    public void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b) throws ImprintDigestInvalidException, CMSException {
        this.parseTimeStamps();
        this.util.validate(digestCalculatorProvider0, arr_b);
    }

    public void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b, TimeStampToken timeStampToken0) throws ImprintDigestInvalidException, CMSException {
    }
}

