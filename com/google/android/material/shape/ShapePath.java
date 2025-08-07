package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

public class ShapePath {
    public static class PathArcOperation extends PathOperation {
        public float bottom;
        public float left;
        private static final RectF rectF;
        public float right;
        public float startAngle;
        public float sweepAngle;
        public float top;

        static {
            PathArcOperation.rectF = new RectF();
        }

        public PathArcOperation(float f, float f1, float f2, float f3) {
        }

        @Override  // com.google.android.material.shape.ShapePath$PathOperation
        public void applyToPath(Matrix matrix0, Path path0) {
        }
    }

    public static class PathLineOperation extends PathOperation {
        private float x;
        private float y;

        static float access$002(PathLineOperation shapePath$PathLineOperation0, float f) {
        }

        static float access$102(PathLineOperation shapePath$PathLineOperation0, float f) {
            shapePath$PathLineOperation0.y = f;
            return f;
        }

        @Override  // com.google.android.material.shape.ShapePath$PathOperation
        public void applyToPath(Matrix matrix0, Path path0) {
        }
    }

    public static abstract class PathOperation {
        protected final Matrix matrix;

        public abstract void applyToPath(Matrix arg1, Path arg2);
    }

    public static class PathQuadOperation extends PathOperation {
        public float controlX;
        public float controlY;
        public float endX;
        public float endY;

        @Override  // com.google.android.material.shape.ShapePath$PathOperation
        public void applyToPath(Matrix matrix0, Path path0) {
            Matrix matrix1 = this.matrix;
            matrix0.invert(matrix1);
            path0.transform(matrix1);
            path0.quadTo(this.controlX, this.controlY, this.endX, this.endY);
            path0.transform(matrix0);
        }
    }

    public float endX;
    public float endY;
    private final List operations;
    public float startX;
    public float startY;

    public ShapePath() {
    }

    public ShapePath(float f, float f1) {
        this.operations = new ArrayList();
        this.reset(f, f1);
    }

    public void addArc(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    public void applyToPath(Matrix matrix0, Path path0) {
        int v = this.operations.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((PathOperation)this.operations.get(v1)).applyToPath(matrix0, path0);
        }
    }

    public void lineTo(float f, float f1) {
    }

    public void quadToPoint(float f, float f1, float f2, float f3) {
        PathQuadOperation shapePath$PathQuadOperation0 = new PathQuadOperation();
        shapePath$PathQuadOperation0.controlX = f;
        shapePath$PathQuadOperation0.controlY = f1;
        shapePath$PathQuadOperation0.endX = f2;
        shapePath$PathQuadOperation0.endY = f3;
        this.operations.add(shapePath$PathQuadOperation0);
        this.endX = f2;
        this.endY = f3;
    }

    public void reset(float f, float f1) {
    }
}

