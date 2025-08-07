package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;
import java.util.ListIterator;

public class RepeaterContent implements DrawingContent, GreedyContent, KeyPathElementContent, PathContent, AnimationListener {
    private final LottieDrawable bci;
    private final BaseLayer beF;
    private final TransformKeyframeAnimation bfA;
    private ContentGroup bfB;
    private final BaseKeyframeAnimation bfy;
    private final BaseKeyframeAnimation bfz;
    private final boolean hidden;
    private final Matrix matrix;
    private final String name;
    private final Path path;

    public RepeaterContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, Repeater repeater0) {
        this.matrix = new Matrix();
        this.path = new Path();
        this.bci = lottieDrawable0;
        this.beF = baseLayer0;
        this.name = repeater0.getName();
        this.hidden = repeater0.isHidden();
        this.bfy = repeater0.vS().vg();
        baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bfy);
        this.bfy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.bfz = repeater0.vT().vg();
        baseLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bfz);
        this.bfz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.bfA = repeater0.vU().vs();
        this.bfA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLayer0);
        this.bfA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
        float f = (float)(((Float)this.bfy.getValue()));
        float f1 = (float)(((Float)this.bfz.getValue()));
        float f2 = ((float)(((Float)this.bfA.uT().getValue()))) / 100.0f;
        float f3 = ((float)(((Float)this.bfA.uU().getValue()))) / 100.0f;
        for(int v1 = ((int)f) - 1; v1 >= 0; --v1) {
            this.matrix.set(matrix0);
            Matrix matrix1 = this.bfA.Illllll(((float)v1) + f1);
            this.matrix.preConcat(matrix1);
            this.bfB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, this.matrix, ((int)(((float)v) * MiscUtils.lerp(f2, f3, ((float)v1) / f))));
        }
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
        MiscUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyPath0, v, list0, keyPath1, this);
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    @Override  // com.airbnb.lottie.animation.content.GreedyContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListIterator listIterator0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        Path path0 = this.bfB.getPath();
        this.path.reset();
        float f = (float)(((Float)this.bfy.getValue()));
        float f1 = (float)(((Float)this.bfz.getValue()));
        for(int v = ((int)f) - 1; v >= 0; --v) {
            Matrix matrix0 = this.bfA.Illllll(((float)v) + f1);
            this.matrix.set(matrix0);
            this.path.addPath(path0, this.matrix);
        }
        return this.path;
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }
}

