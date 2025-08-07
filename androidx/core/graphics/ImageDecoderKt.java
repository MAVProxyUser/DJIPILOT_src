package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public final class ImageDecoderKt {
    public static final Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageDecoder.Source imageDecoder$Source0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(imageDecoder$Source0, "$this$decodeDrawable");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function30, "action");
        Drawable drawable0 = ImageDecoder.decodeDrawable(imageDecoder$Source0, new ImageDecoderKt.decodeDrawable.1(function30));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, "ImageDecoder.decodeDrawa…ction(info, source)\n    }");
        return drawable0;
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageDecoder.Source imageDecoder$Source0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(imageDecoder$Source0, "$this$decodeBitmap");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function30, "action");
        Bitmap bitmap0 = ImageDecoder.decodeBitmap(imageDecoder$Source0, new ImageDecoderKt.decodeBitmap.1(function30));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, "ImageDecoder.decodeBitma…ction(info, source)\n    }");
        return bitmap0;
    }
}

