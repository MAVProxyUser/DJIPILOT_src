package com.dji.scan.qr;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.dji.pubmodule.R.id;
import com.dji.pubmodule.R.layout;

public class CaptureActivity extends Activity {
    private CaptureManager hkh;
    private DecoratedBarcodeView hki;

    protected DecoratedBarcodeView cax() {
        this.setContentView(layout.zxing_capture);
        return (DecoratedBarcodeView)this.findViewById(id.zxing_barcode_scanner);
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle0) {
    }
}

