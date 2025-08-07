package com.bumptech.glide.gifencoder;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.OutputStream;

public class AnimatedGifEncoder {
    private static final String TAG;
    private int bsA;
    private int bsB;
    private static final double bsQ;
    private Integer bsR;
    private int bsS;
    private Bitmap bsT;
    private byte[] bsU;
    private byte[] bsV;
    private int bsW;
    private byte[] bsX;
    private boolean[] bsY;
    private int bsZ;
    private boolean bta;
    private boolean btb;
    private boolean btc;
    private int btd;
    private boolean bte;
    private int delay;
    private int height;
    private OutputStream out;
    private boolean started;
    private int width;

    public boolean Bj() {
    }

    private void Bk() {
    }

    private void Bl() {
    }

    private void Bm() throws IOException {
    }

    private void Bn() throws IOException {
        this.out.write(44);
        this.writeShort(0);
        this.writeShort(0);
        this.writeShort(this.width);
        this.writeShort(this.height);
        if(this.btb) {
            this.out.write(0);
            return;
        }
        this.out.write(this.bsZ | 0x80);
    }

    private void Bo() throws IOException {
    }

    private void Bp() throws IOException {
    }

    private void Bq() throws IOException {
    }

    private void Br() throws IOException {
    }

    public boolean Cccccccc(String s) {
    }

    public void O000000000(float f) {
        if(f != 0.0f) {
            this.delay = Math.round(100.0f / f);
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0) {
    }

    public void dQ(int v) {
    }

    public void dR(int v) {
    }

    public void dS(int v) {
    }

    public void dT(int v) {
        if(v < 1) {
            v = 1;
        }
        this.btd = v;
    }

    private int dU(int v) {
    }

    public void setDelay(int v) {
    }

    public void setSize(int v, int v1) {
    }

    private void writeShort(int v) throws IOException {
    }

    private void writeString(String s) throws IOException {
    }
}

