package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.FastBitmapDrawable;
import com.yalantis.ucrop.util.RectUtils;

public class TransformImageView extends ImageView {
    public interface TransformImageListener {
        void U(float arg1);

        void Wwwwwwwwwwwwwwwwwwww(Exception arg1);

        void cLM();

        void ci(float arg1);
    }

    private static final String TAG;
    private final float[] aQu;
    private String iOi;
    private String iOj;
    private ExifInfo iOk;
    protected int iPO;
    protected int iPP;
    private static final int iQb;
    private static final int iQc;
    private static final int iQd;
    protected final float[] iQe;
    protected final float[] iQf;
    protected Matrix iQg;
    protected TransformImageListener iQh;
    private float[] iQi;
    private float[] iQj;
    protected boolean iQk;
    protected boolean iQl;
    private int iQm;

    public TransformImageView(Context context0) {
    }

    public TransformImageView(Context context0, AttributeSet attributeSet0) {
    }

    public TransformImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.iQe = new float[8];
        this.iQf = new float[2];
        this.aQu = new float[9];
        this.iQg = new Matrix();
        this.iQk = false;
        this.iQl = false;
        this.iQm = 0;
        this.init();
    }

    public void Illlll(float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        if(f != 0.0f) {
            this.iQg.postRotate(f, f1, f2);
            this.setImageMatrix(this.iQg);
            TransformImageListener transformImageView$TransformImageListener0 = this.iQh;
            if(transformImageView$TransformImageListener0 != null) {
                transformImageView$TransformImageListener0.ci(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.iQg));
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, Uri uri1) throws Exception {

        class com.yalantis.ucrop.view.TransformImageView.1 implements BitmapLoadCallback {
            final TransformImageView iQn;

            com.yalantis.ucrop.view.TransformImageView.1() {
                TransformImageView.this = transformImageView0;
                super();
            }

            @Override  // com.yalantis.ucrop.callback.BitmapLoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, ExifInfo exifInfo0, String s, String s1) {
            }

            @Override  // com.yalantis.ucrop.callback.BitmapLoadCallback
            public void onFailure(Exception exception0) {
            }
        }

    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransformImageView transformImageView0, String s) {
        transformImageView0.iOj = s;
        return s;
    }

    static ExifInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransformImageView transformImageView0, ExifInfo exifInfo0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransformImageView transformImageView0, String s) {
        transformImageView0.iOi = s;
        return s;
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Matrix matrix0) {
    }

    protected void cMj() {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            return;
        }
        float f = (float)drawable0.getIntrinsicWidth();
        float f1 = (float)drawable0.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", ((int)f), ((int)f1)));
        RectF rectF0 = new RectF(0.0f, 0.0f, f, f1);
        this.iQi = RectUtils.Wwwwwwwwwww(rectF0);
        this.iQj = RectUtils.Wwwwwwwwww(rectF0);
        this.iQl = true;
        TransformImageListener transformImageView$TransformImageListener0 = this.iQh;
        if(transformImageView$TransformImageListener0 != null) {
            transformImageView$TransformImageListener0.cLM();
        }
    }

    private void cMr() {
    }

    public float getCurrentAngle() {
    }

    public float getCurrentScale() {
    }

    public ExifInfo getExifInfo() {
    }

    public String getImageInputPath() {
    }

    public String getImageOutputPath() {
    }

    public int getMaxBitmapSize() {
    }

    public Bitmap getViewBitmap() {
        return this.getDrawable() == null || !(this.getDrawable() instanceof FastBitmapDrawable) ? null : ((FastBitmapDrawable)this.getDrawable()).getBitmap();
    }

    protected void init() {
        this.setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap0) {
    }

    @Override  // android.widget.ImageView
    public void setImageMatrix(Matrix matrix0) {
    }

    public void setMaxBitmapSize(int v) {
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    public void setTransformImageListener(TransformImageListener transformImageView$TransformImageListener0) {
    }
}

