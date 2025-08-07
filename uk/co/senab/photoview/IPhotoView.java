package uk.co.senab.photoview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView.ScaleType;

public interface IPhotoView {
    public static final float nKl;
    public static final float nKm;
    public static final float nKn;
    public static final int nKo;

    void Kkkkkkkkkkkkkkkkkkkkkkkkkk(float arg1, float arg2, float arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwww(float arg1, boolean arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwww(Matrix arg1);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Matrix arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, float arg3, boolean arg4);

    boolean ewP();

    RectF getDisplayRect();

    IPhotoView getIPhotoViewImplementation();

    float getMaximumScale();

    float getMediumScale();

    float getMinimumScale();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean arg1);

    void setMaximumScale(float arg1);

    void setMediumScale(float arg1);

    void setMinimumScale(float arg1);

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener arg1);

    void setOnLongClickListener(View.OnLongClickListener arg1);

    void setOnMatrixChangeListener(OnMatrixChangedListener arg1);

    void setOnPhotoTapListener(OnPhotoTapListener arg1);

    void setOnScaleChangeListener(OnScaleChangeListener arg1);

    void setOnSingleFlingListener(OnSingleFlingListener arg1);

    void setOnViewTapListener(OnViewTapListener arg1);

    void setRotationBy(float arg1);

    void setRotationTo(float arg1);

    void setScale(float arg1);

    void setScaleType(ImageView.ScaleType arg1);

    void setZoomTransitionDuration(int arg1);

    void setZoomable(boolean arg1);
}

