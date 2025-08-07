package androidx.transition;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.util.AttributeSet;

public class PatternPathMotion extends PathMotion {
    private final Matrix Pr;
    private Path aNU;
    private final Path aNV;

    public PatternPathMotion() {
        this.aNV = new Path();
        this.Pr = new Matrix();
        this.aNV.lineTo(1.0f, 0.0f);
        this.aNU = this.aNV;
    }

    public PatternPathMotion(Context context0, AttributeSet attributeSet0) {
    }

    public PatternPathMotion(Path path0) {
    }

    private static float Wwwwwwwwww(float f, float f1) {
    }

    @Override  // androidx.transition.PathMotion
    public Path getPath(float f, float f1, float f2, float f3) {
    }

    public Path getPatternPath() {
    }

    public void setPatternPath(Path path0) {
    }
}

