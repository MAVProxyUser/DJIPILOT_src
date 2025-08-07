package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class RectangleContent implements KeyPathElementContent, PathContent, AnimationListener {
    private final LottieDrawable bci;
    private final RectF beE;
    private final BaseKeyframeAnimation beU;
    private final BaseKeyframeAnimation beV;
    private CompoundTrimPathContent beX;
    private boolean beY;
    private final BaseKeyframeAnimation bfx;
    private final boolean hidden;
    private final String name;
    private final Path path;

    public RectangleContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, RectangleShape rectangleShape0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
        MiscUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyPath0, v, list0, keyPath1, this);
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
    }

    private void invalidate() {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }
}

