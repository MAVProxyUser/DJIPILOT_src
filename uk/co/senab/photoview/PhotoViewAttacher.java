package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import java.lang.ref.WeakReference;
import uk.co.senab.photoview.gestures.OnGestureListener;
import uk.co.senab.photoview.log.LogManager;
import uk.co.senab.photoview.scrollerproxy.ScrollerProxy;

public class PhotoViewAttacher implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, IPhotoView, OnGestureListener {
    class AnimatedZoomRunnable implements Runnable {
        private final long mStartTime;
        final PhotoViewAttacher nKS;
        private final float nKT;
        private final float nKU;
        private final float nKV;
        private final float nKW;

        public AnimatedZoomRunnable(PhotoViewAttacher photoViewAttacher0, float f, float f1, float f2, float f3) {
        }

        private float exa() {
        }

        @Override
        public void run() {
            ImageView imageView0 = this.nKS.ewQ();
            if(imageView0 == null) {
                return;
            }
            float f = this.exa();
            float f1 = this.nKS.getScale();
            this.nKS.Kkkkkkkkkkkkkkkkkkkkkkkk((this.nKV + (this.nKW - this.nKV) * f) / f1, this.nKT, this.nKU);
            if((f < 1.0f)) {
                Compat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView0, this);
            }
        }
    }

    class FlingRunnable implements Runnable {
        private int itk;
        final PhotoViewAttacher nKS;
        private final ScrollerProxy nKX;
        private int nKY;

        public FlingRunnable(PhotoViewAttacher photoViewAttacher0, Context context0) {
        }

        public void Kkkkkkkkkkkk(int v, int v1, int v2, int v3) {
        }

        public void ewU() {
            if(PhotoViewAttacher.ewZ()) {
                LogManager.exc().d("PhotoViewAttacher", "Cancel Fling");
            }
            this.nKX.forceFinished(true);
        }

        @Override
        public void run() {
        }
    }

    public interface OnMatrixChangedListener {
        void Wwwwwwwww(RectF arg1);
    }

    public interface OnPhotoTapListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, float arg2, float arg3);

        void bAP();
    }

    public interface OnScaleChangeListener {
        void Kkkkkkkkkkkkkkkkkkkkkkk(float arg1, float arg2, float arg3);
    }

    public interface OnSingleFlingListener {
        boolean onFling(MotionEvent arg1, MotionEvent arg2, float arg3, float arg4);
    }

    public interface OnViewTapListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, float arg2, float arg3);
    }

    private static final boolean DEBUG;
    private static final int EDGE_LEFT;
    private static final int EDGE_RIGHT;
    private static final String LOG_TAG;
    private View.OnLongClickListener Xd;
    private final float[] aQu;
    private GestureDetector dDe;
    private float iPa;
    private float iPb;
    private Interpolator mInterpolator;
    private final Matrix nKA;
    private final Matrix nKB;
    private final Matrix nKC;
    private final RectF nKD;
    private OnMatrixChangedListener nKE;
    private OnPhotoTapListener nKF;
    private OnViewTapListener nKG;
    private OnScaleChangeListener nKH;
    private OnSingleFlingListener nKI;
    private int nKJ;
    private int nKK;
    private int nKL;
    private int nKM;
    private FlingRunnable nKN;
    private int nKO;
    private float nKP;
    private boolean nKQ;
    private ImageView.ScaleType nKR;
    private int nKr;
    private static final int nKs;
    private static final int nKt;
    private static int nKu;
    private float nKv;
    private boolean nKw;
    private boolean nKx;
    private WeakReference nKy;
    private uk.co.senab.photoview.gestures.GestureDetector nKz;

    static {
    }

    PhotoViewAttacher(ImageView imageView0) {
    }

    private PhotoViewAttacher(ImageView imageView0, boolean z) {

        class uk.co.senab.photoview.PhotoViewAttacher.1 extends GestureDetector.SimpleOnGestureListener {
            final PhotoViewAttacher nKS;

            uk.co.senab.photoview.PhotoViewAttacher.1(PhotoViewAttacher photoViewAttacher0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                if(PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKS) != null) {
                    if((this.nKS.getScale() > 1.0f)) {
                        return false;
                    }
                    return MotionEventCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0) > PhotoViewAttacher.cVJ() || MotionEventCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent1) > PhotoViewAttacher.cVJ() ? false : PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKS).onFling(motionEvent0, motionEvent1, f, f1);
                }
                return false;
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public void onLongPress(MotionEvent motionEvent0) {
                if(PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKS) != null) {
                    PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKS).onLongClick(this.nKS.ewQ());
                }
            }
        }

    }

    private void Illllllllllllllllllllllllll(Drawable drawable0) {
        ImageView imageView0 = this.ewQ();
        if(imageView0 != null && drawable0 != null) {
            float f = (float)this.Wwwwwwwwwwwwwwwwwww(imageView0);
            float f1 = (float)this.Wwwwwwwwwwwwwwwwww(imageView0);
            int v = drawable0.getIntrinsicWidth();
            int v1 = drawable0.getIntrinsicHeight();
            this.nKA.reset();
            float f2 = f / ((float)v);
            float f3 = f1 / ((float)v1);
            if(this.nKR == ImageView.ScaleType.CENTER) {
                this.nKA.postTranslate((f - ((float)v)) / 2.0f, (f1 - ((float)v1)) / 2.0f);
            }
            else if(this.nKR == ImageView.ScaleType.CENTER_CROP) {
                float f4 = Math.max(f2, f3);
                this.nKA.postScale(f4, f4);
                this.nKA.postTranslate((f - ((float)v) * f4) / 2.0f, (f1 - ((float)v1) * f4) / 2.0f);
            }
            else if(this.nKR == ImageView.ScaleType.CENTER_INSIDE) {
                float f5 = Math.min(1.0f, Math.min(f2, f3));
                this.nKA.postScale(f5, f5);
                this.nKA.postTranslate((f - ((float)v) * f5) / 2.0f, (f1 - ((float)v1) * f5) / 2.0f);
            }
            else {
                RectF rectF0 = new RectF(0.0f, 0.0f, ((float)v), ((float)v1));
                RectF rectF1 = new RectF(0.0f, 0.0f, f, f1);
                if(((int)this.nKP) % 180 != 0) {
                    rectF0 = new RectF(0.0f, 0.0f, ((float)v1), ((float)v));
                }
                switch(uk.co.senab.photoview.PhotoViewAttacher.2.aMO[this.nKR.ordinal()]) {
                    case 2: {
                        this.nKA.setRectToRect(rectF0, rectF1, Matrix.ScaleToFit.START);
                        break;
                    }
                    case 3: {
                        this.nKA.setRectToRect(rectF0, rectF1, Matrix.ScaleToFit.END);
                        break;
                    }
                    case 4: {
                        this.nKA.setRectToRect(rectF0, rectF1, Matrix.ScaleToFit.CENTER);
                        break;
                    }
                    case 5: {
                        this.nKA.setRectToRect(rectF0, rectF1, Matrix.ScaleToFit.FILL);
                    }
                }
            }
            this.ewY();
        }
    }

    @Override  // uk.co.senab.photoview.gestures.OnGestureListener
    public void Kkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1, float f2) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1, float f2) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1, float f2) {
    }

    @Override  // uk.co.senab.photoview.gestures.OnGestureListener
    public void Sss(float f, float f1) {
    }

    @Override  // uk.co.senab.photoview.gestures.OnGestureListener
    public void Wwwwwwww(float f, float f1, float f2, float f3) {
        if(PhotoViewAttacher.DEBUG) {
            LogManager.exc().d("PhotoViewAttacher", "onFling. sX: " + f + " sY: " + f1 + " Vx: " + f2 + " Vy: " + f3);
        }
        ImageView imageView0 = this.ewQ();
        this.nKN = new FlingRunnable(this, imageView0.getContext());
        this.nKN.Kkkkkkkkkkkk(this.Wwwwwwwwwwwwwwwwwww(imageView0), this.Wwwwwwwwwwwwwwwwww(imageView0), ((int)f2), ((int)f3));
        imageView0.post(this.nKN);
    }

    private int Wwwwwwwwwwwwwwwwww(ImageView imageView0) {
        return imageView0 == null ? 0 : imageView0.getHeight() - imageView0.getPaddingTop() - imageView0.getPaddingBottom();
    }

    private int Wwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
        ImageView imageView0 = this.ewQ();
        if(imageView0 != null) {
            this.ewW();
            imageView0.setImageMatrix(matrix0);
            if(this.nKE != null) {
                RectF rectF0 = this.Wwwwwwwwwwwwwwwwwwwwwww(matrix0);
                if(rectF0 != null) {
                    this.nKE.Wwwwwwwww(rectF0);
                }
            }
        }
    }

    private RectF Wwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
    }

    static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
        return photoViewAttacher0.nKC;
    }

    static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    static OnSingleFlingListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0, int v) {
    }

    static View.OnLongClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0, Matrix matrix0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView.ScaleType imageView$ScaleType0) {
        if(imageView$ScaleType0 == null) {
            return false;
        }
        if(uk.co.senab.photoview.PhotoViewAttacher.2.aMO[imageView$ScaleType0.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(imageView$ScaleType0.name() + " is not supported in PhotoView");
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, boolean z) {
    }

    static int cVJ() {
    }

    public void cleanup() {
        WeakReference weakReference0 = this.nKy;
        if(weakReference0 == null) {
            return;
        }
        ImageView imageView0 = (ImageView)weakReference0.get();
        if(imageView0 != null) {
            ViewTreeObserver viewTreeObserver0 = imageView0.getViewTreeObserver();
            if(viewTreeObserver0 != null && (viewTreeObserver0.isAlive())) {
                viewTreeObserver0.removeGlobalOnLayoutListener(this);
            }
            imageView0.setOnTouchListener(null);
            this.ewU();
        }
        GestureDetector gestureDetector0 = this.dDe;
        if(gestureDetector0 != null) {
            gestureDetector0.setOnDoubleTapListener(null);
        }
        this.nKE = null;
        this.nKF = null;
        this.nKG = null;
        this.nKy = null;
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public boolean ewP() {
    }

    public ImageView ewQ() {
    }

    OnPhotoTapListener ewR() {
        return this.nKF;
    }

    OnViewTapListener ewS() {
    }

    private Matrix ewT() {
        this.nKB.set(this.nKA);
        this.nKB.postConcat(this.nKC);
        return this.nKB;
    }

    private void ewU() {
    }

    private void ewV() {
    }

    private void ewW() {
    }

    private boolean ewX() {
    }

    private void ewY() {
    }

    static boolean ewZ() {
        return PhotoViewAttacher.DEBUG;
    }

    public void fk(float f) {
        this.nKP = f % 360.0f;
        this.update();
        this.setRotationBy(this.nKP);
        this.ewV();
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public IPhotoView getIPhotoViewImplementation() {
        return this;
    }

    public Matrix getImageMatrix() {
        return this.nKB;
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMaximumScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMediumScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getMinimumScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public float getScale() {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
        return this.nKR;
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.nKw = z;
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

    @Override  // uk.co.senab.photoview.IPhotoView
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
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setScale(float f) {
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
        if((PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView$ScaleType0)) && imageView$ScaleType0 != this.nKR) {
            this.nKR = imageView$ScaleType0;
            this.update();
        }
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int v) {
        if(v < 0) {
            v = 200;
        }
        this.nKr = v;
    }

    @Override  // uk.co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
    }

    public void update() {
        ImageView imageView0 = this.ewQ();
        if(imageView0 != null) {
            if(this.nKQ) {
                PhotoViewAttacher.Wwwwwwwwwwwwwwwwwwww(imageView0);
                this.Illllllllllllllllllllllllll(imageView0.getDrawable());
                return;
            }
            this.ewY();
        }
    }

    class uk.co.senab.photoview.PhotoViewAttacher.2 {
        static final int[] aMO;

        static {
            uk.co.senab.photoview.PhotoViewAttacher.2.aMO = new int[ImageView.ScaleType.values().length];
            try {
                uk.co.senab.photoview.PhotoViewAttacher.2.aMO[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                uk.co.senab.photoview.PhotoViewAttacher.2.aMO[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                uk.co.senab.photoview.PhotoViewAttacher.2.aMO[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                uk.co.senab.photoview.PhotoViewAttacher.2.aMO[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                uk.co.senab.photoview.PhotoViewAttacher.2.aMO[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

