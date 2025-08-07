package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

public class BottomAppBarTopEdgeTreatment extends EdgeTreatment {
    private static final int ANGLE_LEFT;
    private static final int ANGLE_UP;
    private static final int ARC_HALF;
    private static final int ARC_QUARTER;
    private float cradleVerticalOffset;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f, float f1, float f2) {
    }

    float getCradleVerticalOffset() {
    }

    @Override  // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f, float f1, ShapePath shapePath0) {
        float f2 = this.fabDiameter;
        if(f2 == 0.0f) {
            shapePath0.lineTo(f, 0.0f);
            return;
        }
        float f3 = (this.fabMargin * 2.0f + f2) / 2.0f;
        float f4 = f1 * this.roundedCornerRadius;
        float f5 = f / 2.0f + this.horizontalOffset;
        float f6 = this.cradleVerticalOffset * f1 + (1.0f - f1) * f3;
        if((f6 / f3 >= 1.0f)) {
            shapePath0.lineTo(f, 0.0f);
            return;
        }
        float f7 = f3 + f4;
        float f8 = f6 + f4;
        float f9 = (float)Math.sqrt(f7 * f7 - f8 * f8);
        float f10 = f5 - f9;
        float f11 = f5 + f9;
        float f12 = (float)Math.toDegrees(Math.atan(f9 / f8));
        float f13 = f10 - f4;
        shapePath0.lineTo(f13, 0.0f);
        shapePath0.addArc(f13, 0.0f, f10 + f4, f4 * 2.0f, 270.0f, f12);
        shapePath0.addArc(f5 - f3, -f3 - f6, f5 + f3, f3 - f6, 180.0f - (90.0f - f12), (90.0f - f12) * 2.0f - 180.0f);
        shapePath0.addArc(f11 - f4, 0.0f, f11 + f4, f4 * 2.0f, 270.0f - f12, f12);
        shapePath0.lineTo(f, 0.0f);
    }

    float getFabCradleMargin() {
    }

    float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    float getFabDiameter() {
    }

    float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    void setCradleVerticalOffset(float f) {
    }

    void setFabCradleMargin(float f) {
        this.fabMargin = f;
    }

    void setFabCradleRoundedCornerRadius(float f) {
    }

    void setFabDiameter(float f) {
    }

    void setHorizontalOffset(float f) {
    }
}

