package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import java.util.List;

public class Layer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LayerType extends Enum {
        public static final enum LayerType IMAGE;
        public static final enum LayerType NULL;
        public static final enum LayerType PRE_COMP;
        public static final enum LayerType SHAPE;
        public static final enum LayerType SOLID;
        public static final enum LayerType TEXT;
        public static final enum LayerType UNKNOWN;
        private static final LayerType[] bja;

        static {
        }

        private LayerType(String s, int v) {
            super(s, v);
        }

        public static LayerType valueOf(String s) {
        }

        public static LayerType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MatteType extends Enum {
        public static final enum MatteType ADD;
        public static final enum MatteType INVERT;
        public static final enum MatteType NONE;
        public static final enum MatteType UNKNOWN;
        private static final MatteType[] bjb;

        static {
        }

        private MatteType(String s, int v) {
            super(s, v);
        }

        public static MatteType valueOf(String s) {
        }

        public static MatteType[] values() {
        }
    }

    private final float bcJ;
    private final LottieComposition bct;
    private final String bdG;
    private final List bfV;
    private final List bgQ;
    private final AnimatableTransform bhT;
    private final long biL;
    private final LayerType biM;
    private final long biN;
    private final String biO;
    private final int biP;
    private final int biQ;
    private final int biR;
    private final float biS;
    private final int biT;
    private final int biU;
    private final AnimatableTextFrame biV;
    private final AnimatableTextProperties biW;
    private final AnimatableFloatValue biX;
    private final List biY;
    private final MatteType biZ;
    private final boolean hidden;

    public Layer(List list0, LottieComposition lottieComposition0, String s, long v, LayerType layer$LayerType0, long v1, String s1, List list1, AnimatableTransform animatableTransform0, int v2, int v3, int v4, float f, float f1, int v5, int v6, AnimatableTextFrame animatableTextFrame0, AnimatableTextProperties animatableTextProperties0, List list2, MatteType layer$MatteType0, AnimatableFloatValue animatableFloatValue0, boolean z) {
    }

    LottieComposition getComposition() {
        return this.bct;
    }

    public long getId() {
    }

    String getName() {
    }

    int getSolidColor() {
        return this.biR;
    }

    public boolean isHidden() {
    }

    @Override
    public String toString() {
    }

    public String toString(String s) {
    }

    List uN() {
    }

    AnimatableTransform vU() {
    }

    List vb() {
    }

    float wh() {
        return this.biS;
    }

    float wi() {
    }

    List wj() {
    }

    String wk() {
    }

    int wl() {
    }

    int wm() {
    }

    public LayerType wn() {
        return this.biM;
    }

    MatteType wo() {
    }

    long wp() {
    }

    int wq() {
        return this.biQ;
    }

    int wr() {
    }

    AnimatableTextFrame ws() {
    }

    AnimatableTextProperties wt() {
        return this.biW;
    }

    AnimatableFloatValue wu() {
    }
}

