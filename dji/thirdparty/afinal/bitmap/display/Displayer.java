package dji.thirdparty.afinal.bitmap.display;

import android.graphics.Bitmap;
import android.view.View;
import dji.thirdparty.afinal.bitmap.core.BitmapDisplayConfig;

public interface Displayer {
    void loadCompletedisplay(View arg1, Bitmap arg2, BitmapDisplayConfig arg3);

    void loadFailDisplay(View arg1, Bitmap arg2);
}

