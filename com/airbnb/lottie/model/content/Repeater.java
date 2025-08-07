package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;

public class Repeater implements ContentModel {
    private final AnimatableFloatValue bhR;
    private final AnimatableFloatValue bhS;
    private final AnimatableTransform bhT;
    private final boolean hidden;
    private final String name;

    public Repeater(String s, AnimatableFloatValue animatableFloatValue0, AnimatableFloatValue animatableFloatValue1, AnimatableTransform animatableTransform0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    public AnimatableFloatValue vS() {
    }

    public AnimatableFloatValue vT() {
    }

    public AnimatableTransform vU() {
        return this.bhT;
    }
}

