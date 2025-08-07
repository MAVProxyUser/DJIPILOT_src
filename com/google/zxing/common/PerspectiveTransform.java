package com.google.zxing.common;

public final class PerspectiveTransform {
    private final float a11;
    private final float a12;
    private final float a13;
    private final float a21;
    private final float a22;
    private final float a23;
    private final float a31;
    private final float a32;
    private final float a33;

    private PerspectiveTransform(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
    }

    PerspectiveTransform buildAdjoint() {
        return new PerspectiveTransform(this.a22 * this.a33 - this.a23 * this.a32, this.a23 * this.a31 - this.a21 * this.a33, this.a21 * this.a32 - this.a22 * this.a31, this.a13 * this.a32 - this.a12 * this.a33, this.a33 * this.a11 - this.a13 * this.a31, this.a31 * this.a12 - this.a32 * this.a11, this.a12 * this.a23 - this.a13 * this.a22, this.a13 * this.a21 - this.a23 * this.a11, this.a11 * this.a22 - this.a12 * this.a21);
    }

    public static PerspectiveTransform quadrilateralToQuadrilateral(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        PerspectiveTransform perspectiveTransform0 = PerspectiveTransform.quadrilateralToSquare(f, f1, f2, f3, f4, f5, f6, f7);
        return PerspectiveTransform.squareToQuadrilateral(f8, f9, f10, f11, f12, f13, f14, f15).times(perspectiveTransform0);
    }

    public static PerspectiveTransform quadrilateralToSquare(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    public static PerspectiveTransform squareToQuadrilateral(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    PerspectiveTransform times(PerspectiveTransform perspectiveTransform0) {
    }

    public void transformPoints(float[] arr_f) {
    }

    public void transformPoints(float[] arr_f, float[] arr_f1) {
    }
}

