package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.model.KeyPath;
import java.util.List;

public class ShapeLayer extends BaseLayer {
    private final ContentGroup bfB;

    ShapeLayer(LottieDrawable lottieDrawable0, Layer layer0) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, matrix0, z);
        this.bfB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, this.bis, z);
    }
}

