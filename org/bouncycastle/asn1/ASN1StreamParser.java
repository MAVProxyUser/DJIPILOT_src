package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

public class ASN1StreamParser {
    private final InputStream _in;
    private final int _limit;
    private final byte[][] tmpBuffers;

    public ASN1StreamParser(InputStream inputStream0) {
        this(inputStream0, StreamUtil.findLimit(inputStream0));
    }

    public ASN1StreamParser(InputStream inputStream0, int v) {
    }

    public ASN1StreamParser(byte[] arr_b) {
    }

    ASN1Encodable readImplicit(boolean z, int v) throws IOException {
    }

    ASN1Encodable readIndef(int v) throws IOException {
    }

    public ASN1Encodable readObject() throws IOException {
    }

    ASN1Primitive readTaggedObject(boolean z, int v) throws IOException {
    }

    ASN1EncodableVector readVector() throws IOException {
    }

    private void set00Check(boolean z) {
    }
}

