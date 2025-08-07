package com.amap.api.mapcore.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import java.io.FileDescriptor;

public class es extends et {
    protected int a;
    protected int b;

    public es(Context context0, int v, int v1) {
    }

    public static int a(BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
    }

    private Bitmap a(int v) {
    }

    public static Bitmap a(Resources resources0, int v, int v1, int v2, eu eu0) {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources0, v, bitmapFactory$Options0);
        bitmapFactory$Options0.inSampleSize = es.a(bitmapFactory$Options0, v1, v2);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources0, v, bitmapFactory$Options0);
    }

    public static Bitmap a(FileDescriptor fileDescriptor0, int v, int v1, eu eu0) {
    }

    @Override  // com.amap.api.mapcore.util.et
    protected Bitmap a(Object object0) {
        return this.a(Integer.parseInt(String.valueOf(object0)));
    }

    public void a(int v, int v1) {
        this.a = v;
        this.b = v1;
    }
}

