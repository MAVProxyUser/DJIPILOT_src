package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData.Justification;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextLayer extends BaseLayer {
    private final LottieDrawable bci;
    private final LottieComposition bct;
    private BaseKeyframeAnimation beZ;
    private final Paint bjc;
    private final Paint bjd;
    private final Map bje;
    private final LongSparseArray bjf;
    private final TextKeyframeAnimation bjg;
    private BaseKeyframeAnimation bjh;
    private BaseKeyframeAnimation bji;
    private BaseKeyframeAnimation bjj;
    private BaseKeyframeAnimation bjk;
    private final Matrix matrix;
    private final RectF rectF;
    private final StringBuilder stringBuilder;

    TextLayer(LottieDrawable lottieDrawable0, Layer layer0) {
        super(lottieDrawable0, layer0);
        this.stringBuilder = new StringBuilder(2);
        this.rectF = new RectF();
        this.matrix = new Matrix();
        this.bjc = new Paint(1) {
            final TextLayer bjl;

        };
        this.bjd = new Paint(1) {
            final TextLayer bjl;

        };
        this.bje = new HashMap();
        this.bjf = new LongSparseArray();
        this.bci = lottieDrawable0;
        this.bct = layer0.getComposition();
        this.bjg = layer0.ws().vi();
        this.bjg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bjg);
        AnimatableTextProperties animatableTextProperties0 = layer0.wt();
        if(animatableTextProperties0 != null && animatableTextProperties0.bha != null) {
            this.beZ = animatableTextProperties0.bha.vg();
            this.beZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beZ);
        }
        if(animatableTextProperties0 != null && animatableTextProperties0.bhb != null) {
            this.bjh = animatableTextProperties0.bhb.vg();
            this.bjh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bjh);
        }
        if(animatableTextProperties0 != null && animatableTextProperties0.bhc != null) {
            this.bji = animatableTextProperties0.bhc.vg();
            this.bji.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bji);
        }
        if(animatableTextProperties0 != null && animatableTextProperties0.bhd != null) {
            this.bjj = animatableTextProperties0.bhd.vg();
            this.bjj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bjj);
        }
    }

    private List Sssssss(String s) {
        return Arrays.asList(s.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private String Wwwwwwwwwwwwwwwwwwww(String s, int v) {
        int v1 = s.codePointAt(v);
        int v2 = Character.charCount(v1) + v;
        while(v2 < s.length()) {
            int v3 = s.codePointAt(v2);
            if(!this.di(v3)) {
                break;
            }
            v2 += Character.charCount(v3);
            v1 = v1 * 0x1F + v3;
        }
        if(this.bjf.containsKey(((long)v1))) {
            return (String)this.bjf.get(((long)v1));
        }
        this.stringBuilder.setLength(0);
        while(v < v2) {
            int v4 = s.codePointAt(v);
            this.stringBuilder.appendCodePoint(v4);
            v += Character.charCount(v4);
        }
        String s1 = this.stringBuilder.toString();
        this.bjf.put(((long)v1), s1);
        return s1;
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, int v) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Font font0, float f, float f1) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontCharacter fontCharacter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0, Paint paint0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Justification documentData$Justification0, Canvas canvas0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentData documentData0, Matrix matrix0, Font font0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentData documentData0, Font font0, Matrix matrix0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontCharacter fontCharacter0, Matrix matrix0, float f, DocumentData documentData0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Paint paint0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DocumentData documentData0, Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DocumentData documentData0, Canvas canvas0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DocumentData documentData0, Matrix matrix0, Font font0, Canvas canvas0, float f, float f1) {
        for(int v = 0; v < s.length(); ++v) {
            FontCharacter fontCharacter0 = (FontCharacter)this.bct.tY().get(FontCharacter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s.charAt(v), font0.getFamily(), font0.uZ()));
            if(fontCharacter0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fontCharacter0, matrix0, f1, documentData0, canvas0);
                float f2 = ((float)fontCharacter0.getWidth()) * f1 * Utils.wS() * f;
                float f3 = ((float)documentData0.bgJ) / 10.0f;
                BaseKeyframeAnimation baseKeyframeAnimation0 = this.bjj;
                if(baseKeyframeAnimation0 != null) {
                    f3 += (float)(((Float)baseKeyframeAnimation0.getValue()));
                }
                canvas0.translate(f2 + f3 * f, 0.0f);
            }
        }
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0, boolean z) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, matrix0, z);
        rectF0.set(0.0f, 0.0f, ((float)this.bct.getBounds().width()), ((float)this.bct.getBounds().height()));
    }

    @Override  // com.airbnb.lottie.model.layer.BaseLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, LottieValueCallback lottieValueCallback0) {
    }

    private boolean di(int v) {
    }

    class com.airbnb.lottie.model.layer.TextLayer.3 {
        static final int[] bjm;

        static {
        }
    }

}

