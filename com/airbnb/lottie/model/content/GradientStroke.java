package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class GradientStroke implements ContentModel {
    private final float bhA;
    private final List bhB;
    private final AnimatableFloatValue bhC;
    private final AnimatableIntegerValue bhi;
    private final GradientType bhq;
    private final AnimatableGradientColorValue bhs;
    private final AnimatablePointValue bht;
    private final AnimatablePointValue bhu;
    private final AnimatableFloatValue bhx;
    private final LineCapType bhy;
    private final LineJoinType bhz;
    private final boolean hidden;
    private final String name;

    public GradientStroke(String s, GradientType gradientType0, AnimatableGradientColorValue animatableGradientColorValue0, AnimatableIntegerValue animatableIntegerValue0, AnimatablePointValue animatablePointValue0, AnimatablePointValue animatablePointValue1, AnimatableFloatValue animatableFloatValue0, LineCapType shapeStroke$LineCapType0, LineJoinType shapeStroke$LineJoinType0, float f, List list0, AnimatableFloatValue animatableFloatValue1, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    public AnimatableFloatValue vB() {
        return this.bhx;
    }

    public LineCapType vC() {
    }

    public LineJoinType vD() {
    }

    public List vE() {
        return this.bhB;
    }

    public AnimatableFloatValue vF() {
    }

    public float vG() {
    }

    public AnimatableIntegerValue vn() {
    }

    public GradientType vv() {
    }

    public AnimatableGradientColorValue vw() {
    }

    public AnimatablePointValue vx() {
        return this.bht;
    }

    public AnimatablePointValue vy() {
        return this.bhu;
    }
}

