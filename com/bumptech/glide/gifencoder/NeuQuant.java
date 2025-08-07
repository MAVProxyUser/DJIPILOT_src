package com.bumptech.glide.gifencoder;

class NeuQuant {
    protected static final int btC;
    protected static final int btD;
    protected static final int btE;
    protected static final int btF;
    protected static final int btG;
    protected static final int btH;
    protected static final int btI;
    protected static final int btJ;
    protected static final int btK;
    protected static final int btL;
    protected static final int btM;
    protected static final int btN;
    protected static final int btO;
    protected static final int btP;
    protected static final int btQ;
    protected static final int btR;
    protected static final int btS;
    protected static final int btT;
    protected static final int btU;
    protected static final int btV;
    protected static final int btW;
    protected static final int btX;
    protected static final int btY;
    protected int btZ;
    protected static final int bua;
    protected static final int bub;
    protected static final int buc;
    protected static final int bud;
    protected byte[] bue;
    protected int bug;
    protected int buh;
    protected int[][] bui;
    protected int[] buj;
    protected int[] buk;
    protected int[] bul;
    protected int[] bum;

    public NeuQuant(byte[] arr_b, int v, int v1) {
        this.buj = new int[0x100];
        this.buk = new int[0x100];
        this.bul = new int[0x100];
        this.bum = new int[0x20];
        this.bue = arr_b;
        this.bug = v;
        this.buh = v1;
        this.bui = new int[0x100][];
        for(int v2 = 0; v2 < 0x100; ++v2) {
            int[][] arr2_v = this.bui;
            arr2_v[v2] = new int[4];
            int[] arr_v = arr2_v[v2];
            int v3 = (v2 << 12) / 0x100;
            arr_v[2] = v3;
            arr_v[1] = v3;
            arr_v[0] = v3;
            this.bul[v2] = 0x100;
            this.buk[v2] = 0;
        }
    }

    public byte[] Bt() {
    }

    public void Bu() {
    }

    public void Bv() {
    }

    public byte[] Bw() {
    }

    public void Bx() {
    }

    protected int Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        int v3 = -1;
        int v4 = -1;
        int v5 = 0x7FFFFFFF;
        int v6 = 0x7FFFFFFF;
        for(int v7 = 0; v7 < 0x100; ++v7) {
            int[] arr_v = this.bui[v7];
            int v8 = arr_v[0] - v;
            if(v8 < 0) {
                v8 = -v8;
            }
            int v9 = arr_v[1] - v1;
            if(v9 < 0) {
                v9 = -v9;
            }
            int v10 = arr_v[2] - v2;
            if(v10 < 0) {
                v10 = -v10;
            }
            int v11 = v8 + v9 + v10;
            if(v11 < v5) {
                v3 = v7;
                v5 = v11;
            }
            int v12 = v11 - (this.buk[v7] >> 12);
            if(v12 < v6) {
                v4 = v7;
                v6 = v12;
            }
            int[] arr_v1 = this.bul;
            int v13 = arr_v1[v7] >> 10;
            arr_v1[v7] -= v13;
            this.buk[v7] += v13 << 10;
        }
        this.bul[v3] += 0x40;
        this.buk[v3] -= 0x10000;
        return v4;
    }

    public int Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }
}

