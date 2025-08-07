package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class CircleShape implements ContentModel {
    private final AnimatableValue bhf;
    private final AnimatablePointValue bhn;
    private final boolean hidden;
    private final boolean isReversed;
    private final String name;

    public CircleShape(String s, AnimatableValue animatableValue0, AnimatablePointValue animatablePointValue0, boolean z, boolean z1) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
        return this.name;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isReversed() {
    }

    public AnimatableValue vk() {
    }

    public AnimatablePointValue vt() {
        return this.bhn;
    }
}

