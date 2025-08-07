package com.bumptech.glide.gifdecoder;

import android.util.Log;
import java.nio.ByteBuffer;

public class GifHeaderParser {
    public static final String TAG;
    private final byte[] block;
    private int blockSize;
    static final int bsN;
    static final int bsO;
    private static final int bsP;
    private ByteBuffer bsh;
    private GifHeader bsq;

    private int AX() {
        int v1;
        this.blockSize = this.read();
        int v = 0;
        if(this.blockSize > 0) {
            try {
                while(true) {
                label_3:
                    if(v >= this.blockSize) {
                        return v;
                    }
                    v1 = this.blockSize - v;
                    this.bsh.get(this.block, v, v1);
                    break;
                }
            }
            catch(Exception exception0) {
                if(Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + v + " count: " + v1 + " blockSize: " + this.blockSize, exception0);
                }
                this.bsq.status = 1;
                return v;
            }
            v += v1;
            goto label_3;
        }
        return v;
    }

    public GifHeader Ba() {
        if(this.bsh != null) {
            if(this.Bi()) {
                return this.bsq;
            }
            this.readHeader();
            if(!this.Bi()) {
                this.Bb();
                if(this.bsq.bsF < 0) {
                    this.bsq.status = 1;
                }
            }
            return this.bsq;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    private void Bb() {
    }

    private void Bc() {
    }

    private void Bd() {
    }

    private void Be() {
    }

    private void Bf() {
        GifHeader gifHeader0 = this.bsq;
        gifHeader0.width = this.Bh();
        GifHeader gifHeader1 = this.bsq;
        gifHeader1.height = this.Bh();
        int v = this.read();
        this.bsq.bsI = (v & 0x80) != 0;
        GifHeader gifHeader2 = this.bsq;
        gifHeader2.bsJ = 2 << (v & 7);
        gifHeader2.bsK = this.read();
        GifHeader gifHeader3 = this.bsq;
        gifHeader3.bsL = this.read();
    }

    private void Bg() {
    }

    private int Bh() {
    }

    private boolean Bi() {
    }

    public GifHeaderParser Wwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public void clear() {
    }

    private int[] dP(int v) {
    }

    private int read() {
        try {
            return this.bsh.get() & 0xFF;
        }
        catch(Exception unused_ex) {
            this.bsq.status = 1;
            return 0;
        }
    }

    private void readHeader() {
        String s = "";
        for(int v = 0; v < 6; ++v) {
            s = s + ((char)this.read());
        }
        if(!s.startsWith("GIF")) {
            this.bsq.status = 1;
            return;
        }
        this.Bf();
        if((this.bsq.bsI) && !this.Bi()) {
            GifHeader gifHeader0 = this.bsq;
            gifHeader0.bsE = this.dP(gifHeader0.bsJ);
            this.bsq.bgColor = this.bsq.bsE[this.bsq.bsK];
        }
    }

    private void reset() {
    }

    private void sc() {
    }
}

