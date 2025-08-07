package org.bouncycastle.asn1;

import java.util.Enumeration;

class LazyConstructionEnumeration implements Enumeration {
    private ASN1InputStream aIn;
    private Object nextObj;

    public LazyConstructionEnumeration(byte[] arr_b) {
        this.aIn = new ASN1InputStream(arr_b, true);
        this.nextObj = this.readObject();
    }

    @Override
    public boolean hasMoreElements() {
    }

    @Override
    public Object nextElement() {
    }

    private Object readObject() {
    }
}

