package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseStrokeContent implements DrawingContent, KeyPathElementContent, AnimationListener {
    static final class PathGroup {
        private final List beN;
        private final TrimPathContent beO;

        private PathGroup(TrimPathContent trimPathContent0) {
        }

        PathGroup(TrimPathContent trimPathContent0, com.airbnb.lottie.animation.content.BaseStrokeContent.1 baseStrokeContent$10) {
        }

        static TrimPathContent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathGroup baseStrokeContent$PathGroup0) {
            return baseStrokeContent$PathGroup0.beO;
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathGroup baseStrokeContent$PathGroup0) {
        }
    }

    private final LottieDrawable bci;
    private final PathMeasure beC;
    private final Path beD;
    private final RectF beE;
    protected final BaseLayer beF;
    private final List beG;
    private final float[] beH;
    private final BaseKeyframeAnimation beI;
    private final BaseKeyframeAnimation beJ;
    private final List beK;
    private final BaseKeyframeAnimation beL;
    private BaseKeyframeAnimation beM;
    final Paint paint;
    private final Path path;

    BaseStrokeContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, Paint.Cap paint$Cap0, Paint.Join paint$Join0, float f, AnimatableIntegerValue animatableIntegerValue0, AnimatableFloatValue animatableFloatValue0, List list0, AnimatableFloatValue animatableFloatValue1) {
        this.beC = new PathMeasure();
        this.path = new Path();
        this.beD = new Path();
        this.beE = new RectF();
        this.beG = new ArrayList();
        this.paint = new LPaint(1);
        this.bci = lottieDrawable0;
        this.beF = baseLayer0;
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeCap(paint$Cap0);
        this.paint.setStrokeJoin(paint$Join0);
        this.paint.setStrokeMiter(f);
        this.beJ = animatableIntegerValue0.vg();
        this.beI = animatableFloatValue0.vg();
        this.beL = animatableFloatValue1 == null ? null : animatableFloatValue1.vg();
        this.beK = new ArrayList(list0.size());
        this.beH = new float[list0.size()];
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            BaseKeyframeAnimation baseKeyframeAnimation0 = ((AnimatableFloatValue)list0.get(v1)).vg();
            this.beK.add(baseKeyframeAnimation0);
        }
        baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beJ);
        baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beI);
        for(int v2 = 0; v2 < this.beK.size(); ++v2) {
            baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseKeyframeAnimation)this.beK.get(v2)));
        }
        BaseKeyframeAnimation baseKeyframeAnimation1 = this.beL;
        if(baseKeyframeAnimation1 != null) {
            baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseKeyframeAnimation1);
        }
        this.beJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.beI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        for(int v = 0; v < list0.size(); ++v) {
            ((BaseKeyframeAnimation)this.beK.get(v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.beL;
        if(baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, PathGroup baseStrokeContent$PathGroup0, Matrix matrix0) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
        if(object0 == LottieProperty.bdM) {
            this.beJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
            return;
        }
        if(object0 == LottieProperty.bdX) {
            this.beI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
            return;
        }
        if(object0 == LottieProperty.bem) {
            if(lottieValueCallback0 == null) {
                this.beM = null;
                return;
            }
            this.beM = new ValueCallbackKeyframeAnimation(lottieValueCallback0);
            this.beM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beM);
        }
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
        this.bci.invalidateSelf();
    }

    class com.airbnb.lottie.animation.content.BaseStrokeContent.1 {
    }

}

