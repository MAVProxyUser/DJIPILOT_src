package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import java.util.List;

public class AnimatableSplitDimensionPathValue implements AnimatableValue {
    private final AnimatableFloatValue bgY;
    private final AnimatableFloatValue bgZ;

    public AnimatableSplitDimensionPathValue(AnimatableFloatValue animatableFloatValue0, AnimatableFloatValue animatableFloatValue1) {
        this.bgY = animatableFloatValue0;
        this.bgZ = animatableFloatValue1;
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public BaseKeyframeAnimation vg() {
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public List vh() {
    }
}

