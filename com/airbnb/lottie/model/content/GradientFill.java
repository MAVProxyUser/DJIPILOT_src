package com.airbnb.lottie.model.content;

import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class GradientFill implements ContentModel {
    private final AnimatableIntegerValue bhi;
    private final GradientType bhq;
    private final Path.FillType bhr;
    private final AnimatableGradientColorValue bhs;
    private final AnimatablePointValue bht;
    private final AnimatablePointValue bhu;
    private final AnimatableFloatValue bhv;
    private final AnimatableFloatValue bhw;
    private final boolean hidden;
    private final String name;

    public GradientFill(String s, GradientType gradientType0, Path.FillType path$FillType0, AnimatableGradientColorValue animatableGradientColorValue0, AnimatableIntegerValue animatableIntegerValue0, AnimatablePointValue animatablePointValue0, AnimatablePointValue animatablePointValue1, AnimatableFloatValue animatableFloatValue0, AnimatableFloatValue animatableFloatValue1, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public Path.FillType getFillType() {
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    AnimatableFloatValue vA() {
        return this.bhw;
    }

    public AnimatableIntegerValue vn() {
    }

    public GradientType vv() {
    }

    public AnimatableGradientColorValue vw() {
        return this.bhs;
    }

    public AnimatablePointValue vx() {
        return this.bht;
    }

    public AnimatablePointValue vy() {
    }

    AnimatableFloatValue vz() {
    }
}

