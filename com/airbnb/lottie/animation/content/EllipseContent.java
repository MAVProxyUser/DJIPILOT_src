package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class EllipseContent implements KeyPathElementContent, PathContent, AnimationListener {
    private final LottieDrawable bci;
    private static final float beT;
    private final BaseKeyframeAnimation beU;
    private final BaseKeyframeAnimation beV;
    private final CircleShape beW;
    private CompoundTrimPathContent beX;
    private boolean beY;
    private final String name;
    private final Path path;

    public EllipseContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, CircleShape circleShape0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
        if(object0 == LottieProperty.bdP) {
            this.beU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
            return;
        }
        if(object0 == LottieProperty.bdS) {
            this.beV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
        }
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
    }

    private void invalidate() {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
        this.invalidate();
    }
}

