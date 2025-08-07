package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class GradientFillContent implements DrawingContent, KeyPathElementContent, AnimationListener {
    private final LottieDrawable bci;
    private final BaseLayer beF;
    private final BaseKeyframeAnimation beJ;
    private BaseKeyframeAnimation beM;
    private final List beN;
    private final BaseKeyframeAnimation beZ;
    private static final int bfa;
    private final LongSparseArray bfb;
    private final LongSparseArray bfc;
    private final RectF bfd;
    private final GradientType bfe;
    private final BaseKeyframeAnimation bff;
    private final BaseKeyframeAnimation bfg;
    private ValueCallbackKeyframeAnimation bfh;
    private final int bfi;
    private final boolean hidden;
    private final String name;
    private final Paint paint;
    private final Path path;

    public GradientFillContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, GradientFill gradientFill0) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
        if(this.hidden) {
            return;
        }
        L.beginSection("GradientFillContent#draw");
        this.path.reset();
        for(int v1 = 0; v1 < this.beN.size(); ++v1) {
            Path path0 = ((PathContent)this.beN.get(v1)).getPath();
            this.path.addPath(path0, matrix0);
        }
        this.path.computeBounds(this.bfd, false);
        LinearGradient linearGradient0 = this.bfe == GradientType.LINEAR ? this.ux() : this.uy();
        linearGradient0.setLocalMatrix(matrix0);
        this.paint.setShader(linearGradient0);
        BaseKeyframeAnimation baseKeyframeAnimation0 = this.beM;
        if(baseKeyframeAnimation0 != null) {
            ColorFilter colorFilter0 = (ColorFilter)baseKeyframeAnimation0.getValue();
            this.paint.setColorFilter(colorFilter0);
        }
        int v2 = (int)(((float)v) / 255.0f * ((float)(((int)(((Integer)this.beJ.getValue()))))) / 100.0f * 255.0f);
        this.paint.setAlpha(MiscUtils.clamp(v2, 0, 0xFF));
        canvas0.drawPath(this.path, this.paint);
        L.OO0000("GradientFillContent#draw");
    }

    @Override  // com.airbnb.lottie.animation.content.DrawingContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1) {
    }

    @Override  // com.airbnb.lottie.model.KeyPathElement
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
        if(object0 == LottieProperty.bdM) {
            this.beJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieValueCallback0);
            return;
        }
        if(object0 == LottieProperty.bem) {
            if(lottieValueCallback0 == null) {
                this.beM = null;
                return;
            }
            this.beM = new ValueCallbackKeyframeAnimation(lottieValueCallback0);
            this.beM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beM);
            return;
        }
        if(object0 == LottieProperty.ben) {
            if(lottieValueCallback0 == null) {
                ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation0 = this.bfh;
                if(valueCallbackKeyframeAnimation0 != null) {
                    this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(valueCallbackKeyframeAnimation0);
                }
                this.bfh = null;
                return;
            }
            this.bfh = new ValueCallbackKeyframeAnimation(lottieValueCallback0);
            this.bfh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.beF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bfh);
        }
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }

    private LinearGradient ux() {
    }

    private RadialGradient uy() {
    }

    private int uz() {
        int v = Math.round(this.bff.getProgress() * ((float)this.bfi));
        int v1 = Math.round(this.bfg.getProgress() * ((float)this.bfi));
        int v2 = Math.round(this.beZ.getProgress() * ((float)this.bfi));
        int v3 = v == 0 ? 17 : 0x20F * v;
        if(v1 != 0) {
            v3 = v3 * 0x1F * v1;
        }
        return v2 == 0 ? v3 : v3 * 0x1F * v2;
    }
}

