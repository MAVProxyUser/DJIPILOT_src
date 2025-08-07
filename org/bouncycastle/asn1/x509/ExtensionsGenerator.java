package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class ExtensionsGenerator {
    private Vector extOrdering;
    private Hashtable extensions;

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws IOException {
        this.addExtension(aSN1ObjectIdentifier0, z, aSN1Encodable0.toASN1Primitive().getEncoded("DER"));
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    public void addExtension(Extension extension0) {
    }

    public Extensions generate() {
    }

    public boolean isEmpty() {
    }

    public void reset() {
    }
}

