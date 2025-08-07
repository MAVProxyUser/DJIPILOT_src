package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class ShapeTrimPath implements ContentModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type INDIVIDUALLY;
        public static final enum Type SIMULTANEOUSLY;
        private static final Type[] bie;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type forId(int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private final Type bfD;
    private final AnimatableFloatValue bhS;
    private final AnimatableFloatValue bic;
    private final AnimatableFloatValue bid;
    private final boolean hidden;
    private final String name;

    public ShapeTrimPath(String s, Type shapeTrimPath$Type0, AnimatableFloatValue animatableFloatValue0, AnimatableFloatValue animatableFloatValue1, AnimatableFloatValue animatableFloatValue2, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    @Override
    public String toString() {
    }

    public Type uD() {
    }

    public AnimatableFloatValue vT() {
    }

    public AnimatableFloatValue vZ() {
    }

    public AnimatableFloatValue wa() {
        return this.bic;
    }
}

