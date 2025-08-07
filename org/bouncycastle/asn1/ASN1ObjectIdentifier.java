package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentMap;

public class ASN1ObjectIdentifier extends ASN1Primitive {
    static class OidHandle {
        private final byte[] enc;
        private final int key;

        OidHandle(byte[] arr_b) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    private static final long LONG_LIMIT;
    private byte[] body;
    private final String identifier;
    private static final ConcurrentMap pool;

    static {
    }

    public ASN1ObjectIdentifier(String s) {
        if(s != null) {
            if(ASN1ObjectIdentifier.isValidIdentifier(s)) {
                this.identifier = s;
                return;
            }
            throw new IllegalArgumentException("string " + s + " not an OID");
        }
        throw new IllegalArgumentException("\'identifier\' cannot be null");
    }

    ASN1ObjectIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    ASN1ObjectIdentifier(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
        if(aSN1Primitive0 == this) {
            return true;
        }
        return (aSN1Primitive0 instanceof ASN1ObjectIdentifier) ? this.identifier.equals(((ASN1ObjectIdentifier)aSN1Primitive0).identifier) : false;
    }

    public ASN1ObjectIdentifier branch(String s) {
    }

    private void doOutput(ByteArrayOutputStream byteArrayOutputStream0) {
        OIDTokenizer oIDTokenizer0 = new OIDTokenizer(this.identifier);
        int v = Integer.parseInt(oIDTokenizer0.nextToken()) * 40;
        String s = oIDTokenizer0.nextToken();
        if(s.length() <= 18) {
            this.writeField(byteArrayOutputStream0, ((long)v) + Long.parseLong(s));
        }
        else {
            this.writeField(byteArrayOutputStream0, new BigInteger(s).add(BigInteger.valueOf(v)));
        }
        while(oIDTokenizer0.hasMoreTokens()) {
            String s1 = oIDTokenizer0.nextToken();
            if(s1.length() <= 18) {
                this.writeField(byteArrayOutputStream0, Long.parseLong(s1));
                continue;
            }
            this.writeField(byteArrayOutputStream0, new BigInteger(s1));
        }
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    static ASN1ObjectIdentifier fromOctetString(byte[] arr_b) {
    }

    private byte[] getBody() {
    }

    public String getId() {
    }

    public static ASN1ObjectIdentifier getInstance(Object object0) {
    }

    public static ASN1ObjectIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    public ASN1ObjectIdentifier intern() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    private static boolean isValidBranchID(String s, int v) {
    }

    private static boolean isValidIdentifier(String s) {
    }

    public boolean on(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override
    public String toString() {
    }

    private void writeField(ByteArrayOutputStream byteArrayOutputStream0, long v) {
    }

    private void writeField(ByteArrayOutputStream byteArrayOutputStream0, BigInteger bigInteger0) {
    }
}

