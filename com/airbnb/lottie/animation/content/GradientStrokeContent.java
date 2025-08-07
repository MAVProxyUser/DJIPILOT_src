package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

public class GradientStrokeContent extends BaseStrokeContent {
    private final BaseKeyframeAnimation beZ;
    private static final int bfa;
    private final LongSparseArray bfb;
    private final LongSparseArray bfc;
    private final RectF bfd;
    private final GradientType bfe;
    private final BaseKeyframeAnimation bff;
    private final BaseKeyframeAnimation bfg;
    private ValueCallbackKeyframeAnimation bfh;
    private final int bfi;
    private final boolean hidden;
    private final String name;

    public GradientStrokeContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, GradientStroke gradientStroke0) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation0 = this.bfh;
        if(valueCallbackKeyframeAnimation0 != null) {
            Integer[] arr_integer = (Integer[])valueCallbackKeyframeAnimation0.getValue();
            int v = 0;
            if(arr_v.length == arr_integer.length) {
                while(v < arr_v.length) {
                    arr_v[v] = (int)arr_integer[v];
                    ++v;
                }
            }
            else {
                arr_v = new int[arr_integer.length];
                while(v < arr_integer.length) {
                    arr_v[v] = (int)arr_integer[v];
                    ++v;
                }
            }
        }
        return arr_v;
    }

    @Override  // com.airbnb.lottie.animation.content.BaseStrokeContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.animation.content.BaseStrokeContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, lottieValueCallback0);
        if(object0 == LottieProperty.ben) {
            if(lottieValueCallback0 == null) {
                if(this.bfh != null) {
                    this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bfh);
                }
                this.bfh = null;
                return;
            }
            this.bfh = new ValueCallbackKeyframeAnimation(lottieValueCallback0);
            this.bfh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bfh);
        }
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    private LinearGradient ux() {
    }

    private RadialGradient uy() {
    }

    private int uz() {
    }
}

