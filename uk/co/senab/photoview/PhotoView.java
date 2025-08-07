package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;

public class PhotoView extends ImageView implements IPhotoView {
    private PhotoViewAttacher nKp;
    private ImageView.ScaleType nKq;

    public PhotoView(Context context0) {
    }

    public PhotoView(Context context0, AttributeSet attributeSet0) {
    }

    public PhotoView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1, float f2) {
        this.nKp.Kkkkkkkkkkkkkkkkkkkkkkkkkk(f, f1, f2);
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
        return this.nKp.Wwwwwwwwwwwwwwwwwwwwwwwwww(matrix0);
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, boolean z) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public boolean ewP() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public IPhotoView getIPhotoViewImplementation() {
    }

    @Override  // android.widget.ImageView
    public Matrix getImageMatrix() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMaximumScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMediumScale() {
        return this.nKp.getMediumScale();
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMinimumScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getScale() {
    }

    @Override  // android.widget.ImageView, uk.co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
        return this.nKp.getVisibleRectangleBitmap();
    }

    protected void init() {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.nKp.setAllowParentInterceptOnEdge(z);
    }

    @Override  // android.widget.ImageView
    protected boolean setFrame(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
    }

    @Override  // android.widget.ImageView
    public void setImageURI(Uri uri0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setMaximumScale(float f) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setMediumScale(float f) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setMinimumScale(float f) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener gestureDetector$OnDoubleTapListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView, android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnMatrixChangeListener(OnMatrixChangedListener photoViewAttacher$OnMatrixChangedListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnPhotoTapListener(OnPhotoTapListener photoViewAttacher$OnPhotoTapListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnScaleChangeListener(OnScaleChangeListener photoViewAttacher$OnScaleChangeListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnSingleFlingListener(OnSingleFlingListener photoViewAttacher$OnSingleFlingListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setOnViewTapListener(OnViewTapListener photoViewAttacher$OnViewTapListener0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setRotationBy(float f) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setRotationTo(float f) {
        this.nKp.setRotationTo(f);
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setScale(float f) {
    }

    @Override  // android.widget.ImageView, uk.co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int v) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
    }
}

