package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class ShapeContent implements PathContent, AnimationListener {
    private final LottieDrawable bci;
    private CompoundTrimPathContent beX;
    private boolean beY;
    private final BaseKeyframeAnimation bfC;
    private final boolean hidden;
    private final String name;
    private final Path path;

    public ShapeContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, ShapePath shapePath0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
    }

    private void invalidate() {
        this.beY = false;
        this.bci.invalidateSelf();
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }
}

