package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.R.styleable;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.task.BitmapCropTask;
import com.yalantis.ucrop.util.RectUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;

public class CropImageView extends TransformImageView {
    static class WrapCropBoundsRunnable implements Runnable {
        private final WeakReference iPd;
        private final long iPe;
        private final float iPf;
        private final float iPg;
        private final float iPh;
        private final float iPi;
        private final float iPj;
        private final float iPk;
        private final boolean iPl;
        private final long mStartTime;

        public WrapCropBoundsRunnable(CropImageView cropImageView0, long v, float f, float f1, float f2, float f3, float f4, float f5, boolean z) {
        }

        @Override
        public void run() {
        }
    }

    static class ZoomImageToPosition implements Runnable {
        private final WeakReference iPd;
        private final long iPe;
        private final float iPj;
        private final float iPk;
        private final float iPm;
        private final float iPn;
        private final long mStartTime;

        public ZoomImageToPosition(CropImageView cropImageView0, long v, float f, float f1, float f2, float f3) {
        }

        @Override
        public void run() {
        }
    }

    private final Matrix Pr;
    public static final int iOQ;
    public static final int iOR;
    public static final float iOS;
    public static final float iOT;
    public static final float iOU;
    private float iOV;
    private float iOW;
    private CropBoundsChangeListener iOX;
    private Runnable iOY;
    private Runnable iOZ;
    private int iOg;
    private int iOh;
    private final RectF iOo;
    private float iPa;
    private float iPb;
    private long iPc;

    public CropImageView(Context context0) {
    }

    public CropImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CropImageView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllll(float f, float f1) {
    }

    private void Illlllllll(float f, float f1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    @Override  // com.yalantis.ucrop.view.TransformImageView
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
        float f = Math.abs(typedArray0.getFloat(styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float f1 = Math.abs(typedArray0.getFloat(styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if(f != 0.0f && f1 != 0.0f) {
            this.iOV = f / f1;
            return;
        }
        this.iOV = 0.0f;
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CropImageView cropImageView0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.CompressFormat bitmap$CompressFormat0, int v, BitmapCropCallback bitmapCropCallback0) {
        this.cqP();
        this.setImageToWrapCropBounds(false);
        RectF rectF0 = RectUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.iQe);
        float f = this.getCurrentScale();
        float f1 = this.getCurrentAngle();
        ImageState imageState0 = new ImageState(this.iOo, rectF0, f, f1);
        CropParameters cropParameters0 = new CropParameters(this.iOg, this.iOh, bitmap$CompressFormat0, v, this.getImageInputPath(), this.getImageOutputPath(), this.getExifInfo());
        new BitmapCropTask(this.getContext(), this.getViewBitmap(), imageState0, cropParameters0, bitmapCropCallback0).execute(new Void[0]);
    }

    public void cMh() {
    }

    private float[] cMi() {
        this.Pr.reset();
        float f = -this.getCurrentAngle();
        this.Pr.setRotate(f);
        float[] arr_f = Arrays.copyOf(this.iQe, this.iQe.length);
        float[] arr_f1 = RectUtils.Wwwwwwwwwww(this.iOo);
        this.Pr.mapPoints(arr_f);
        this.Pr.mapPoints(arr_f1);
        RectF rectF0 = RectUtils.Wwwwwwwwwwwwwwwwwwwwwwww(arr_f);
        RectF rectF1 = RectUtils.Wwwwwwwwwwwwwwwwwwwwwwww(arr_f1);
        float f1 = rectF0.left - rectF1.left;
        float f2 = rectF0.top - rectF1.top;
        float f3 = rectF0.right - rectF1.right;
        float f4 = rectF0.bottom - rectF1.bottom;
        float[] arr_f2 = new float[4];
        if(f1 <= 0.0f) {
            f1 = 0.0f;
        }
        arr_f2[0] = f1;
        if(f2 <= 0.0f) {
            f2 = 0.0f;
        }
        arr_f2[1] = f2;
        if(f3 >= 0.0f) {
            f3 = 0.0f;
        }
        arr_f2[2] = f3;
        if(f4 >= 0.0f) {
            f4 = 0.0f;
        }
        arr_f2[3] = f4;
        this.Pr.reset();
        float f5 = this.getCurrentAngle();
        this.Pr.setRotate(f5);
        this.Pr.mapPoints(arr_f2);
        return arr_f2;
    }

    @Override  // com.yalantis.ucrop.view.TransformImageView
    protected void cMj() {
    }

    protected boolean cMk() {
    }

    private void cMl() {
    }

    public void ck(float f) {
    }

    public void cl(float f) {
    }

    public void cm(float f) {
    }

    public void cqP() {
    }

    public CropBoundsChangeListener getCropBoundsChangeListener() {
    }

    public float getMaxScale() {
        return this.iPa;
    }

    public float getMinScale() {
    }

    public float getTargetAspectRatio() {
    }

    public void setCropBoundsChangeListener(CropBoundsChangeListener cropBoundsChangeListener0) {
        this.iOX = cropBoundsChangeListener0;
    }

    public void setCropRect(RectF rectF0) {
    }

    public void setImageToWrapCropBounds(boolean z) {
    }

    public void setImageToWrapCropBoundsAnimDuration(long v) {
    }

    public void setMaxResultImageSizeX(int v) {
    }

    public void setMaxResultImageSizeY(int v) {
    }

    public void setMaxScaleMultiplier(float f) {
        this.iOW = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            this.iOV = f;
            return;
        }
        this.iOV = f == 0.0f ? ((float)drawable0.getIntrinsicWidth()) / ((float)drawable0.getIntrinsicHeight()) : f;
        CropBoundsChangeListener cropBoundsChangeListener0 = this.iOX;
        if(cropBoundsChangeListener0 != null) {
            cropBoundsChangeListener0.cj(this.iOV);
        }
    }
}

