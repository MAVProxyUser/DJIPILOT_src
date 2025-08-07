package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.widget.ImageView;

public class ImageViewCompat {
    public static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
        if(Build.VERSION.SDK_INT >= 21) {
            return imageView0.getImageTintMode();
        }
        return (imageView0 instanceof TintableImageSourceView) ? ((TintableImageSourceView)imageView0).getSupportImageTintMode() : null;
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, PorterDuff.Mode porterDuff$Mode0) {
    }
}

