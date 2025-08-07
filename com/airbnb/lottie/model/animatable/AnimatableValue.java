package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import java.util.List;

public interface AnimatableValue {
    boolean isStatic();

    BaseKeyframeAnimation vg();

    List vh();
}

