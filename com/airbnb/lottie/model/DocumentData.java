package com.airbnb.lottie.model;

public class DocumentData {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Justification extends Enum {
        public static final enum Justification CENTER;
        public static final enum Justification LEFT_ALIGN;
        public static final enum Justification RIGHT_ALIGN;
        private static final Justification[] bgN;

        static {
        }

        private Justification(String s, int v) {
        }

        public static Justification valueOf(String s) {
        }

        public static Justification[] values() {
        }
    }

    public final String bgH;
    public final Justification bgI;
    public final int bgJ;
    public final float bgK;
    public final float bgL;
    public final boolean bgM;
    public final int color;
    public final float size;
    public final int strokeColor;
    public final float strokeWidth;
    public final String text;

    public DocumentData(String s, String s1, float f, Justification documentData$Justification0, int v, float f1, float f2, int v1, int v2, float f3, boolean z) {
    }

    @Override
    public int hashCode() {
    }
}

