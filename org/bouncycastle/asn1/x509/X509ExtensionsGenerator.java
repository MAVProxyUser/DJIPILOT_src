package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class X509ExtensionsGenerator {
    private Vector extOrdering;
    private Hashtable extensions;

    public X509ExtensionsGenerator() {
        this.extensions = new Hashtable();
        this.extOrdering = new Vector();
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) {
        try {
            this.addExtension(aSN1ObjectIdentifier0, z, aSN1Encodable0.toASN1Primitive().getEncoded("DER"));
            return;
        }
        catch(IOException iOException0) {
            throw new IllegalArgumentException("error encoding value: " + iOException0);
        }
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    public X509Extensions generate() {
    }

    public boolean isEmpty() {
    }

    public void reset() {
    }
}

