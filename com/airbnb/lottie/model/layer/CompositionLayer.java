package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class CompositionLayer extends BaseLayer {
    private final List bcI;
    private final RectF beE;
    private BaseKeyframeAnimation biD;
    private final RectF biE;
    private Paint biF;
    private Boolean biG;
    private Boolean biH;

    public CompositionLayer(LottieDrawable lottieDrawable0, Layer layer0, List list0, LottieComposition lottieComposition0) {
        super(lottieDrawable0, layer0);
        this.bcI = new ArrayList();
        this.beE = new RectF();
        this.biE = new RectF();
        this.biF = new Paint();
        AnimatableFloatValue animatableFloatValue0 = layer0.wu();
        if(animatableFloatValue0 == null) {
            this.biD = null;
        }
        else {
            this.biD = animatableFloatValue0.vg();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.biD);
            this.biD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        LongSparseArray longSparseArray0 = new LongSparseArray(lottieComposition0.tX().size());
        int v = list0.size() - 1;
        BaseLayer baseLayer0 = null;
        while(v >= 0) {
            Layer layer1 = (Layer)list0.get(v);
            BaseLayer baseLayer1 = BaseLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layer1, lottieDrawable0, lottieComposition0);
            if(baseLayer1 != null) {
                longSparseArray0.put(baseLayer1.wb().getId(), baseLayer1);
                if(baseLayer0 == null) {
                    this.bcI.add(0, baseLayer1);
                    switch(com.airbnb.lottie.model.layer.CompositionLayer.1.biI[layer1.wo().ordinal()]) {
                        case 1: 
                        case 2: {
                            baseLayer0 = baseLayer1;
                        }
                    }
                }
                else {
                    baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLayer1);
                    baseLayer0 = null;
                }
            }
            --v;
        }
        for(int v1 = 0; v1 < longSparseArray0.size(); ++v1) {
            BaseLayer baseLayer2 = (BaseLayer)longSparseArray0.get(longSparseArray0.keyAt(v1));
            if(baseLayer2 != null) {
                BaseLayer baseLayer3 = (BaseLayer)longSparseArray0.get(baseLayer2.wb().wp());
                if(baseLayer3 != null) {
                    baseLayer2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLayer3);
                }
            }
        }
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void setProgress(float f) {
        super.setProgress(f);
        if(this.biD != null) {
            float f1 = this.bci.getComposition().ud() + 0.01f;
            float f2 = this.bit.getComposition().tV();
            f = (((float)(((Float)this.biD.getValue()))) * this.bit.getComposition().getFrameRate() - f2) / f1;
        }
        if(this.bit.wh() != 0.0f) {
            f /= this.bit.wh();
        }
        if(this.biD == null) {
            f -= this.bit.wi();
        }
        for(int v = this.bcI.size() - 1; v >= 0; --v) {
            ((BaseLayer)this.bcI.get(v)).setProgress(f);
        }
    }

    public boolean tF() {
        if(this.biH == null) {
            for(int v = this.bcI.size() - 1; v >= 0; --v) {
                BaseLayer baseLayer0 = (BaseLayer)this.bcI.get(v);
                if((baseLayer0 instanceof ShapeLayer)) {
                    if(baseLayer0.wf()) {
                        this.biH = Boolean.valueOf(true);
                        return true;
                    }
                }
                else if(((baseLayer0 instanceof CompositionLayer)) && (((CompositionLayer)baseLayer0).tF())) {
                    this.biH = Boolean.valueOf(true);
                    return true;
                }
            }
            this.biH = Boolean.valueOf(false);
        }
        return this.biH.booleanValue();
    }

    public boolean tG() {
        if(this.biG == null) {
            if(this.wc()) {
                this.biG = Boolean.valueOf(true);
                return true;
            }
            for(int v = this.bcI.size() - 1; v >= 0; --v) {
                if(((BaseLayer)this.bcI.get(v)).wc()) {
                    this.biG = Boolean.valueOf(true);
                    return true;
                }
            }
            this.biG = Boolean.valueOf(false);
        }
        return this.biG.booleanValue();
    }

    class com.airbnb.lottie.model.layer.CompositionLayer.1 {
        static final int[] biI;

        static {
        }
    }

}

