package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1SetParser;

public class EnvelopedDataParser {
    private ASN1Encodable _nextObject;
    private boolean _originatorInfoCalled;
    private ASN1SequenceParser _seq;
    private ASN1Integer _version;

    public EnvelopedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
    }

    public EncryptedContentInfoParser getEncryptedContentInfo() throws IOException {
    }

    public OriginatorInfo getOriginatorInfo() throws IOException {
    }

    public ASN1SetParser getRecipientInfos() throws IOException {
    }

    public ASN1SetParser getUnprotectedAttrs() throws IOException {
    }

    public ASN1Integer getVersion() {
    }
}

