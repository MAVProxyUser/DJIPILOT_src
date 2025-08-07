package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path.FillType;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser.PathDataNode;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class VectorDrawableCompat extends VectorDrawableCommon {
    static class VClipPath extends VPath {
        public VClipPath() {
        }

        public VClipPath(VClipPath vectorDrawableCompat$VClipPath0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath
        public boolean qV() {
            return true;
        }
    }

    static class VFullPath extends VPath {
        private int[] aTc;
        private static final int aTd;
        ComplexColorCompat aTe;
        ComplexColorCompat aTf;
        float aTg;
        int aTh;
        float aTi;
        Paint.Cap aTj;
        Paint.Join aTk;
        float aTl;
        float mStrokeWidth;
        float mTrimPathEnd;
        float mTrimPathOffset;
        float mTrimPathStart;

        public VFullPath() {
            this.mStrokeWidth = 0.0f;
            this.aTg = 1.0f;
            this.aTh = 0;
            this.aTi = 1.0f;
            this.mTrimPathStart = 0.0f;
            this.mTrimPathEnd = 1.0f;
            this.mTrimPathOffset = 0.0f;
            this.aTj = Paint.Cap.BUTT;
            this.aTk = Paint.Join.MITER;
            this.aTl = 4.0f;
        }

        public VFullPath(VFullPath vectorDrawableCompat$VFullPath0) {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        private Paint.Cap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Paint.Cap paint$Cap0) {
        }

        private Paint.Join Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Paint.Join paint$Join0) {
            switch(v) {
                case 0: {
                    return Paint.Join.MITER;
                }
                case 1: {
                    return Paint.Join.ROUND;
                }
                case 2: {
                    return Paint.Join.BEVEL;
                }
                default: {
                    return paint$Join0;
                }
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0) {
            this.aTc = null;
            if(!TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, "pathData")) {
                return;
            }
            String s = typedArray0.getString(0);
            if(s != null) {
                this.aTs = s;
            }
            String s1 = typedArray0.getString(2);
            if(s1 != null) {
                this.aTr = PathParser.Kkkkkkkkkkkkkkkkkkkkkkkkkk(s1);
            }
            this.aTf = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, resources$Theme0, "fillColor", 1, 0);
            this.aTi = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "fillAlpha", 12, this.aTi);
            this.aTj = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "strokeLineCap", 8, -1), this.aTj);
            this.aTk = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "strokeLineJoin", 9, -1), this.aTk);
            this.aTl = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "strokeMiterLimit", 10, this.aTl);
            this.aTe = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, resources$Theme0, "strokeColor", 3, 0);
            this.aTg = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "strokeAlpha", 11, this.aTg);
            this.mStrokeWidth = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "strokeWidth", 4, this.mStrokeWidth);
            this.mTrimPathEnd = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "trimPathEnd", 6, this.mTrimPathEnd);
            this.mTrimPathOffset = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "trimPathOffset", 7, this.mTrimPathOffset);
            this.mTrimPathStart = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "trimPathStart", 5, this.mTrimPathStart);
            this.aTh = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "fillType", 13, this.aTh);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath
        public void applyTheme(Resources.Theme resources$Theme0) {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath
        public boolean canApplyTheme() {
        }

        float getFillAlpha() {
        }

        int getFillColor() {
            return this.aTf.getColor();
        }

        float getStrokeAlpha() {
        }

        int getStrokeColor() {
        }

        float getStrokeWidth() {
        }

        float getTrimPathEnd() {
            return this.mTrimPathEnd;
        }

        float getTrimPathOffset() {
        }

        float getTrimPathStart() {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject
        public boolean isStateful() {
        }

        void setFillAlpha(float f) {
        }

        void setFillColor(int v) {
            this.aTf.setColor(v);
        }

        void setStrokeAlpha(float f) {
        }

        void setStrokeColor(int v) {
        }

        void setStrokeWidth(float f) {
            this.mStrokeWidth = f;
        }

        void setTrimPathEnd(float f) {
            this.mTrimPathEnd = f;
        }

        void setTrimPathOffset(float f) {
        }

        void setTrimPathStart(float f) {
            this.mTrimPathStart = f;
        }
    }

    static class VGroup extends VObject {
        final ArrayList Df;
        private float aNj;
        private int[] aTc;
        final Matrix aTm;
        float aTn;
        private float aTo;
        final Matrix aTp;
        private String aTq;
        int mChangingConfigurations;
        private float mPivotX;
        private float mPivotY;
        private float mScaleX;
        private float mTranslateX;

        public VGroup() {
        }

        public VGroup(VGroup vectorDrawableCompat$VGroup0, ArrayMap arrayMap0) {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
            TypedArray typedArray0 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, resources$Theme0, attributeSet0, AndroidResources.aQV);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0);
            typedArray0.recycle();
        }

        public String getGroupName() {
        }

        public Matrix getLocalMatrix() {
        }

        public float getPivotX() {
            return this.mPivotX;
        }

        public float getPivotY() {
        }

        public float getRotation() {
            return this.aTn;
        }

        public float getScaleX() {
            return this.mScaleX;
        }

        public float getScaleY() {
            return this.aNj;
        }

        public float getTranslateX() {
        }

        public float getTranslateY() {
        }

        @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject
        public boolean isStateful() {
            for(int v = 0; v < this.Df.size(); ++v) {
                if(((VObject)this.Df.get(v)).isStateful()) {
                    return true;
                }
            }
            return false;
        }

        private void qW() {
        }

        public void setPivotX(float f) {
        }

        public void setPivotY(float f) {
        }

        public void setRotation(float f) {
            if(f != this.aTn) {
                this.aTn = f;
                this.qW();
            }
        }

        public void setScaleX(float f) {
            if(f != this.mScaleX) {
                this.mScaleX = f;
                this.qW();
            }
        }

        public void setScaleY(float f) {
            if(f != this.aNj) {
                this.aNj = f;
                this.qW();
            }
        }

        public void setTranslateX(float f) {
        }

        public void setTranslateY(float f) {
        }
    }

    static abstract class VObject {
        private VObject() {
        }

        VObject(androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.1 vectorDrawableCompat$10) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        public boolean isStateful() {
        }
    }

    static abstract class VPath extends VObject {
        protected PathDataNode[] aTr;
        String aTs;
        int mChangingConfigurations;

        public VPath() {
        }

        public VPath(VPath vectorDrawableCompat$VPath0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0) {
            path0.reset();
            PathDataNode[] arr_pathParser$PathDataNode = this.aTr;
            if(arr_pathParser$PathDataNode != null) {
                PathDataNode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_pathParser$PathDataNode, path0);
            }
        }

        public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode) {
            String s = " ";
            int v = 0;
            while(v < arr_pathParser$PathDataNode.length) {
                float[] arr_f = arr_pathParser$PathDataNode[v].Rl;
                String s1 = s + arr_pathParser$PathDataNode[v].Rk + ":";
                for(int v1 = 0; v1 < arr_f.length; ++v1) {
                    s1 = s1 + arr_f[v1] + ",";
                }
                ++v;
                s = s1;
            }
            return s;
        }

        public void applyTheme(Resources.Theme resources$Theme0) {
        }

        public boolean canApplyTheme() {
        }

        public void cr(int v) {
        }

        public PathDataNode[] getPathData() {
        }

        public String getPathName() {
        }

        public boolean qV() {
        }

        public void setPathData(PathDataNode[] arr_pathParser$PathDataNode) {
        }
    }

    static class VPathRenderer {
        private static final Matrix aNN;
        private PathMeasure aNP;
        float aTA;
        float aTB;
        int aTC;
        String aTD;
        Boolean aTE;
        final ArrayMap aTF;
        private final Path aTt;
        private final Matrix aTu;
        Paint aTv;
        Paint aTw;
        final VGroup aTx;
        float aTy;
        float aTz;
        private final Path fr;
        private int mChangingConfigurations;

        static {
        }

        public VPathRenderer() {
            this.aTu = new Matrix();
            this.aTy = 0.0f;
            this.aTz = 0.0f;
            this.aTA = 0.0f;
            this.aTB = 0.0f;
            this.aTC = 0xFF;
            this.aTD = null;
            this.aTE = null;
            this.aTF = new ArrayMap();
            this.aTx = new VGroup();
            this.fr = new Path();
            this.aTt = new Path();
        }

        public VPathRenderer(VPathRenderer vectorDrawableCompat$VPathRenderer0) {
            this.aTu = new Matrix();
            this.aTy = 0.0f;
            this.aTz = 0.0f;
            this.aTA = 0.0f;
            this.aTB = 0.0f;
            this.aTC = 0xFF;
            this.aTD = null;
            this.aTE = null;
            this.aTF = new ArrayMap();
            this.aTx = new VGroup(vectorDrawableCompat$VPathRenderer0.aTx, this.aTF);
            this.fr = new Path(vectorDrawableCompat$VPathRenderer0.fr);
            this.aTt = new Path(vectorDrawableCompat$VPathRenderer0.aTt);
            this.aTy = vectorDrawableCompat$VPathRenderer0.aTy;
            this.aTz = vectorDrawableCompat$VPathRenderer0.aTz;
            this.aTA = vectorDrawableCompat$VPathRenderer0.aTA;
            this.aTB = vectorDrawableCompat$VPathRenderer0.aTB;
            this.mChangingConfigurations = vectorDrawableCompat$VPathRenderer0.mChangingConfigurations;
            this.aTC = vectorDrawableCompat$VPathRenderer0.aTC;
            this.aTD = vectorDrawableCompat$VPathRenderer0.aTD;
            String s = vectorDrawableCompat$VPathRenderer0.aTD;
            if(s != null) {
                this.aTF.put(s, this);
            }
            this.aTE = vectorDrawableCompat$VPathRenderer0.aTE;
        }

        private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VGroup vectorDrawableCompat$VGroup0, Matrix matrix0, Canvas canvas0, int v, int v1, ColorFilter colorFilter0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VGroup vectorDrawableCompat$VGroup0, VPath vectorDrawableCompat$VPath0, Canvas canvas0, int v, int v1, ColorFilter colorFilter0) {
            float f = ((float)v) / this.aTA;
            float f1 = ((float)v1) / this.aTB;
            float f2 = Math.min(f, f1);
            this.aTu.set(vectorDrawableCompat$VGroup0.aTm);
            this.aTu.postScale(f, f1);
            float f3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(vectorDrawableCompat$VGroup0.aTm);
            if(f3 == 0.0f) {
                return;
            }
            vectorDrawableCompat$VPath0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fr);
            Path path0 = this.fr;
            this.aTt.reset();
            if(vectorDrawableCompat$VPath0.qV()) {
                this.aTt.addPath(path0, this.aTu);
                canvas0.clipPath(this.aTt);
                return;
            }
            if(((((VFullPath)vectorDrawableCompat$VPath0).mTrimPathStart != 0.0f)) || ((VFullPath)vectorDrawableCompat$VPath0).mTrimPathEnd != 1.0f) {
                float f4 = (((VFullPath)vectorDrawableCompat$VPath0).mTrimPathStart + ((VFullPath)vectorDrawableCompat$VPath0).mTrimPathOffset) % 1.0f;
                float f5 = (((VFullPath)vectorDrawableCompat$VPath0).mTrimPathEnd + ((VFullPath)vectorDrawableCompat$VPath0).mTrimPathOffset) % 1.0f;
                if(this.aNP == null) {
                    this.aNP = new PathMeasure();
                }
                this.aNP.setPath(this.fr, false);
                float f6 = this.aNP.getLength();
                float f7 = f4 * f6;
                float f8 = f5 * f6;
                path0.reset();
                if((f7 > f8)) {
                    this.aNP.getSegment(f7, f6, path0, true);
                    this.aNP.getSegment(0.0f, f8, path0, true);
                }
                else {
                    this.aNP.getSegment(f7, f8, path0, true);
                }
                path0.rLineTo(0.0f, 0.0f);
            }
            this.aTt.addPath(path0, this.aTu);
            if(((VFullPath)vectorDrawableCompat$VPath0).aTf.fT()) {
                ComplexColorCompat complexColorCompat0 = ((VFullPath)vectorDrawableCompat$VPath0).aTf;
                if(this.aTw == null) {
                    this.aTw = new Paint(1);
                    this.aTw.setStyle(Paint.Style.FILL);
                }
                Paint paint0 = this.aTw;
                if(complexColorCompat0.fS()) {
                    Shader shader0 = complexColorCompat0.getShader();
                    shader0.setLocalMatrix(this.aTu);
                    paint0.setShader(shader0);
                    paint0.setAlpha(Math.round(((VFullPath)vectorDrawableCompat$VPath0).aTi * 255.0f));
                }
                else {
                    paint0.setShader(null);
                    paint0.setAlpha(0xFF);
                    paint0.setColor(VectorDrawableCompat.Wwwwwwwwwwwww(complexColorCompat0.getColor(), ((VFullPath)vectorDrawableCompat$VPath0).aTi));
                }
                paint0.setColorFilter(colorFilter0);
                this.aTt.setFillType((((VFullPath)vectorDrawableCompat$VPath0).aTh == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD));
                canvas0.drawPath(this.aTt, paint0);
            }
            if(((VFullPath)vectorDrawableCompat$VPath0).aTe.fT()) {
                ComplexColorCompat complexColorCompat1 = ((VFullPath)vectorDrawableCompat$VPath0).aTe;
                if(this.aTv == null) {
                    this.aTv = new Paint(1);
                    this.aTv.setStyle(Paint.Style.STROKE);
                }
                Paint paint1 = this.aTv;
                if(((VFullPath)vectorDrawableCompat$VPath0).aTk != null) {
                    paint1.setStrokeJoin(((VFullPath)vectorDrawableCompat$VPath0).aTk);
                }
                if(((VFullPath)vectorDrawableCompat$VPath0).aTj != null) {
                    paint1.setStrokeCap(((VFullPath)vectorDrawableCompat$VPath0).aTj);
                }
                paint1.setStrokeMiter(((VFullPath)vectorDrawableCompat$VPath0).aTl);
                if(complexColorCompat1.fS()) {
                    Shader shader1 = complexColorCompat1.getShader();
                    shader1.setLocalMatrix(this.aTu);
                    paint1.setShader(shader1);
                    paint1.setAlpha(Math.round(((VFullPath)vectorDrawableCompat$VPath0).aTg * 255.0f));
                }
                else {
                    paint1.setShader(null);
                    paint1.setAlpha(0xFF);
                    paint1.setColor(VectorDrawableCompat.Wwwwwwwwwwwww(complexColorCompat1.getColor(), ((VFullPath)vectorDrawableCompat$VPath0).aTg));
                }
                paint1.setColorFilter(colorFilter0);
                paint1.setStrokeWidth(((VFullPath)vectorDrawableCompat$VPath0).mStrokeWidth * (f2 * f3));
                canvas0.drawPath(this.aTt, paint1);
            }
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, ColorFilter colorFilter0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aTx, VPathRenderer.aNN, canvas0, v, v1, colorFilter0);
        }

        public float getAlpha() {
        }

        public int getRootAlpha() {
            return this.aTC;
        }

        public boolean isStateful() {
        }

        public void setAlpha(float f) {
        }

        public void setRootAlpha(int v) {
        }
    }

    static class VectorDrawableCompatState extends Drawable.ConstantState {
        VPathRenderer aTG;
        Bitmap aTH;
        int[] aTI;
        ColorStateList aTJ;
        PorterDuff.Mode aTK;
        int aTL;
        boolean aTM;
        boolean aTN;
        Paint aTO;
        boolean fd;
        int mChangingConfigurations;
        PorterDuff.Mode mTintMode;
        ColorStateList vn;

        public VectorDrawableCompatState() {
        }

        public VectorDrawableCompatState(VectorDrawableCompatState vectorDrawableCompat$VectorDrawableCompatState0) {
        }

        public boolean Ssss(int v, int v1) {
        }

        public void Sssss(int v, int v1) {
        }

        public void Ssssss(int v, int v1) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        public Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorFilter colorFilter0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, ColorFilter colorFilter0, Rect rect0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        public boolean isStateful() {
            return this.aTG.isStateful();
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }

        public boolean qX() {
        }

        public boolean qY() {
        }

        public void qZ() {
        }
    }

    static class VectorDrawableDelegateState extends Drawable.ConstantState {
        private final Drawable.ConstantState aSx;

        public VectorDrawableDelegateState(Drawable.ConstantState drawable$ConstantState0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public boolean canApplyTheme() {
            return this.aSx.canApplyTheme();
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
            return this.aSx.getChangingConfigurations();
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0, Resources.Theme resources$Theme0) {
        }
    }

    static final String LOGTAG;
    static final PorterDuff.Mode Sy;
    private static final String aSK;
    private static final String aSL;
    private static final String aSM;
    private static final String aSN;
    private static final int aSO;
    private static final int aSP;
    private static final int aSQ;
    private static final int aSR;
    private static final int aSS;
    private static final int aST;
    private static final int aSU;
    private static final boolean aSV;
    private VectorDrawableCompatState aSW;
    private boolean aSX;
    private Drawable.ConstantState aSY;
    private final float[] aSZ;
    private final Matrix aTa;
    private final Rect aTb;
    private boolean eb;
    private ColorFilter mColorFilter;
    private PorterDuffColorFilter mTintFilter;

    static {
    }

    VectorDrawableCompat() {
    }

    VectorDrawableCompat(VectorDrawableCompatState vectorDrawableCompat$VectorDrawableCompatState0) {
    }

    Object Illlllllllllllllllll(String s) {
        return this.aSW.aTG.aTF.get(s);
    }

    void QQOOOOOOOOO(boolean z) {
        this.aSX = z;
    }

    static int Wwwwwwwwwwwww(int v, float f) {
        return v & 0xFFFFFF | ((int)(((float)Color.alpha(v)) * f)) << 24;
    }

    public static VectorDrawableCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, Resources.Theme resources$Theme0) {
        if(Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat0 = new VectorDrawableCompat();
            vectorDrawableCompat0.aSJ = ResourcesCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, v, resources$Theme0);
            vectorDrawableCompat0.aSY = new VectorDrawableDelegateState(vectorDrawableCompat0.aSJ.getConstantState());
            return vectorDrawableCompat0;
        }
        try {
            XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
            AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
        alab1:
            while(true) {
                int v1 = xmlResourceParser0.next();
                switch(v1) {
                    case 1: 
                    case 2: {
                        break alab1;
                    }
                }
            }
            if(v1 == 2) {
                return VectorDrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
            }
            throw new XmlPullParserException("No start tag found");
        }
        catch(XmlPullParserException xmlPullParserException0) {
            Log.e("VectorDrawableCompat", "parser error", xmlPullParserException0);
            return null;
        }
        catch(IOException iOException0) {
            Log.e("VectorDrawableCompat", "parser error", iOException0);
            return null;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    public static VectorDrawableCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PorterDuff.Mode porterDuff$Mode0) {
        switch(v) {
            case 3: {
                return PorterDuff.Mode.SRC_OVER;
            }
            case 5: {
                return PorterDuff.Mode.SRC_IN;
            }
            case 9: {
                return PorterDuff.Mode.SRC_ATOP;
            }
            case 14: {
                return PorterDuff.Mode.MULTIPLY;
            }
            case 15: {
                return PorterDuff.Mode.SCREEN;
            }
            case 16: {
                return PorterDuff.Mode.ADD;
            }
            default: {
                return porterDuff$Mode0;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0) throws XmlPullParserException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VGroup vectorDrawableCompat$VGroup0, int v) {
    }

    PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PorterDuffColorFilter porterDuffColorFilter0, ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0) {
        return colorStateList0 == null || porterDuff$Mode0 == null ? null : new PorterDuffColorFilter(colorStateList0.getColorForState(this.getState(), 0), porterDuff$Mode0);
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void clearColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public ColorFilter getColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if(this.aSJ != null && Build.VERSION.SDK_INT >= 24) {
            return new VectorDrawableDelegateState(this.aSJ.getConstantState());
        }
        VectorDrawableCompatState vectorDrawableCompat$VectorDrawableCompatState0 = this.aSW;
        vectorDrawableCompat$VectorDrawableCompatState0.mChangingConfigurations = this.getChangingConfigurations();
        return this.aSW;
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public Drawable getCurrent() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int getMinimumHeight() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int getMinimumWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public boolean getPadding(Rect rect0) {
        return super.getPadding(rect0);
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public int[] getState() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public Region getTransparentRegion() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0) throws XmlPullParserException, IOException {
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    @Override  // android.graphics.drawable.Drawable
    public void invalidateSelf() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if(this.aSJ != null) {
            this.aSJ.mutate();
            return this;
        }
        if(!this.eb && super.mutate() == this) {
            this.aSW = new VectorDrawableCompatState(this.aSW);
            this.eb = true;
        }
        return this;
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    public float qT() {
    }

    private boolean qU() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable0, long v) {
        if(this.aSJ != null) {
            this.aSJ.scheduleSelf(runnable0, v);
            return;
        }
        super.scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setChangingConfigurations(int v) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setFilterBitmap(boolean z) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setHotspot(float f, float f1) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon
    public boolean setState(int[] arr_v) {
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

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable0) {
    }

    class androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.1 {
    }

}

