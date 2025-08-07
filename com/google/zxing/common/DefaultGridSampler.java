package com.google.zxing.common;

import com.google.zxing.NotFoundException;

public final class DefaultGridSampler extends GridSampler {
    @Override  // com.google.zxing.common.GridSampler
    public BitMatrix sampleGrid(BitMatrix bitMatrix0, int v, int v1, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) throws NotFoundException {
        return this.sampleGrid(bitMatrix0, v, v1, PerspectiveTransform.quadrilateralToQuadrilateral(f, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15));
    }

    @Override  // com.google.zxing.common.GridSampler
    public BitMatrix sampleGrid(BitMatrix bitMatrix0, int v, int v1, PerspectiveTransform perspectiveTransform0) throws NotFoundException {
    }
}

