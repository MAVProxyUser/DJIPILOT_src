package com.airbnb.lottie.model.animatable;

import java.util.List;

abstract class BaseAnimatableValue implements AnimatableValue {
    final List bfN;

    BaseAnimatableValue(Object object0) {
    }

    BaseAnimatableValue(List list0) {
        this.bfN = list0;
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.airbnb.lottie.model.animatable.AnimatableValue
    public List vh() {
    }
}

