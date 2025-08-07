package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {
    private int zabp;

    public GoogleApiActivity() {
        this.zabp = 0;
    }

    @Override  // android.app.Activity
    protected void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle0) {
    }

    public static PendingIntent zaa(Context context0, PendingIntent pendingIntent0, int v) {
    }

    public static Intent zaa(Context context0, PendingIntent pendingIntent0, int v, boolean z) {
    }
}

