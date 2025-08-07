package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERPrintableString;

public class LDSVersionInfo extends ASN1Object {
    private DERPrintableString ldsVersion;
    private DERPrintableString unicodeVersion;

    public LDSVersionInfo(String s, String s1) {
    }

    private LDSVersionInfo(ASN1Sequence aSN1Sequence0) {
    }

    public static LDSVersionInfo getInstance(Object object0) {
    }

    public String getLdsVersion() {
    }

    public String getUnicodeVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

