package com.airbnb.lottie.model.content;

import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class ShapeStroke implements ContentModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineCapType extends Enum {
        public static final enum LineCapType BUTT;
        public static final enum LineCapType ROUND;
        public static final enum LineCapType UNKNOWN;
        private static final LineCapType[] bia;

        static {
        }

        private LineCapType(String s, int v) {
        }

        public Paint.Cap toPaintCap() {
        }

        public static LineCapType valueOf(String s) {
        }

        public static LineCapType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineJoinType extends Enum {
        public static final enum LineJoinType BEVEL;
        public static final enum LineJoinType MITER;
        public static final enum LineJoinType ROUND;
        private static final LineJoinType[] bib;

        static {
        }

        private LineJoinType(String s, int v) {
        }

        public Paint.Join toPaintJoin() {
            switch(com.airbnb.lottie.model.content.ShapeStroke.1.bhZ[this.ordinal()]) {
                case 1: {
                    return Paint.Join.BEVEL;
                }
                case 2: {
                    return Paint.Join.MITER;
                }
                case 3: {
                    return Paint.Join.ROUND;
                }
                default: {
                    return null;
                }
            }
        }

        public static LineJoinType valueOf(String s) {
        }

        public static LineJoinType[] values() {
        }
    }

    private final float bhA;
    private final List bhB;
    private final AnimatableFloatValue bhS;
    private final AnimatableColorValue bha;
    private final AnimatableIntegerValue bhi;
    private final AnimatableFloatValue bhx;
    private final LineCapType bhy;
    private final LineJoinType bhz;
    private final boolean hidden;
    private final String name;

    public ShapeStroke(String s, AnimatableFloatValue animatableFloatValue0, List list0, AnimatableColorValue animatableColorValue0, AnimatableIntegerValue animatableIntegerValue0, AnimatableFloatValue animatableFloatValue1, LineCapType shapeStroke$LineCapType0, LineJoinType shapeStroke$LineJoinType0, float f, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
        return this.name;
    }

    public boolean isHidden() {
    }

    public AnimatableFloatValue vB() {
    }

    public LineCapType vC() {
        return this.bhy;
    }

    public LineJoinType vD() {
        return this.bhz;
    }

    public List vE() {
    }

    public AnimatableFloatValue vF() {
    }

    public float vG() {
    }

    public AnimatableColorValue vX() {
    }

    public AnimatableIntegerValue vn() {
    }

    class com.airbnb.lottie.model.content.ShapeStroke.1 {
        static final int[] bhY;
        static final int[] bhZ;

        static {
        }
    }

}

