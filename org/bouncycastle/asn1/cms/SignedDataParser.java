package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1SetParser;

public class SignedDataParser {
    private boolean _certsCalled;
    private boolean _crlsCalled;
    private Object _nextObject;
    private ASN1SequenceParser _seq;
    private ASN1Integer _version;

    private SignedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
        this._seq = aSN1SequenceParser0;
        this._version = (ASN1Integer)aSN1SequenceParser0.readObject();
    }

    public ASN1SetParser getCertificates() throws IOException {
    }

    public ASN1SetParser getCrls() throws IOException {
    }

    public ASN1SetParser getDigestAlgorithms() throws IOException {
    }

    public ContentInfoParser getEncapContentInfo() throws IOException {
    }

    public static SignedDataParser getInstance(Object object0) throws IOException {
    }

    public ASN1SetParser getSignerInfos() throws IOException {
    }

    public ASN1Integer getVersion() {
    }
}

