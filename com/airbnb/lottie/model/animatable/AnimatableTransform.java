package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ModifierContent;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.BaseLayer;

public class AnimatableTransform implements ModifierContent, ContentModel {
    private final AnimatablePathValue bhe;
    private final AnimatableValue bhf;
    private final AnimatableScaleValue bhg;
    private final AnimatableFloatValue bhh;
    private final AnimatableIntegerValue bhi;
    private final AnimatableFloatValue bhj;
    private final AnimatableFloatValue bhk;
    private final AnimatableFloatValue bhl;
    private final AnimatableFloatValue bhm;

    public AnimatableTransform() {
    }

    public AnimatableTransform(AnimatablePathValue animatablePathValue0, AnimatableValue animatableValue0, AnimatableScaleValue animatableScaleValue0, AnimatableFloatValue animatableFloatValue0, AnimatableIntegerValue animatableIntegerValue0, AnimatableFloatValue animatableFloatValue1, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public AnimatablePathValue vj() {
        return this.bhe;
    }

    public AnimatableValue vk() {
    }

    public AnimatableScaleValue vl() {
    }

    public AnimatableFloatValue vm() {
    }

    public AnimatableIntegerValue vn() {
    }

    public AnimatableFloatValue vo() {
        return this.bhl;
    }

    public AnimatableFloatValue vp() {
    }

    public AnimatableFloatValue vq() {
    }

    public AnimatableFloatValue vr() {
    }

    public TransformKeyframeAnimation vs() {
    }
}

