package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERPrintableString;

public abstract class X509NameEntryConverter {
    protected boolean canBePrintable(String s) {
        return DERPrintableString.isPrintableString(s);
    }

    protected ASN1Primitive convertHexEncoded(String s, int v) throws IOException {
    }

    public abstract ASN1Primitive getConvertedValue(ASN1ObjectIdentifier arg1, String arg2);
}

