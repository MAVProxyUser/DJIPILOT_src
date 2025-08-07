package com.amap.api.maps.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.amap.api.mapcore.util.dz.a;
import com.amap.api.mapcore.util.eq;
import java.io.InputStream;

public final class BitmapDescriptorFactory {
    public static final float HUE_AZURE;
    public static final float HUE_BLUE;
    public static final float HUE_CYAN;
    public static final float HUE_GREEN;
    public static final float HUE_MAGENTA;
    public static final float HUE_ORANGE;
    public static final float HUE_RED;
    public static final float HUE_ROSE;
    public static final float HUE_VIOLET;
    public static final float HUE_YELLOW;
    private static final String ICON_ID_PREFIX;
    private static int nextId;

    static {
    }

    public static BitmapDescriptor defaultMarker() {
        try {
            return BitmapDescriptorFactory.fromAsset((a.b.name() + ".png"));
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
    }

    public static BitmapDescriptor defaultMarker(float f) {
    }

    public static BitmapDescriptor fromAsset(String s) {
        try {
            Context context0 = BitmapDescriptorFactory.getContext();
            if(context0 != null) {
                return BitmapDescriptorFactory.fromBitmap(eq.a(context0, s));
            }
            InputStream inputStream0 = BitmapDescriptorFactory.class.getResourceAsStream("/assets/" + s);
            Bitmap bitmap0 = BitmapFactory.decodeStream(inputStream0);
            inputStream0.close();
            return BitmapDescriptorFactory.fromBitmap(bitmap0);
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
    }

    public static BitmapDescriptor fromBitmap(Bitmap bitmap0) {
    }

    public static BitmapDescriptor fromFile(String s) {
    }

    public static BitmapDescriptor fromPath(String s) {
        try {
            return BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeFile(s));
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
    }

    public static BitmapDescriptor fromResource(int v) {
        try {
            Context context0 = BitmapDescriptorFactory.getContext();
            if(context0 != null) {
                return BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeStream(context0.getResources().openRawResource(v)));
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
        return null;
    }

    public static BitmapDescriptor fromView(View view0) {
    }

    public static Context getContext() {
    }
}

