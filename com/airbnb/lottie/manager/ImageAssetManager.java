package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable.Callback;
import android.text.TextUtils;
import android.util.Base64;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class ImageAssetManager {
    private static final Object bgA;
    private String bgB;
    private ImageAssetDelegate bgC;
    private final Map bgD;
    private final Context context;

    static {
    }

    public ImageAssetManager(Drawable.Callback drawable$Callback0, String s, ImageAssetDelegate imageAssetDelegate0, Map map0) {
    }

    public boolean Kkk(Context context0) {
    }

    public Bitmap QQO(String s) {
        InputStream inputStream0;
        LottieImageAsset lottieImageAsset0 = (LottieImageAsset)this.bgD.get(s);
        if(lottieImageAsset0 == null) {
            return null;
        }
        Bitmap bitmap0 = lottieImageAsset0.getBitmap();
        if(bitmap0 != null) {
            return bitmap0;
        }
        ImageAssetDelegate imageAssetDelegate0 = this.bgC;
        if(imageAssetDelegate0 != null) {
            Bitmap bitmap1 = imageAssetDelegate0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieImageAsset0);
            if(bitmap1 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bitmap1);
            }
            return bitmap1;
        }
        String s1 = lottieImageAsset0.getFileName();
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inScaled = true;
        bitmapFactory$Options0.inDensity = 0xA0;
        if(!s1.startsWith("data:") || s1.indexOf("base64,") <= 0) {
            goto label_23;
        }
        try {
            byte[] arr_b = Base64.decode(s1.substring(s1.indexOf(44) + 1), 0);
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0));
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            Logger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("data URL did not have correct base64 format.", illegalArgumentException0);
            return null;
        }
        try {
        label_23:
            if(TextUtils.isEmpty(this.bgB)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            inputStream0 = this.context.getAssets().open(this.bgB + s1);
        }
        catch(IOException iOException0) {
            Logger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Unable to open asset.", iOException0);
            return null;
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapFactory.decodeStream(inputStream0, null, bitmapFactory$Options0), lottieImageAsset0.getWidth(), lottieImageAsset0.getHeight()));
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageAssetDelegate imageAssetDelegate0) {
        this.bgC = imageAssetDelegate0;
    }
}

