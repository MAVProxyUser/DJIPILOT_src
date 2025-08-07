package org.bouncycastle.tsp.cms;

import java.io.IOException;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.TimeStampAndCRL;
import org.bouncycastle.asn1.cms.TimeStampedData;
import org.bouncycastle.asn1.cms.TimeStampedDataParser;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.tsp.TimeStampToken;

class TimeStampDataUtil {
    private final MetaDataUtil metaDataUtil;
    private final TimeStampAndCRL[] timeStamps;

    TimeStampDataUtil(TimeStampedData timeStampedData0) {
    }

    TimeStampDataUtil(TimeStampedDataParser timeStampedDataParser0) throws IOException {
    }

    byte[] calculateNextHash(DigestCalculator digestCalculator0) throws CMSException {
    }

    private void compareDigest(TimeStampToken timeStampToken0, byte[] arr_b) throws ImprintDigestInvalidException {
    }

    String getFileName() {
    }

    String getMediaType() {
    }

    DigestCalculator getMessageImprintDigestCalculator(DigestCalculatorProvider digestCalculatorProvider0) throws OperatorCreationException {
    }

    AttributeTable getOtherMetaData() {
        return new AttributeTable(this.metaDataUtil.getOtherMetaData());
    }

    TimeStampToken getTimeStampToken(TimeStampAndCRL timeStampAndCRL0) throws CMSException {
    }

    TimeStampToken[] getTimeStampTokens() throws CMSException {
    }

    TimeStampAndCRL[] getTimeStamps() {
    }

    void initialiseMessageImprintDigestCalculator(DigestCalculator digestCalculator0) throws CMSException {
    }

    void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b) throws ImprintDigestInvalidException, CMSException {
    }

    void validate(DigestCalculatorProvider digestCalculatorProvider0, byte[] arr_b, TimeStampToken timeStampToken0) throws ImprintDigestInvalidException, CMSException {
    }
}

