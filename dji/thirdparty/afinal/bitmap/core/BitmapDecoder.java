package dji.thirdparty.afinal.bitmap.core;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import java.io.FileDescriptor;

public class BitmapDecoder {
    private static int calculateInSampleSize(BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
    }

    public static Bitmap decodeSampledBitmapFromByteArray(byte[] arr_b, int v, int v1, int v2, int v3) {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        bitmapFactory$Options0.inPurgeable = true;
        BitmapFactory.decodeByteArray(arr_b, v, v1, bitmapFactory$Options0);
        bitmapFactory$Options0.inSampleSize = BitmapDecoder.calculateInSampleSize(bitmapFactory$Options0, v2, v3);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(arr_b, v, v1, bitmapFactory$Options0);
    }

    public static Bitmap decodeSampledBitmapFromDescriptor(FileDescriptor fileDescriptor0, int v, int v1) {
    }

    public static Bitmap decodeSampledBitmapFromResource(Resources resources0, int v, int v1, int v2) {
    }
}

