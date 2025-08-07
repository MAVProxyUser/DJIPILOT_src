package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape.Type;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class PolystarContent implements KeyPathElementContent, PathContent, AnimationListener {
    private final LottieDrawable bci;
    private final BaseKeyframeAnimation beV;
    private CompoundTrimPathContent beX;
    private boolean beY;
    private static final float bfn;
    private static final float bfo;
    private final Type bfp;
    private final BaseKeyframeAnimation bfq;
    private final BaseKeyframeAnimation bfr;
    private final BaseKeyframeAnimation bfs;
    private final BaseKeyframeAnimation bft;
    private final BaseKeyframeAnimation bfu;
    private final BaseKeyframeAnimation bfv;
    private final boolean hidden;
    private final String name;
    private final Path path;

    public PolystarContent(LottieDrawable lottieDrawable0, BaseLayer baseLayer0, PolystarShape polystarShape0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
        for(int v = 0; v < list0.size(); ++v) {
            Content content0 = (Content)list0.get(v);
            if(((content0 instanceof TrimPathContent)) && ((TrimPathContent)content0).uD() == com.airbnb.lottie.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY) {
                this.beX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TrimPathContent)content0));
                ((TrimPathContent)content0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }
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
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
    }

    private void invalidate() {
        this.beY = false;
        this.bci.invalidateSelf();
    }

    private void uB() {
        float f28;
        float f27;
        float f26;
        float f25;
        float f22;
        float f21;
        float f20;
        float f19;
        float f18;
        double f12;
        float f11;
        float f10;
        double f9;
        int v1;
        float f8;
        float f = (float)(((Float)this.bfq.getValue()));
        double f1 = Math.toRadians((this.bfr == null ? 0.0 : ((double)(((float)(((Float)this.bfr.getValue())))))) - 90.0);
        float f2 = (float)(6.283185 / ((double)f));
        float f3 = f - ((float)(((int)f)));
        int v = Float.compare(f3, 0.0f);
        if(v != 0) {
            f1 += (double)((1.0f - f3) * (f2 / 2.0f));
        }
        float f4 = (float)(((Float)this.bft.getValue()));
        float f5 = (float)(((Float)this.bfs.getValue()));
        float f6 = this.bfu == null ? 0.0f : ((float)(((Float)this.bfu.getValue()))) / 100.0f;
        float f7 = this.bfv == null ? 0.0f : ((float)(((Float)this.bfv.getValue()))) / 100.0f;
        if(v == 0) {
            f9 = (double)f;
            v1 = 0;
            float f13 = (float)(Math.cos(f1) * ((double)f4));
            float f14 = (float)(((double)f4) * Math.sin(f1));
            this.path.moveTo(f13, f14);
            f12 = f1 + ((double)(f2 / 2.0f));
            f10 = f13;
            f11 = f14;
            f8 = 0.0f;
        }
        else {
            f8 = (f4 - f5) * f3 + f5;
            v1 = v;
            f9 = (double)f;
            f10 = (float)(((double)f8) * Math.cos(f1));
            f11 = (float)(((double)f8) * Math.sin(f1));
            this.path.moveTo(f10, f11);
            f12 = f1 + ((double)(f2 * f3 / 2.0f));
        }
        double f15 = Math.ceil(f9) * 2.0;
        int v2 = 0;
        double f16 = f12;
        float f17 = f2 / 2.0f;
        int v3 = 0;
        while((((double)v3) < f15)) {
            int v4 = Float.compare(f8, 0.0f);
            if(v4 != 0 && ((double)v3) == f15 - 2.0) {
                f18 = f17;
                f17 = f2 * f3 / 2.0f;
            }
            else {
                f18 = f17;
            }
            if(v4 != 0 && ((double)v3) == f15 - 1.0) {
                f19 = f2;
                f20 = f4;
                f21 = f5;
                f22 = f8;
            }
            else {
                f19 = f2;
                f21 = f5;
                f22 = v2 == 0 ? f5 : f4;
                f20 = f4;
            }
            float f23 = (float)(((double)f22) * Math.cos(f16));
            float f24 = (float)(((double)f22) * Math.sin(f16));
            if(f6 == 0.0f && f7 == 0.0f) {
                this.path.lineTo(f23, f24);
                f25 = f24;
                f26 = 0.0f;
                f27 = 0.0f;
                f28 = f8;
            }
            else {
                f26 = f6;
                f27 = f7;
                double f29 = (double)(((float)(Math.atan2(f11, f10) - 1.570796)));
                f28 = f8;
                f25 = f24;
                double f30 = (double)(((float)(Math.atan2(f24, f23) - 1.570796)));
                float f31 = (v2 == 0 ? f20 : f21) * (v2 == 0 ? f27 : f26) * 0.47829f;
                float f32 = ((float)Math.cos(f29)) * f31;
                float f33 = f31 * ((float)Math.sin(f29));
                float f34 = (v2 == 0 ? f21 : f20) * (v2 == 0 ? f26 : f27) * 0.47829f;
                float f35 = ((float)Math.cos(f30)) * f34;
                float f36 = f34 * ((float)Math.sin(f30));
                if(v1 != 0) {
                    if(v3 == 0) {
                        f32 *= f3;
                        f33 *= f3;
                    }
                    else if(((double)v3) == f15 - 1.0) {
                        f35 *= f3;
                        f36 *= f3;
                    }
                }
                this.path.cubicTo(f10 - f32, f11 - f33, f23 + f35, f25 + f36, f23, f25);
            }
            f16 += (double)f17;
            v2 ^= 1;
            ++v3;
            f10 = f23;
            f8 = f28;
            f4 = f20;
            f2 = f19;
            f17 = f18;
            f5 = f21;
            f6 = f26;
            f7 = f27;
            f11 = f25;
        }
        PointF pointF0 = (PointF)this.beV.getValue();
        this.path.offset(pointF0.x, pointF0.y);
        this.path.close();
    }

    private void uC() {
        double f14;
        double f12;
        int v2;
        double f11;
        int v = (int)Math.floor(((Float)this.bfq.getValue()).floatValue());
        double f = Math.toRadians((this.bfr == null ? 0.0 : ((double)(((float)(((Float)this.bfr.getValue())))))) - 90.0);
        float f1 = ((float)(((Float)this.bfv.getValue()))) / 100.0f;
        float f2 = (float)(((Float)this.bft.getValue()));
        double f3 = (double)f2;
        float f4 = (float)(Math.cos(f) * f3);
        float f5 = (float)(Math.sin(f) * f3);
        this.path.moveTo(f4, f5);
        double f6 = (double)(((float)(6.283185 / ((double)v))));
        double f7 = f + f6;
        double f8 = Math.ceil(v);
        int v1 = 0;
        while((((double)v1) < f8)) {
            float f9 = (float)(Math.cos(f7) * f3);
            float f10 = (float)(f3 * Math.sin(f7));
            if(f1 == 0.0f) {
                f12 = f7;
                f11 = f3;
                f14 = f6;
                v2 = v1;
                this.path.lineTo(f9, f10);
            }
            else {
                f11 = f3;
                v2 = v1;
                f12 = f7;
                double f13 = (double)(((float)(Math.atan2(f5, f4) - 1.570796)));
                f14 = f6;
                double f15 = (double)(((float)(Math.atan2(f10, f9) - 1.570796)));
                float f16 = f2 * f1 * 0.25f;
                this.path.cubicTo(f4 - ((float)Math.cos(f13)) * f16, f5 - ((float)Math.sin(f13)) * f16, f9 + ((float)Math.cos(f15)) * f16, f10 + f16 * ((float)Math.sin(f15)), f9, f10);
            }
            f7 = f12 + f14;
            v1 = v2 + 1;
            f5 = f10;
            f4 = f9;
            f8 = f8;
            f3 = f11;
            f6 = f14;
        }
        PointF pointF0 = (PointF)this.beV.getValue();
        this.path.offset(pointF0.x, pointF0.y);
        this.path.close();
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener
    public void uu() {
    }

    class com.airbnb.lottie.animation.content.PolystarContent.1 {
        static final int[] bfw;

        static {
        }
    }

}

