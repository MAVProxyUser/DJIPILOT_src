package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetStringParser;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.DERIA5String;

public class TimeStampedDataParser {
    private ASN1OctetStringParser content;
    private DERIA5String dataUri;
    private MetaData metaData;
    private ASN1SequenceParser parser;
    private Evidence temporalEvidence;
    private ASN1Integer version;

    private TimeStampedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
        this.parser = aSN1SequenceParser0;
        this.version = ASN1Integer.getInstance(aSN1SequenceParser0.readObject());
        ASN1Encodable aSN1Encodable0 = aSN1SequenceParser0.readObject();
        if((aSN1Encodable0 instanceof DERIA5String)) {
            this.dataUri = DERIA5String.getInstance(aSN1Encodable0);
            aSN1Encodable0 = aSN1SequenceParser0.readObject();
        }
        if(((aSN1Encodable0 instanceof MetaData)) || ((aSN1Encodable0 instanceof ASN1SequenceParser))) {
            this.metaData = MetaData.getInstance(aSN1Encodable0.toASN1Primitive());
            aSN1Encodable0 = aSN1SequenceParser0.readObject();
        }
        if((aSN1Encodable0 instanceof ASN1OctetStringParser)) {
            this.content = (ASN1OctetStringParser)aSN1Encodable0;
        }
    }

    public ASN1OctetStringParser getContent() {
    }

    public DERIA5String getDataUri() {
    }

    public static TimeStampedDataParser getInstance(Object object0) throws IOException {
    }

    public MetaData getMetaData() {
    }

    public Evidence getTemporalEvidence() throws IOException {
        if(this.temporalEvidence == null) {
            this.temporalEvidence = Evidence.getInstance(this.parser.readObject().toASN1Primitive());
        }
        return this.temporalEvidence;
    }
}

