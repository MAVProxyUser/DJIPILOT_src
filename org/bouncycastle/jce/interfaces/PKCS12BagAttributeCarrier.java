package org.bouncycastle.jce.interfaces;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface PKCS12BagAttributeCarrier {
    ASN1Encodable getBagAttribute(ASN1ObjectIdentifier arg1);

    Enumeration getBagAttributeKeys();

    void setBagAttribute(ASN1ObjectIdentifier arg1, ASN1Encodable arg2);
}

