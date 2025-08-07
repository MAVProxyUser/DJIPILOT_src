package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.Streams;

public abstract class ASN1BitString extends ASN1Primitive implements ASN1String {
    protected final byte[] data;
    protected final int padBits;
    private static final char[] table;

    static {
    }

    public ASN1BitString(byte[] arr_b, int v) {
        if(arr_b != null) {
            if(arr_b.length == 0 && v != 0) {
                throw new IllegalArgumentException("zero length data with non-zero pad bits");
            }
            if(v <= 7 && v >= 0) {
                this.data = Arrays.clone(arr_b);
                this.padBits = v;
                return;
            }
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        throw new NullPointerException("data cannot be null");
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    protected boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    protected static byte[] derForm(byte[] arr_b, int v) {
        byte[] arr_b1 = Arrays.clone(arr_b);
        if(v > 0) {
            arr_b1[arr_b.length - 1] = (byte)(0xFF << v & arr_b1[arr_b.length - 1]);
        }
        return arr_b1;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    static ASN1BitString fromInputStream(int v, InputStream inputStream0) throws IOException {
        if(v >= 1) {
            int v1 = inputStream0.read();
            byte[] arr_b = new byte[v - 1];
            if(arr_b.length != 0) {
                if(Streams.readFully(inputStream0, arr_b) == arr_b.length) {
                    return v1 <= 0 || v1 >= 8 || arr_b[arr_b.length - 1] == ((byte)(arr_b[arr_b.length - 1] & 0xFF << v1)) ? new DERBitString(arr_b, v1) : new DLBitString(arr_b, v1);
                }
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            return new DERBitString(arr_b, v1);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    protected static byte[] getBytes(int v) {
        if(v == 0) {
            return new byte[0];
        }
        int v2 = 4;
        for(int v3 = 3; v3 >= 1 && (0xFF << v3 * 8 & v) == 0; --v3) {
            --v2;
        }
        byte[] arr_b = new byte[v2];
        for(int v1 = 0; v1 < v2; ++v1) {
            arr_b[v1] = (byte)(v >> v1 * 8 & 0xFF);
        }
        return arr_b;
    }

    public byte[] getBytes() {
    }

    public ASN1Primitive getLoadedObject() {
    }

    public byte[] getOctets() {
        if(this.padBits == 0) {
            return Arrays.clone(this.data);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    protected static int getPadBits(int v) {
    }

    public int getPadBits() {
    }

    @Override  // org.bouncycastle.asn1.ASN1String
    public String getString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    public int intValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDERObject() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDLObject() {
    }

    @Override
    public String toString() {
    }
}

