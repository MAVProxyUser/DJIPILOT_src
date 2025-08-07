package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1SetParser;
import org.bouncycastle.asn1.ASN1TaggedObjectParser;

public class AuthEnvelopedDataParser {
    private EncryptedContentInfoParser authEncryptedContentInfoParser;
    private ASN1Encodable nextObject;
    private boolean originatorInfoCalled;
    private ASN1SequenceParser seq;
    private ASN1Integer version;

    public AuthEnvelopedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
    }

    public ASN1SetParser getAuthAttrs() throws IOException {
        if(this.nextObject == null) {
            this.nextObject = this.seq.readObject();
        }
        ASN1Encodable aSN1Encodable0 = this.nextObject;
        if((aSN1Encodable0 instanceof ASN1TaggedObjectParser)) {
            this.nextObject = null;
            return (ASN1SetParser)((ASN1TaggedObjectParser)aSN1Encodable0).getObjectParser(17, false);
        }
        if(this.authEncryptedContentInfoParser.getContentType().equals(CMSObjectIdentifiers.data)) {
            return null;
        }
        throw new ASN1ParsingException("authAttrs must be present with non-data content");
    }

    public EncryptedContentInfoParser getAuthEncryptedContentInfo() throws IOException {
    }

    public ASN1OctetString getMac() throws IOException {
        if(this.nextObject == null) {
            this.nextObject = this.seq.readObject();
        }
        ASN1Encodable aSN1Encodable0 = this.nextObject;
        this.nextObject = null;
        return ASN1OctetString.getInstance(aSN1Encodable0.toASN1Primitive());
    }

    public OriginatorInfo getOriginatorInfo() throws IOException {
    }

    public ASN1SetParser getRecipientInfos() throws IOException {
    }

    public ASN1SetParser getUnauthAttrs() throws IOException {
    }

    public ASN1Integer getVersion() {
    }
}

