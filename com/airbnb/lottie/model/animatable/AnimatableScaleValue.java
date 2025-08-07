package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ScaleKeyframeAnimation;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

public class AnimatableScaleValue extends BaseAnimatableValue {
    AnimatableScaleValue() {
    }

    public AnimatableScaleValue(ScaleXY scaleXY0) {
    }

    public AnimatableScaleValue(List list0) {
    }

    @Override  // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public boolean isStatic() {
        return super.isStatic();
    }

    @Override  // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public String toString() {
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public BaseKeyframeAnimation vg() {
        return new ScaleKeyframeAnimation(this.bfN);
    }

    @Override  // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public List vh() {
        return super.vh();
    }
}

