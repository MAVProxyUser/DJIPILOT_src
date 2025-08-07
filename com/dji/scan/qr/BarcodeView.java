package com.dji.scan.qr;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;

public class BarcodeView extends CameraPreview {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class DecodeMode extends Enum {
        public static final enum DecodeMode hjC;
        public static final enum DecodeMode hjD;
        public static final enum DecodeMode hjE;
        private static final DecodeMode[] hjF;

        static {
            DecodeMode.hjC = new DecodeMode("NONE", 0);
            DecodeMode.hjD = new DecodeMode("SINGLE", 1);
            DecodeMode.hjE = new DecodeMode("CONTINUOUS", 2);
            DecodeMode.hjF = new DecodeMode[]{DecodeMode.hjC, DecodeMode.hjD, DecodeMode.hjE};
        }

        private DecodeMode(String s, int v) {
        }

        public static DecodeMode valueOf(String s) {
        }

        public static DecodeMode[] values() {
            return (DecodeMode[])DecodeMode.hjF.clone();
        }
    }

    private final Handler.Callback hjA;
    private DecodeMode hjv;
    private BarcodeCallback hjw;
    private DecoderThread hjx;
    private DecoderFactory hjy;
    private Handler hjz;

    public BarcodeView(Context context0) {
        super(context0);
        this.hjv = DecodeMode.hjC;
        this.hjw = null;
        this.hjA = new Handler.Callback() {
            final BarcodeView hjB;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        };
        this.initialize();
    }

    public BarcodeView(Context context0, AttributeSet attributeSet0) {
    }

    public BarcodeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    static DecodeMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeView barcodeView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeCallback barcodeCallback0) {
    }

    static BarcodeCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeView barcodeView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeCallback barcodeCallback0) {
    }

    private Decoder cad() {
    }

    public void cae() {
    }

    protected DecoderFactory caf() {
    }

    private void cag() {
        this.cai();
        if(this.hjv != DecodeMode.hjC && (this.cas())) {
            this.hjx = new DecoderThread(this.getCameraInstance(), this.cad(), this.hjz);
            this.hjx.setCropRect(this.getPreviewFramingRect());
            this.hjx.start();
        }
    }

    @Override  // com.dji.scan.qr.CameraPreview
    protected void cah() {
    }

    private void cai() {
        DecoderThread decoderThread0 = this.hjx;
        if(decoderThread0 != null) {
            decoderThread0.stop();
            this.hjx = null;
        }
    }

    public DecoderFactory getDecoderFactory() {
    }

    private void initialize() {
        this.hjy = new DefaultDecoderFactory();
        this.hjz = new Handler(this.hjA);
    }

    @Override  // com.dji.scan.qr.CameraPreview
    public void pause() {
    }

    public void setDecoderFactory(DecoderFactory decoderFactory0) {
        Util.caS();
        this.hjy = decoderFactory0;
        DecoderThread decoderThread0 = this.hjx;
        if(decoderThread0 != null) {
            decoderThread0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cad());
        }
    }
}

