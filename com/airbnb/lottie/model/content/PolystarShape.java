package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class PolystarShape implements ContentModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type POLYGON;
        public static final enum Type STAR;
        private static final Type[] bhP;
        private final int value;

        static {
        }

        private Type(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public static Type forValue(int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private final Type bfp;
    private final AnimatableFloatValue bhK;
    private final AnimatableFloatValue bhL;
    private final AnimatableFloatValue bhM;
    private final AnimatableFloatValue bhN;
    private final AnimatableFloatValue bhO;
    private final AnimatableValue bhf;
    private final AnimatableFloatValue bhh;
    private final boolean hidden;
    private final String name;

    public PolystarShape(String s, Type polystarShape$Type0, AnimatableFloatValue animatableFloatValue0, AnimatableValue animatableValue0, AnimatableFloatValue animatableFloatValue1, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    public Type vL() {
    }

    public AnimatableFloatValue vM() {
    }

    public AnimatableFloatValue vN() {
    }

    public AnimatableFloatValue vO() {
        return this.bhM;
    }

    public AnimatableFloatValue vP() {
    }

    public AnimatableFloatValue vQ() {
    }

    public AnimatableValue vk() {
    }

    public AnimatableFloatValue vm() {
    }
}

