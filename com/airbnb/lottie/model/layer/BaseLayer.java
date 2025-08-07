package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public abstract class BaseLayer implements DrawingContent, AnimationListener, KeyPathElement {
    final LottieDrawable bci;
    private final RectF beE;
    final TransformKeyframeAnimation bfA;
    private static final int bif;
    private static final int big;
    private static final int bih;
    private static final int bii;
    private final Paint bij;
    private final Paint bik;
    private final Paint bil;
    private final Paint bim;
    private final Paint bin;
    private final RectF bio;
    private final RectF bip;
    private final RectF biq;
    private final String bir;
    final Matrix bis;
    final Layer bit;
    private MaskKeyframeAnimation biu;
    private BaseLayer biv;
    private BaseLayer biw;
    private List bix;
    private final List biy;
    private final Matrix matrix;
    private final Path path;
    private boolean visible;

    BaseLayer(LottieDrawable lottieDrawable0, Layer layer0) {
    }

    private void Illlll(float f) {
        String s = this.bit.getName();
        this.bci.getComposition().getPerformanceTracker().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, f);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, this.beE, this.bik);
        Path path0 = (Path)baseKeyframeAnimation0.getValue();
        this.path.set(path0);
        this.path.transform(matrix0);
        int v = (int)(((float)(((int)(((Integer)baseKeyframeAnimation1.getValue()))))) * 2.55f);
        this.bij.setAlpha(v);
        canvas0.drawPath(this.path, this.bij);
        canvas0.restore();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLayer baseLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0) {
    }

    abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas arg1, Matrix arg2, int arg3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseKeyframeAnimation baseKeyframeAnimation0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLayer baseLayer0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    static BaseLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, LottieDrawable lottieDrawable0, LottieComposition lottieComposition0) {
        switch(com.airbnb.lottie.model.layer.BaseLayer.2.biB[layer0.wn().ordinal()]) {
            case 1: {
                return new ShapeLayer(lottieDrawable0, layer0);
            }
            case 2: {
                return new CompositionLayer(lottieDrawable0, layer0, lottieComposition0.OO00(layer0.wk()), lottieComposition0);
            }
            case 3: {
                return new SolidLayer(lottieDrawable0, layer0);
            }
            case 4: {
                return new ImageLayer(lottieDrawable0, layer0);
            }
            case 5: {
                return new NullLayer(lottieDrawable0, layer0);
            }
            case 6: {
                return new TextLayer(lottieDrawable0, layer0);
            }
            default: {
                Logger.warning(("Unknown layer type " + layer0.wn()));
                return null;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Mask mask0, BaseKeyframeAnimation baseKeyframeAnimation0, BaseKeyframeAnimation baseKeyframeAnimation1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLayer baseLayer0, boolean z) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseKeyframeAnimation baseKeyframeAnimation0) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
        if(!keyPath0.Wwwwwwwwwwwwwwwwwwwwwwww(this.getName(), v)) {
            return;
        }
        if(!"__container".equals(this.getName())) {
            keyPath1 = keyPath1.Sssssssssss(this.getName());
            if(keyPath0.Wwwwwwwwwwwwwwwwwwwwww(this.getName(), v)) {
                list0.add(keyPath1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this));
            }
        }
        if(keyPath0.Wwwwwwwwwwwwwwwwwwwww(this.getName(), v)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyPath0, v + keyPath0.Wwwwwwwwwwwwwwwwwwwwwww(this.getName(), v), list0, keyPath1);
        }
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    private void invalidateSelf() {
        this.bci.invalidateSelf();
    }

    void setProgress(float f) {
        this.bfA.setProgress(f);
        if(this.biu != null) {
            for(int v1 = 0; v1 < this.biu.uO().size(); ++v1) {
                ((BaseKeyframeAnimation)this.biu.uO().get(v1)).setProgress(f);
            }
        }
        if(this.bit.wh() != 0.0f) {
            f /= this.bit.wh();
        }
        BaseLayer baseLayer0 = this.biv;
        if(baseLayer0 != null) {
            this.biv.setProgress(baseLayer0.bit.wh() * f);
        }
        for(int v = 0; v < this.biy.size(); ++v) {
            ((BaseKeyframeAnimation)this.biy.get(v)).setProgress(f);
        }
    }

    private void setVisible(boolean z) {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }

    Layer wb() {
    }

    boolean wc() {
    }

    private void wd() {

        class com.airbnb.lottie.model.layer.BaseLayer.1 implements AnimationListener {
            final BaseLayer biA;
            final FloatKeyframeAnimation biz;

            com.airbnb.lottie.model.layer.BaseLayer.1(BaseLayer baseLayer0, FloatKeyframeAnimation floatKeyframeAnimation0) {
            }

            @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
            public void uu() {
                boolean z = this.biz.getFloatValue() == 1.0f;
                BaseLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.biA, z);
            }
        }

    }

    private boolean we() {
    }

    boolean wf() {
    }

    private void wg() {
    }

    class com.airbnb.lottie.model.layer.BaseLayer.2 {
        static final int[] biB;
        static final int[] biC;

        static {
        }
    }

}

