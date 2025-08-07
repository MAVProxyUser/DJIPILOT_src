package net.tsz.afinal.bitmap.core;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import java.io.FileDescriptor;

public class BitmapDecoder {
    private static int calculateInSampleSize(BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
    }

    public static Bitmap decodeSampledBitmapFromByteArray(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static Bitmap decodeSampledBitmapFromDescriptor(FileDescriptor fileDescriptor0, int v, int v1) {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        bitmapFactory$Options0.inPurgeable = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor0, null, bitmapFactory$Options0);
        bitmapFactory$Options0.inSampleSize = BitmapDecoder.calculateInSampleSize(bitmapFactory$Options0, v, v1);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        try {
            return BitmapFactory.decodeFileDescriptor(fileDescriptor0, null, bitmapFactory$Options0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            outOfMemoryError0.printStackTrace();
            return null;
        }
    }

    public static Bitmap decodeSampledBitmapFromResource(Resources resources0, int v, int v1, int v2) {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        bitmapFactory$Options0.inPurgeable = true;
        BitmapFactory.decodeResource(resources0, v, bitmapFactory$Options0);
        bitmapFactory$Options0.inSampleSize = BitmapDecoder.calculateInSampleSize(bitmapFactory$Options0, v1, v2);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        try {
            return BitmapFactory.decodeResource(resources0, v, bitmapFactory$Options0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            outOfMemoryError0.printStackTrace();
            return null;
        }
    }
}

