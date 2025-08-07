package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;

public class ArcMotion extends PathMotion {
    private static final float aLV;
    private static final float aLW;
    private static final float aLX;
    private float aLY;
    private float aLZ;
    private float aMa;
    private float aMb;
    private float aMc;
    private float aMd;

    static {
    }

    public ArcMotion() {
    }

    public ArcMotion(Context context0, AttributeSet attributeSet0) {
    }

    private static float Illlllllllllll(float f) {
    }

    public float getMaximumAngle() {
    }

    public float getMinimumHorizontalAngle() {
    }

    public float getMinimumVerticalAngle() {
    }

    @Override  // androidx.transition.PathMotion
    public Path getPath(float f, float f1, float f2, float f3) {
    }

    public void setMaximumAngle(float f) {
        this.aMa = f;
        this.aMd = ArcMotion.Illlllllllllll(f);
    }

    public void setMinimumHorizontalAngle(float f) {
    }

    public void setMinimumVerticalAngle(float f) {
    }
}

