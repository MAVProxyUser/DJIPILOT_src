package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1SetParser;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.ASN1TaggedObjectParser;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class AuthenticatedDataParser {
    private ASN1Encodable nextObject;
    private boolean originatorInfoCalled;
    private ASN1SequenceParser seq;
    private ASN1Integer version;

    public AuthenticatedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
        this.seq = aSN1SequenceParser0;
        this.version = ASN1Integer.getInstance(aSN1SequenceParser0.readObject());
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
        return null;
    }

    public AlgorithmIdentifier getDigestAlgorithm() throws IOException {
        if(this.nextObject == null) {
            this.nextObject = this.seq.readObject();
        }
        ASN1Encodable aSN1Encodable0 = this.nextObject;
        if((aSN1Encodable0 instanceof ASN1TaggedObjectParser)) {
            AlgorithmIdentifier algorithmIdentifier0 = AlgorithmIdentifier.getInstance(((ASN1TaggedObject)aSN1Encodable0.toASN1Primitive()), false);
            this.nextObject = null;
            return algorithmIdentifier0;
        }
        return null;
    }

    public ContentInfoParser getEnapsulatedContentInfo() throws IOException {
    }

    public ContentInfoParser getEncapsulatedContentInfo() throws IOException {
    }

    public ASN1OctetString getMac() throws IOException {
        if(this.nextObject == null) {
            this.nextObject = this.seq.readObject();
        }
        ASN1Encodable aSN1Encodable0 = this.nextObject;
        this.nextObject = null;
        return ASN1OctetString.getInstance(aSN1Encodable0.toASN1Primitive());
    }

    public AlgorithmIdentifier getMacAlgorithm() throws IOException {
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

