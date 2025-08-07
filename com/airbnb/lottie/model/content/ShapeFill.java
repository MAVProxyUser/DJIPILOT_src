package com.airbnb.lottie.model.content;

import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class ShapeFill implements ContentModel {
    private final boolean bhW;
    private final AnimatableColorValue bha;
    private final AnimatableIntegerValue bhi;
    private final Path.FillType bhr;
    private final boolean hidden;
    private final String name;

    public ShapeFill(String s, boolean z, Path.FillType path$FillType0, AnimatableColorValue animatableColorValue0, AnimatableIntegerValue animatableIntegerValue0, boolean z1) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public Path.FillType getFillType() {
    }

    public String getName() {
        return this.name;
    }

    public boolean isHidden() {
    }

    @Override
    public String toString() {
    }

    public AnimatableColorValue vX() {
    }

    public AnimatableIntegerValue vn() {
    }
}

