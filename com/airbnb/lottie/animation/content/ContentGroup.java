package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class ContentGroup implements DrawingContent, PathContent, AnimationListener, KeyPathElement {
    private final LottieDrawable bci;
    private final RectF beE;
    private Paint beP;
    private RectF beQ;
    private List beR;
    private TransformKeyframeAnimation beS;
    private final List contents;
    private final boolean hidden;
    private final Matrix matrix;
    private final String name;
    private final Path path;

    public ContentGroup(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, ShapeGroup shapeGroup0) {
    }

    ContentGroup(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, String s, boolean z, List list0, AnimatableTransform animatableTransform0) {
        this.beP = new LPaint();
        this.beQ = new RectF();
        this.matrix = new Matrix();
        this.path = new Path();
        this.beE = new RectF();
        this.name = s;
        this.bci = lottieDrawable0;
        this.hidden = z;
        this.contents = list0;
        if(animatableTransform0 != null) {
            this.beS = animatableTransform0.vs();
            this.beS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLayer0);
            this.beS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v = list0.size() - 1; v >= 0; --v) {
            Content content0 = (Content)list0.get(v);
            if((content0 instanceof GreedyContent)) {
                arrayList0.add(((GreedyContent)content0));
            }
        }
        for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
            ((GreedyContent)arrayList0.get(v1)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0.listIterator(list0.size()));
        }
    }

    static AnimatableTransform Wwwwwwwwwwwww(List list0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, List list0) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.matrix.reset();
        TransformKeyframeAnimation transformKeyframeAnimation0 = this.beS;
        if(transformKeyframeAnimation0 != null) {
            Matrix matrix0 = transformKeyframeAnimation0.getMatrix();
            this.matrix.set(matrix0);
        }
        this.path.reset();
        if(this.hidden) {
            return this.path;
        }
        for(int v = this.contents.size() - 1; v >= 0; --v) {
            Content content0 = (Content)this.contents.get(v);
            if((content0 instanceof PathContent)) {
                Path path0 = ((PathContent)content0).getPath();
                this.path.addPath(path0, this.matrix);
            }
        }
        return this.path;
    }

    List getPathList() {
        if(this.beR == null) {
            this.beR = new ArrayList();
            for(int v = 0; v < this.contents.size(); ++v) {
                Content content0 = (Content)this.contents.get(v);
                if((content0 instanceof PathContent)) {
                    this.beR.add(((PathContent)content0));
                }
            }
        }
        return this.beR;
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }

    Matrix uv() {
    }

    private boolean uw() {
    }
}

