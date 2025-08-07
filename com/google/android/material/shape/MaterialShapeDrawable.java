package com.google.android.material.shape;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.TintAwareDrawable;

public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable {
    private int alpha;
    private final ShapePath[] cornerPaths;
    private final Matrix[] cornerTransforms;
    private final Matrix[] edgeTransforms;
    private float interpolation;
    private final Matrix matrix;
    private final Paint paint;
    private Paint.Style paintStyle;
    private final Path path;
    private final PointF pointF;
    private float scale;
    private final float[] scratch;
    private final float[] scratch2;
    private final Region scratchRegion;
    private int shadowColor;
    private int shadowElevation;
    private boolean shadowEnabled;
    private int shadowRadius;
    private final ShapePath shapePath;
    private ShapePathModel shapedViewModel;
    private float strokeWidth;
    private PorterDuffColorFilter tintFilter;
    private ColorStateList tintList;
    private PorterDuff.Mode tintMode;
    private final Region transparentRegion;
    private boolean useTintColorForShadow;

    public MaterialShapeDrawable() {
    }

    public MaterialShapeDrawable(ShapePathModel shapePathModel0) {
        this.paint = new Paint();
        this.cornerTransforms = new Matrix[4];
        this.edgeTransforms = new Matrix[4];
        this.cornerPaths = new ShapePath[4];
        this.matrix = new Matrix();
        this.path = new Path();
        this.pointF = new PointF();
        this.shapePath = new ShapePath();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        this.scratch = new float[2];
        this.scratch2 = new float[2];
        this.shapedViewModel = null;
        this.shadowEnabled = false;
        this.useTintColorForShadow = false;
        this.interpolation = 1.0f;
        this.shadowColor = 0xFF000000;
        this.shadowElevation = 5;
        this.shadowRadius = 10;
        this.alpha = 0xFF;
        this.scale = 1.0f;
        this.strokeWidth = 0.0f;
        this.paintStyle = Paint.Style.FILL_AND_STROKE;
        this.tintMode = PorterDuff.Mode.SRC_IN;
        this.tintList = null;
        this.shapedViewModel = shapePathModel0;
        for(int v = 0; v < 4; ++v) {
            this.cornerTransforms[v] = new Matrix();
            this.edgeTransforms[v] = new Matrix();
            this.cornerPaths[v] = new ShapePath();
        }
    }

    private float angleOfCorner(int v, int v1, int v2) {
        this.getCoordinatesOfCorner((v + 3) % 4, v1, v2, this.pointF);
        float f = this.pointF.x;
        float f1 = this.pointF.y;
        this.getCoordinatesOfCorner((v + 1) % 4, v1, v2, this.pointF);
        float f2 = this.pointF.x;
        float f3 = this.pointF.y;
        this.getCoordinatesOfCorner(v, v1, v2, this.pointF);
        float f4 = ((float)Math.atan2(f1 - this.pointF.y, f - this.pointF.x)) - ((float)Math.atan2(f3 - this.pointF.y, f2 - this.pointF.x));
        return f4 < 0.0f ? ((float)(((double)f4) + 6.283185)) : f4;
    }

    private float angleOfEdge(int v, int v1, int v2) {
    }

    private void appendCornerPath(int v, Path path0) {
    }

    private void appendEdgePath(int v, Path path0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    private void getCoordinatesOfCorner(int v, int v1, int v2, PointF pointF0) {
        switch(v) {
            case 1: {
                pointF0.set(((float)v1), 0.0f);
                return;
            }
            case 2: {
                pointF0.set(((float)v1), ((float)v2));
                return;
            }
            case 3: {
                pointF0.set(0.0f, ((float)v2));
                return;
            }
            default: {
                pointF0.set(0.0f, 0.0f);
                return;
            }
        }
    }

    private CornerTreatment getCornerTreatmentForIndex(int v) {
    }

    private EdgeTreatment getEdgeTreatmentForIndex(int v) {
    }

    public float getInterpolation() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public Paint.Style getPaintStyle() {
    }

    private void getPath(int v, int v1, Path path0) {
    }

    public void getPathForSize(int v, int v1, Path path0) {
        path0.rewind();
        if(this.shapedViewModel == null) {
            return;
        }
        for(int v3 = 0; v3 < 4; ++v3) {
            this.setCornerPathAndTransform(v3, v, v1);
            this.setEdgeTransform(v3, v, v1);
        }
        for(int v2 = 0; v2 < 4; ++v2) {
            this.appendCornerPath(v2, path0);
            this.appendEdgePath(v2, path0);
        }
        path0.close();
    }

    public float getScale() {
    }

    public int getShadowElevation() {
    }

    public int getShadowRadius() {
        return this.shadowRadius;
    }

    public ShapePathModel getShapedViewModel() {
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public ColorStateList getTintList() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect rect0 = this.getBounds();
        this.transparentRegion.set(rect0);
        this.getPath(rect0.width(), rect0.height(), this.path);
        this.scratchRegion.setPath(this.path, this.transparentRegion);
        this.transparentRegion.op(this.scratchRegion, Region.Op.DIFFERENCE);
        return this.transparentRegion;
    }

    public boolean isPointInTransparentRegion(int v, int v1) {
    }

    public boolean isShadowEnabled() {
    }

    private static int modulateAlpha(int v, int v1) {
        return v * (v1 + (v1 >>> 7)) >>> 8;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    private void setCornerPathAndTransform(int v, int v1, int v2) {
        this.getCoordinatesOfCorner(v, v1, v2, this.pointF);
        this.getCornerTreatmentForIndex(v).getCornerPath(this.angleOfCorner(v, v1, v2), this.interpolation, this.cornerPaths[v]);
        float f = this.angleOfEdge((v + 3) % 4, v1, v2) + 1.570796f;
        this.cornerTransforms[v].reset();
        this.cornerTransforms[v].setTranslate(this.pointF.x, this.pointF.y);
        this.cornerTransforms[v].preRotate(((float)Math.toDegrees(f)));
    }

    private void setEdgeTransform(int v, int v1, int v2) {
    }

    public void setInterpolation(float f) {
    }

    public void setPaintStyle(Paint.Style paint$Style0) {
    }

    public void setScale(float f) {
    }

    public void setShadowColor(int v) {
    }

    public void setShadowElevation(int v) {
    }

    public void setShadowEnabled(boolean z) {
    }

    public void setShadowRadius(int v) {
    }

    public void setShapedViewModel(ShapePathModel shapePathModel0) {
    }

    public void setStrokeWidth(float f) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int v) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setUseTintColorForShadow(boolean z) {
    }

    private void updateTintFilter() {
        ColorStateList colorStateList0 = this.tintList;
        if(colorStateList0 != null && this.tintMode != null) {
            int v = colorStateList0.getColorForState(this.getState(), 0);
            this.tintFilter = new PorterDuffColorFilter(v, this.tintMode);
            if(this.useTintColorForShadow) {
                this.shadowColor = v;
            }
            return;
        }
        this.tintFilter = null;
    }
}

