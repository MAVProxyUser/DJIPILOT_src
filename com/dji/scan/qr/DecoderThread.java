package com.dji.scan.qr;

import android.graphics.Rect;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.dji.scan.qr.camera.CameraInstance;
import com.dji.scan.qr.camera.PreviewCallback;
import com.google.zxing.LuminanceSource;

public class DecoderThread {
    private final Object LOCK;
    private static final String TAG;
    private boolean bks;
    private final Handler.Callback callback;
    private Handler handler;
    private CameraInstance hjG;
    private Handler hjz;
    private Decoder hkA;
    private Rect hkB;
    private final PreviewCallback hkC;
    private HandlerThread thread;

    static {
    }

    public DecoderThread(CameraInstance cameraInstance0, Decoder decoder0, Handler handler0) {
        this.bks = false;
        this.LOCK = new Object();
        this.callback = new Handler.Callback() {
            final DecoderThread hkD;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        };
        this.hkC = new PreviewCallback() {
            final DecoderThread hkD;

            @Override  // com.dji.scan.qr.camera.PreviewCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
            }

            @Override  // com.dji.scan.qr.camera.PreviewCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SourceData sourceData0) {
            }
        };
        Util.caS();
        this.hjG = cameraInstance0;
        this.hkA = decoder0;
        this.hjz = handler0;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoderThread decoderThread0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoderThread decoderThread0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoderThread decoderThread0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SourceData sourceData0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoderThread decoderThread0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoderThread decoderThread0, SourceData sourceData0) {
    }

    protected LuminanceSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SourceData sourceData0) {
        return this.hkB == null ? null : sourceData0.caR();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Decoder decoder0) {
    }

    public Decoder caH() {
    }

    private void caI() {
    }

    public Rect getCropRect() {
    }

    public void setCropRect(Rect rect0) {
        this.hkB = rect0;
    }

    public void start() {
    }

    public void stop() {
        Util.caS();
        Object object0 = this.LOCK;
        synchronized(object0) {
            this.bks = false;
            this.handler.removeCallbacksAndMessages(null);
            this.thread.quit();
            return;
        }
    }
}

