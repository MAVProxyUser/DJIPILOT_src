package org.bouncycastle.util.encoders;

public class BufferedEncoder {
    protected byte[] buf;
    protected int bufOff;
    protected Translator translator;

    public BufferedEncoder(Translator translator0, int v) {
    }

    public int processByte(byte b, byte[] arr_b, int v) {
        byte[] arr_b1 = this.buf;
        int v1 = this.bufOff;
        this.bufOff = v1 + 1;
        arr_b1[v1] = b;
        if(this.bufOff == arr_b1.length) {
            int v2 = this.translator.encode(arr_b1, 0, arr_b1.length, arr_b, v);
            this.bufOff = 0;
            return v2;
        }
        return 0;
    }

    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }
}

