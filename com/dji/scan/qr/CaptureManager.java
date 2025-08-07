package com.dji.scan.qr;

import android.app.Activity;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.dji.scan.zxing.BeepManager;
import com.dji.scan.zxing.InactivityTimer;
import java.util.List;

public class CaptureManager {
    private static final String TAG;
    private Handler handler;
    private BarcodeCallback hjw;
    private static int hkj;
    private Activity hkk;
    private DecoratedBarcodeView hkl;
    private int hkm;
    private static final String hkn;
    private boolean hko;
    private boolean hkp;
    private InactivityTimer hkq;
    private BeepManager hkr;
    private boolean hks;
    private final StateListener hkt;
    private boolean hku;

    static {
        CaptureManager.TAG = CaptureManager.class.getSimpleName();
        CaptureManager.hkj = 0xFA;
    }

    public CaptureManager(Activity activity0, DecoratedBarcodeView decoratedBarcodeView0) {

        class com.dji.scan.qr.CaptureManager.3 implements Runnable {
            final CaptureManager hkv;

            com.dji.scan.qr.CaptureManager.3(CaptureManager captureManager0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureManager captureManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureManager captureManager0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureManager captureManager0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeResult barcodeResult0) {
    }

    static BeepManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureManager captureManager0) {
        return captureManager0.hkr;
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeResult barcodeResult0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeResult barcodeResult0, String s) {
    }

    static DecoratedBarcodeView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureManager captureManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, Bundle bundle0) {

        class com.dji.scan.qr.CaptureManager.4 implements Runnable {
            final CaptureManager hkv;

            com.dji.scan.qr.CaptureManager.4() {
                CaptureManager.this = captureManager0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static String access$400() {
    }

    private void caA() {
    }

    protected void caB() {
        if(this.hkl.getBarcodeView().cat()) {
            this.finish();
        }
        else {
            this.hks = true;
        }
        this.hkl.pause();
        this.hkq.cancel();
    }

    protected void caC() {
        Intent intent0 = new Intent("com.google.zxing.client.android.SCAN");
        intent0.putExtra("TIMEOUT", true);
        this.hkk.setResult(0, intent0);
        this.caB();
    }

    protected void caD() {

        class com.dji.scan.qr.CaptureManager.5 implements DialogInterface.OnClickListener {
            final CaptureManager hkv;

            com.dji.scan.qr.CaptureManager.5(CaptureManager captureManager0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.scan.qr.CaptureManager.6 implements DialogInterface.OnCancelListener {
            final CaptureManager hkv;

            com.dji.scan.qr.CaptureManager.6(CaptureManager captureManager0) {
            }

            @Override  // android.content.DialogInterface$OnCancelListener
            public void onCancel(DialogInterface dialogInterface0) {
                CaptureManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hkv);
            }
        }

    }

    public static int caE() {
    }

    protected void cay() {
    }

    public void caz() {
    }

    private void finish() {
        this.hkk.finish();
    }

    public void onDestroy() {
        this.hkp = true;
        this.hkq.cancel();
        this.handler.removeCallbacksAndMessages(null);
    }

    public void onPause() {
    }

    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public static void zc(int v) {
    }

    class com.dji.scan.qr.CaptureManager.1 implements BarcodeCallback {
        final CaptureManager hkv;

        com.dji.scan.qr.CaptureManager.1(CaptureManager captureManager0) {
        }

        @Override  // com.dji.scan.qr.BarcodeCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeResult barcodeResult0) {

            class com.dji.scan.qr.CaptureManager.1.1 implements Runnable {
                final BarcodeResult hkw;
                final com.dji.scan.qr.CaptureManager.1 hkx;

                com.dji.scan.qr.CaptureManager.1.1(com.dji.scan.qr.CaptureManager.1 captureManager$10, BarcodeResult barcodeResult0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // com.dji.scan.qr.BarcodeCallback
        public void dC(List list0) {
        }
    }


    class com.dji.scan.qr.CaptureManager.2 implements StateListener {
        final CaptureManager hkv;

        com.dji.scan.qr.CaptureManager.2(CaptureManager captureManager0) {
        }

        @Override  // com.dji.scan.qr.CameraPreview$StateListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
            this.hkv.caD();
        }

        @Override  // com.dji.scan.qr.CameraPreview$StateListener
        public void cah() {
        }

        @Override  // com.dji.scan.qr.CameraPreview$StateListener
        public void cau() {
        }

        @Override  // com.dji.scan.qr.CameraPreview$StateListener
        public void cav() {
        }

        @Override  // com.dji.scan.qr.CameraPreview$StateListener
        public void caw() {
        }
    }

}

