package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageView;

public class CircleImageView extends AppCompatImageView {
    private BitmapShader SD;
    private final Matrix SF;
    private int SK;
    private int SL;
    private static final Bitmap.Config bsf;
    private static final int cnA;
    private static final int cnB;
    private static final boolean cnC;
    private final RectF cnD;
    private final RectF cnE;
    private final Paint cnF;
    private final Paint cnG;
    private int cnH;
    private int cnI;
    private float cnJ;
    private float cnK;
    private boolean cnL;
    private boolean cnM;
    private boolean cnN;
    private static final ImageView.ScaleType cny;
    private static final int cnz;
    private Bitmap mBitmap;
    private ColorFilter mColorFilter;

    static {
    }

    public CircleImageView(Context context0) {
    }

    public CircleImageView(Context context0, AttributeSet attributeSet0) {
    }

    public CircleImageView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private Bitmap Kkkkkkkkkk(Drawable drawable0) {
    }

    public boolean SS() {
        return this.cnN;
    }

    private void ST() {
    }

    public int getBorderColor() {
    }

    public int getBorderWidth() {
    }

    @Override  // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
    }

    private void init() {
    }

    @Override  // android.widget.ImageView
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
    }

    public void setBorderColor(int v) {
    }

    public void setBorderColorResource(int v) {
    }

    public void setBorderOverlay(boolean z) {
    }

    public void setBorderWidth(int v) {
        if(v == this.cnI) {
            return;
        }
        this.cnI = v;
        this.setup();
    }

    @Override  // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageBitmap(Bitmap bitmap0) {
        super.setImageBitmap(bitmap0);
        this.mBitmap = bitmap0;
        this.setup();
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageDrawable(Drawable drawable0) {
        super.setImageDrawable(drawable0);
        this.mBitmap = this.Kkkkkkkkkk(drawable0);
        this.setup();
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageResource(int v) {
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageURI(Uri uri0) {
        super.setImageURI(uri0);
        this.mBitmap = this.Kkkkkkkkkk(this.getDrawable());
        this.setup();
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    private void setup() {
    }
}

