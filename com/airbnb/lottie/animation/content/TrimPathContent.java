package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class TrimPathContent implements Content, AnimationListener {
    private final Type bfD;
    private final BaseKeyframeAnimation bfE;
    private final BaseKeyframeAnimation bfF;
    private final BaseKeyframeAnimation bfG;
    private final boolean hidden;
    private final List listeners;
    private final String name;

    public TrimPathContent(BaseLayer baseLayer0, ShapeTrimPath shapeTrimPath0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationListener baseKeyframeAnimation$AnimationListener0) {
        this.listeners.add(baseKeyframeAnimation$AnimationListener0);
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    public boolean isHidden() {
        return this.hidden;
    }

    Type uD() {
    }

    public BaseKeyframeAnimation uE() {
    }

    public BaseKeyframeAnimation uF() {
    }

    public BaseKeyframeAnimation uG() {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }
}

