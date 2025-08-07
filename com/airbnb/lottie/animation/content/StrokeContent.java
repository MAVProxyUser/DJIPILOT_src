package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

public class StrokeContent extends BaseStrokeContent {
    private final BaseLayer beF;
    private BaseKeyframeAnimation beM;
    private final BaseKeyframeAnimation beZ;
    private final boolean hidden;
    private final String name;

    public StrokeContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, ShapeStroke shapeStroke0) {
        super(lottieDrawable0, baseLayer0, shapeStroke0.vC().toPaintCap(), shapeStroke0.vD().toPaintJoin(), shapeStroke0.vG(), shapeStroke0.vn(), shapeStroke0.vB(), shapeStroke0.vE(), shapeStroke0.vF());
        this.beF = baseLayer0;
        this.name = shapeStroke0.getName();
        this.hidden = shapeStroke0.isHidden();
        this.beZ = shapeStroke0.vX().vg();
        this.beZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beZ);
    }

    @Override  // com.airbnb.lottie.animation.content.BaseStrokeContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.animation.content.BaseStrokeContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, lottieValueCallback0);
        if(object0 == LottieProperty.bdK) {
            this.beZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
            return;
        }
        if(object0 == LottieProperty.bem) {
            if(lottieValueCallback0 == null) {
                this.beM = null;
                return;
            }
            this.beM = new ValueCallbackKeyframeAnimation(lottieValueCallback0);
            this.beM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beZ);
        }
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }
}

