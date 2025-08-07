package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;

public class ImageLayer extends BaseLayer {
    private BaseKeyframeAnimation beM;
    private final Rect biJ;
    private final Rect biK;
    private final Paint paint;

    ImageLayer(LottieDrawable lottieDrawable0, Layer layer0) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
        Bitmap bitmap0 = this.getBitmap();
        if(bitmap0 != null && !bitmap0.isRecycled()) {
            float f = Utils.wS();
            this.paint.setAlpha(v);
            BaseKeyframeAnimation baseKeyframeAnimation0 = this.beM;
            if(baseKeyframeAnimation0 != null) {
                ColorFilter colorFilter0 = (ColorFilter)baseKeyframeAnimation0.getValue();
                this.paint.setColorFilter(colorFilter0);
            }
            canvas0.save();
            canvas0.concat(matrix0);
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            this.biJ.set(0, 0, v1, v2);
            int v3 = (int)(((float)bitmap0.getWidth()) * f);
            int v4 = (int)(((float)bitmap0.getHeight()) * f);
            this.biK.set(0, 0, v3, v4);
            canvas0.drawBitmap(bitmap0, this.biJ, this.biK, this.paint);
            canvas0.restore();
        }
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    private Bitmap getBitmap() {
    }
}

