package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

public class ASN1InputStream extends FilterInputStream implements BERTags {
    private final boolean lazyEvaluate;
    private final int limit;
    private final byte[][] tmpBuffers;

    public ASN1InputStream(InputStream inputStream0) {
    }

    public ASN1InputStream(InputStream inputStream0, int v) {
    }

    public ASN1InputStream(InputStream inputStream0, int v, boolean z) {
        super(inputStream0);
        this.limit = v;
        this.lazyEvaluate = z;
        this.tmpBuffers = new byte[11][];
    }

    public ASN1InputStream(InputStream inputStream0, boolean z) {
    }

    public ASN1InputStream(byte[] arr_b) {
    }

    public ASN1InputStream(byte[] arr_b, boolean z) {
    }

    ASN1EncodableVector buildDEREncodableVector(DefiniteLengthInputStream definiteLengthInputStream0) throws IOException {
    }

    ASN1EncodableVector buildEncodableVector() throws IOException {
    }

    protected ASN1Primitive buildObject(int v, int v1, int v2) throws IOException {
    }

    static ASN1Primitive createPrimitiveDERObject(int v, DefiniteLengthInputStream definiteLengthInputStream0, byte[][] arr2_b) throws IOException {
    }

    private static char[] getBMPCharBuffer(DefiniteLengthInputStream definiteLengthInputStream0) throws IOException {
    }

    private static byte[] getBuffer(DefiniteLengthInputStream definiteLengthInputStream0, byte[][] arr2_b) throws IOException {
    }

    int getLimit() {
        return this.limit;
    }

    protected void readFully(byte[] arr_b) throws IOException {
        if(Streams.readFully(this, arr_b) == arr_b.length) {
            return;
        }
        throw new EOFException("EOF encountered in middle of object");
    }

    static int readLength(InputStream inputStream0, int v) throws IOException {
    }

    protected int readLength() throws IOException {
        return ASN1InputStream.readLength(this, this.limit);
    }

    public ASN1Primitive readObject() throws IOException {
    }

    static int readTagNumber(InputStream inputStream0, int v) throws IOException {
    }
}

