package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CompressedDataParser {
    private AlgorithmIdentifier _compressionAlgorithm;
    private ContentInfoParser _encapContentInfo;
    private ASN1Integer _version;

    public CompressedDataParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
    }

    public AlgorithmIdentifier getCompressionAlgorithmIdentifier() {
    }

    public ContentInfoParser getEncapContentInfo() {
    }

    public ASN1Integer getVersion() {
    }
}

