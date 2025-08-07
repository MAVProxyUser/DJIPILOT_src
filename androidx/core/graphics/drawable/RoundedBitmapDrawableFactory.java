package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build.VERSION;
import androidx.core.graphics.BitmapCompat;
import java.io.InputStream;

public final class RoundedBitmapDrawableFactory {
    static class DefaultRoundedBitmapDrawable extends RoundedBitmapDrawable {
        DefaultRoundedBitmapDrawable(Resources resources0, Bitmap bitmap0) {
        }

        @Override  // androidx.core.graphics.drawable.RoundedBitmapDrawable
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Rect rect0, Rect rect1) {
        }

        @Override  // androidx.core.graphics.drawable.RoundedBitmapDrawable
        public boolean hasMipMap() {
        }

        @Override  // androidx.core.graphics.drawable.RoundedBitmapDrawable
        public void setMipMap(boolean z) {
            if(this.mBitmap != null) {
                BitmapCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBitmap, z);
                this.invalidateSelf();
            }
        }
    }

    private static final String TAG;

    public static RoundedBitmapDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, Bitmap bitmap0) {
        return Build.VERSION.SDK_INT >= 21 ? new RoundedBitmapDrawable21(resources0, bitmap0) : new DefaultRoundedBitmapDrawable(resources0, bitmap0);
    }

    public static RoundedBitmapDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, InputStream inputStream0) {
    }

    public static RoundedBitmapDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, String s) {
    }
}

