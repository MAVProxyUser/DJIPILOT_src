package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;

public class Mask {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MaskMode extends Enum {
        public static final enum MaskMode MASK_MODE_ADD;
        public static final enum MaskMode MASK_MODE_INTERSECT;
        public static final enum MaskMode MASK_MODE_NONE;
        public static final enum MaskMode MASK_MODE_SUBTRACT;
        private static final MaskMode[] bhH;

        static {
            MaskMode.MASK_MODE_ADD = new MaskMode("MASK_MODE_ADD", 0);
            MaskMode.MASK_MODE_SUBTRACT = new MaskMode("MASK_MODE_SUBTRACT", 1);
            MaskMode.MASK_MODE_INTERSECT = new MaskMode("MASK_MODE_INTERSECT", 2);
            MaskMode.MASK_MODE_NONE = new MaskMode("MASK_MODE_NONE", 3);
            MaskMode.bhH = new MaskMode[]{MaskMode.MASK_MODE_ADD, MaskMode.MASK_MODE_SUBTRACT, MaskMode.MASK_MODE_INTERSECT, MaskMode.MASK_MODE_NONE};
        }

        private MaskMode(String s, int v) {
        }

        public static MaskMode valueOf(String s) {
            return (MaskMode)Enum.valueOf(MaskMode.class, s);
        }

        public static MaskMode[] values() {
            return (MaskMode[])MaskMode.bhH.clone();
        }
    }

    private final MaskMode bhE;
    private final AnimatableShapeValue bhF;
    private final boolean bhG;
    private final AnimatableIntegerValue bhi;

    public Mask(MaskMode mask$MaskMode0, AnimatableShapeValue animatableShapeValue0, AnimatableIntegerValue animatableIntegerValue0, boolean z) {
    }

    public MaskMode vH() {
    }

    public AnimatableShapeValue vI() {
    }

    public boolean vJ() {
    }

    public AnimatableIntegerValue vn() {
    }
}

