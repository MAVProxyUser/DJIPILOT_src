package com.mapbox.mapboxsdk.annotations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.io.InputStream;

public final class IconFactory {
    private static final String ICON_ID_PREFIX;
    private Context context;
    private static IconFactory hYv;
    private Icon hYw;
    private BitmapFactory.Options hYx;
    private int nextId;

    private IconFactory(Context context0) {
        DisplayMetrics displayMetrics1;
        this.nextId = 0;
        this.context = context0;
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        WindowManager windowManager0 = (WindowManager)context0.getSystemService("window");
        if(Build.VERSION.SDK_INT >= 17) {
            displayMetrics1 = new DisplayMetrics();
            windowManager0.getDefaultDisplay().getRealMetrics(displayMetrics1);
        }
        else {
            displayMetrics1 = null;
        }
        windowManager0.getDefaultDisplay().getMetrics(displayMetrics0);
        this.hYx = new BitmapFactory.Options();
        this.hYx.inScaled = true;
        this.hYx.inDensity = 0xA0;
        this.hYx.inTargetDensity = displayMetrics0.densityDpi;
        if(displayMetrics1 != null) {
            this.hYx.inScreenDensity = displayMetrics1.densityDpi;
        }
    }

    public Icon AE(int v) {
    }

    public Icon Kkkkkkk(Bitmap bitmap0) {
    }

    private Icon Wwwwwwwwwwwwwww(InputStream inputStream0) {
    }

    public static Icon Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public Icon cpl() {
    }

    public static IconFactory getInstance(Context context0) {
    }

    public Icon pL(String s) {
    }

    public Icon pM(String s) {
    }

    public Icon pN(String s) {
    }
}

