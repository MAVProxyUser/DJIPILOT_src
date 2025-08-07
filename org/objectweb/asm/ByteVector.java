package org.objectweb.asm;

public class ByteVector {
    byte[] a;
    int b;

    public ByteVector() {
    }

    public ByteVector(int v) {
    }

    private void a(int v) {
        int v1 = this.a.length * 2;
        byte[] arr_b = new byte[(v1 <= v + this.b ? v + this.b : v1)];
        System.arraycopy(this.a, 0, arr_b, 0, this.b);
        this.a = arr_b;
    }

    ByteVector a(int v, int v1) {
    }

    ByteVector b(int v, int v1) {
    }

    ByteVector c(String s, int v, int v1) {
    }

    public ByteVector putByte(int v) {
    }

    public ByteVector putByteArray(byte[] arr_b, int v, int v1) {
    }

    public ByteVector putInt(int v) {
    }

    public ByteVector putLong(long v) {
    }

    public ByteVector putShort(int v) {
    }

    public ByteVector putUTF8(String s) {
        int v = s.length();
        if(v <= 0xFFFF) {
            int v1 = this.b;
            if(v1 + 2 + v > this.a.length) {
                this.a(v + 2);
            }
            byte[] arr_b = this.a;
            arr_b[v1] = (byte)(v >>> 8);
            int v2 = v1 + 2;
            arr_b[v1 + 1] = (byte)v;
            int v3 = 0;
            while(v3 < v) {
                int v4 = s.charAt(v3);
                if(v4 >= 1 && v4 <= 0x7F) {
                    arr_b[v2] = (byte)v4;
                    ++v3;
                    ++v2;
                    continue;
                }
                this.b = v2;
                return this.c(s, v3, 0xFFFF);
            }
            this.b = v2;
            return this;
        }
        throw new IllegalArgumentException();
    }
}

