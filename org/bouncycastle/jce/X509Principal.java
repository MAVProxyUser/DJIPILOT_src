package org.bouncycastle.jce;

import java.io.IOException;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.X509Name;

public class X509Principal extends X509Name implements Principal {
    public X509Principal(String s) {
    }

    public X509Principal(Hashtable hashtable0) {
    }

    public X509Principal(Vector vector0, Hashtable hashtable0) {
    }

    public X509Principal(Vector vector0, Vector vector1) {
        super(vector0, vector1);
    }

    public X509Principal(X500Name x500Name0) {
    }

    public X509Principal(X509Name x509Name0) {
    }

    public X509Principal(boolean z, String s) {
    }

    public X509Principal(boolean z, Hashtable hashtable0, String s) {
        super(z, hashtable0, s);
    }

    public X509Principal(byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public byte[] getEncoded() {
    }

    @Override
    public String getName() {
    }

    private static ASN1Sequence readSequence(ASN1InputStream aSN1InputStream0) throws IOException {
    }
}

