package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class GifDecoder {
    public interface BitmapProvider {
        void Wwwwwwwwwwwwwwwwwwww(Bitmap arg1);

        Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, Bitmap.Config arg3);
    }

    private static final int MAX_STACK_SIZE;
    public static final int STATUS_OK;
    private static final String TAG;
    private final byte[] block;
    public static final int brW;
    public static final int brX;
    public static final int brY;
    private static final int brZ;
    private static final int bsa;
    private static final int bsb;
    private static final int bsc;
    private static final int bsd;
    private static final int bse;
    private static final Bitmap.Config bsf;
    private int[] bsg;
    private ByteBuffer bsh;
    private GifHeaderParser bsi;
    private short[] bsj;
    private byte[] bsk;
    private byte[] bsl;
    private byte[] bsn;
    private int[] bso;
    private int bsp;
    private GifHeader bsq;
    private BitmapProvider bsr;
    private Bitmap bss;
    private boolean bst;
    private byte[] data;
    private int status;

    static {
        GifDecoder.TAG = GifDecoder.class.getSimpleName();
        GifDecoder.bsf = Bitmap.Config.ARGB_8888;
    }

    public GifDecoder(BitmapProvider gifDecoder$BitmapProvider0) {
    }

    public int AR() {
    }

    public int AS() {
    }

    public void AT() {
    }

    public int AU() {
    }

    public Bitmap AV() {
    }

    private GifHeaderParser AW() {
    }

    private int AX() {
    }

    private Bitmap AY() {
    }

    private static void Wwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifFrame gifFrame0, GifFrame gifFrame1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifFrame gifFrame0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifHeader gifHeader0, byte[] arr_b) {
    }

    public void advance() {
        this.bsp = (this.bsp + 1) % this.bsq.bsF;
    }

    public void clear() {
    }

    public int dO(int v) {
    }

    public byte[] getData() {
    }

    public int getFrameCount() {
    }

    public int getHeight() {
    }

    public int getStatus() {
        return this.status;
    }

    public int getWidth() {
        return this.bsq.width;
    }

    private int read() {
    }

    public int read(byte[] arr_b) {
        this.data = arr_b;
        this.bsq = this.AW().Wwwwwwwwwwwwwwwwww(arr_b).Ba();
        if(arr_b != null) {
            this.bsh = ByteBuffer.wrap(arr_b);
            this.bsh.rewind();
            this.bsh.order(ByteOrder.LITTLE_ENDIAN);
            this.bsn = new byte[this.bsq.width * this.bsq.height];
            this.bso = new int[this.bsq.width * this.bsq.height];
            this.bst = false;
            for(Object object0: this.bsq.bsH) {
                if(((GifFrame)object0).bsA != 3) {
                    continue;
                }
                this.bst = true;
                break;
            }
        }
        return this.status;
    }
}

