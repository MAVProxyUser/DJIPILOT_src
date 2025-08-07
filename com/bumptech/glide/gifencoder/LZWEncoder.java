package com.bumptech.glide.gifencoder;

import java.io.IOException;
import java.io.OutputStream;

class LZWEncoder {
    static final int BITS;
    private static final int EOF;
    int btA;
    byte[] btB;
    private int btf;
    private int btg;
    private byte[] bth;
    private int bti;
    private int btj;
    static final int btk;
    int btl;
    int btm;
    int btn;
    int bto;
    int[] btp;
    int[] btq;
    int btr;
    int bts;
    boolean btt;
    int btu;
    int btv;
    int btw;
    int btx;
    int bty;
    int[] btz;
    private int remaining;

    LZWEncoder(int v, int v1, byte[] arr_b, int v2) {
    }

    private int Bs() {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0) throws IOException {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0) throws IOException {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OutputStream outputStream0) throws IOException {
        int v1 = this.bty;
        this.btx &= this.btz[v1];
        if(v1 > 0) {
            this.btx |= v << v1;
        }
        else {
            this.btx = v;
        }
        this.bty += this.btl;
        while(this.bty >= 8) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((byte)(this.btx & 0xFF)), outputStream0);
            this.btx >>= 8;
            this.bty -= 8;
        }
        if(this.bts > this.btn || (this.btt)) {
            if(this.btt) {
                this.btl = this.btu;
                this.btn = this.dW(this.btu);
                this.btt = false;
            }
            else {
                ++this.btl;
                int v2 = this.btl;
                this.btn = v2 == this.btm ? this.bto : this.dW(v2);
            }
        }
        if(v == this.btw) {
            while(this.bty > 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((byte)(this.btx & 0xFF)), outputStream0);
                this.btx >>= 8;
                this.bty -= 8;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(outputStream0);
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, OutputStream outputStream0) throws IOException {
        int v = this.btA;
        this.btA = v + 1;
        this.btB[v] = b;
        if(this.btA >= 0xFE) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(outputStream0);
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OutputStream outputStream0) throws IOException {
    }

    void dV(int v) {
    }

    final int dW(int v) {
    }

    void encode(OutputStream outputStream0) throws IOException {
    }
}

