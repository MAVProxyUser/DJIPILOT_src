package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class Certificate {
    public static final Certificate EMPTY_CHAIN;
    protected org.bouncycastle.asn1.x509.Certificate[] certificateList;

    static {
        Certificate.EMPTY_CHAIN = new Certificate(new org.bouncycastle.asn1.x509.Certificate[0]);
    }

    public Certificate(org.bouncycastle.asn1.x509.Certificate[] arr_certificate) {
    }

    protected org.bouncycastle.asn1.x509.Certificate[] cloneCertificateList() {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public org.bouncycastle.asn1.x509.Certificate getCertificateAt(int v) {
    }

    public org.bouncycastle.asn1.x509.Certificate[] getCertificateList() {
        return this.cloneCertificateList();
    }

    public int getLength() {
    }

    public boolean isEmpty() {
    }

    public static Certificate parse(InputStream inputStream0) throws IOException {
        int v = TlsUtils.readUint24(inputStream0);
        if(v == 0) {
            return Certificate.EMPTY_CHAIN;
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(TlsUtils.readFully(v, inputStream0));
        Vector vector0 = new Vector();
        while(byteArrayInputStream0.available() > 0) {
            vector0.addElement(org.bouncycastle.asn1.x509.Certificate.getInstance(TlsUtils.readDERObject(TlsUtils.readOpaque24(byteArrayInputStream0))));
        }
        org.bouncycastle.asn1.x509.Certificate[] arr_certificate = new org.bouncycastle.asn1.x509.Certificate[vector0.size()];
        for(int v1 = 0; v1 < vector0.size(); ++v1) {
            arr_certificate[v1] = (org.bouncycastle.asn1.x509.Certificate)vector0.elementAt(v1);
        }
        return new Certificate(arr_certificate);
    }
}

