package dji.thirdparty.afinal.bitmap.display;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import dji.thirdparty.afinal.bitmap.core.BitmapDisplayConfig;

public class SimpleDisplayer implements Displayer {
    private void animationDisplay(View view0, Bitmap bitmap0, Animation animation0) {
    }

    private void fadeInDisplay(View view0, Bitmap bitmap0) {
    }

    @Override  // dji.thirdparty.afinal.bitmap.display.Displayer
    public void loadCompletedisplay(View view0, Bitmap bitmap0, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    @Override  // dji.thirdparty.afinal.bitmap.display.Displayer
    public void loadFailDisplay(View view0, Bitmap bitmap0) {
        if((view0 instanceof ImageView)) {
            ((ImageView)view0).setImageBitmap(bitmap0);
            return;
        }
        view0.setBackgroundDrawable(new BitmapDrawable(bitmap0));
    }
}

