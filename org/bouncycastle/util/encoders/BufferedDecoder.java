package org.bouncycastle.util.encoders;

public class BufferedDecoder {
    protected byte[] buf;
    protected int bufOff;
    protected Translator translator;

    public BufferedDecoder(Translator translator0, int v) {
    }

    public int processByte(byte b, byte[] arr_b, int v) {
    }

    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
        if(v1 >= 0) {
            byte[] arr_b2 = this.buf;
            int v3 = this.bufOff;
            int v4 = arr_b2.length - v3;
            int v5 = 0;
            if(v1 > v4) {
                System.arraycopy(arr_b, v, arr_b2, v3, v4);
                int v6 = this.translator.decode(this.buf, 0, this.buf.length, arr_b1, v2);
                this.bufOff = 0;
                int v7 = v1 - v4;
                int v8 = v + v4;
                int v9 = v7 - v7 % this.buf.length;
                v5 = v6 + this.translator.decode(arr_b, v8, v9, arr_b1, v2 + v6);
                v1 = v7 - v9;
                v = v8 + v9;
            }
            if(v1 != 0) {
                System.arraycopy(arr_b, v, this.buf, this.bufOff, v1);
                this.bufOff += v1;
            }
            return v5;
        }
        throw new IllegalArgumentException("Can\'t have a negative input length!");
    }
}

