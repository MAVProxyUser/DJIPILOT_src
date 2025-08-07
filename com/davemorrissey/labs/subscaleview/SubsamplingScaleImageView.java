package com.davemorrissey.labs.subscaleview;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnLongClickListener;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;

public class SubsamplingScaleImageView extends View {
    static class Anim {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private PointF sCenterEnd;
        private PointF sCenterEndRequested;
        private PointF sCenterStart;
        private float scaleEnd;
        private float scaleStart;
        private long time;
        private PointF vFocusEnd;
        private PointF vFocusStart;

        private Anim() {
        }

        Anim(com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        static boolean access$2700(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.interruptible;
        }

        static boolean access$2702(Anim subsamplingScaleImageView$Anim0, boolean z) {
            subsamplingScaleImageView$Anim0.interruptible = z;
            return z;
        }

        static OnAnimationEventListener access$2800(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.listener;
        }

        static OnAnimationEventListener access$2802(Anim subsamplingScaleImageView$Anim0, OnAnimationEventListener subsamplingScaleImageView$OnAnimationEventListener0) {
        }

        static PointF access$3100(Anim subsamplingScaleImageView$Anim0) {
        }

        static PointF access$3102(Anim subsamplingScaleImageView$Anim0, PointF pointF0) {
        }

        static long access$3200(Anim subsamplingScaleImageView$Anim0) {
        }

        static long access$3202(Anim subsamplingScaleImageView$Anim0, long v) {
        }

        static long access$3300(Anim subsamplingScaleImageView$Anim0) {
        }

        static long access$3302(Anim subsamplingScaleImageView$Anim0, long v) {
        }

        static int access$3400(Anim subsamplingScaleImageView$Anim0) {
        }

        static int access$3402(Anim subsamplingScaleImageView$Anim0, int v) {
        }

        static float access$3500(Anim subsamplingScaleImageView$Anim0) {
        }

        static float access$3502(Anim subsamplingScaleImageView$Anim0, float f) {
        }

        static float access$3600(Anim subsamplingScaleImageView$Anim0) {
        }

        static float access$3602(Anim subsamplingScaleImageView$Anim0, float f) {
            subsamplingScaleImageView$Anim0.scaleEnd = f;
            return f;
        }

        static PointF access$3700(Anim subsamplingScaleImageView$Anim0) {
        }

        static PointF access$3702(Anim subsamplingScaleImageView$Anim0, PointF pointF0) {
        }

        static PointF access$3800(Anim subsamplingScaleImageView$Anim0) {
        }

        static PointF access$3802(Anim subsamplingScaleImageView$Anim0, PointF pointF0) {
            subsamplingScaleImageView$Anim0.sCenterEnd = pointF0;
            return pointF0;
        }

        static int access$3900(Anim subsamplingScaleImageView$Anim0) {
        }

        static int access$3902(Anim subsamplingScaleImageView$Anim0, int v) {
            subsamplingScaleImageView$Anim0.origin = v;
            return v;
        }

        static PointF access$4400(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.sCenterStart;
        }

        static PointF access$4402(Anim subsamplingScaleImageView$Anim0, PointF pointF0) {
            subsamplingScaleImageView$Anim0.sCenterStart = pointF0;
            return pointF0;
        }

        static PointF access$4500(Anim subsamplingScaleImageView$Anim0) {
            return subsamplingScaleImageView$Anim0.sCenterEndRequested;
        }

        static PointF access$4502(Anim subsamplingScaleImageView$Anim0, PointF pointF0) {
            subsamplingScaleImageView$Anim0.sCenterEndRequested = pointF0;
            return pointF0;
        }
    }

    public final class AnimationBuilder {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private boolean panLimited;
        private final PointF targetSCenter;
        private final float targetScale;
        private final PointF vFocus;

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f) {
        }

        private AnimationBuilder(float f, PointF pointF0) {
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = f;
            this.targetSCenter = pointF0;
            this.vFocus = null;
        }

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, PointF pointF1) {
        }

        AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, PointF pointF1, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, float f, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        private AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
        }

        AnimationBuilder(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        static AnimationBuilder access$1200(AnimationBuilder subsamplingScaleImageView$AnimationBuilder0, boolean z) {
            return subsamplingScaleImageView$AnimationBuilder0.withPanLimited(z);
        }

        static AnimationBuilder access$1300(AnimationBuilder subsamplingScaleImageView$AnimationBuilder0, int v) {
        }

        public void start() {
        }

        public AnimationBuilder withDuration(long v) {
        }

        public AnimationBuilder withEasing(int v) {
        }

        public AnimationBuilder withInterruptible(boolean z) {
        }

        public AnimationBuilder withOnAnimationEventListener(OnAnimationEventListener subsamplingScaleImageView$OnAnimationEventListener0) {
        }

        private AnimationBuilder withOrigin(int v) {
            this.origin = v;
            return this;
        }

        private AnimationBuilder withPanLimited(boolean z) {
        }
    }

    static class BitmapLoadTask extends AsyncTask {
        private Bitmap bitmap;
        private final WeakReference contextRef;
        private final WeakReference decoderFactoryRef;
        private Exception exception;
        private final boolean preview;
        private final Uri source;
        private final WeakReference viewRef;

        BitmapLoadTask(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0, DecoderFactory decoderFactory0, Uri uri0, boolean z) {
        }

        protected Integer doInBackground(Void[] arr_void) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        protected void onPostExecute(Integer integer0) {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    public static class DefaultOnAnimationEventListener implements OnAnimationEventListener {
        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onComplete() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onInterruptedByNewAnim() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnAnimationEventListener
        public void onInterruptedByUser() {
        }
    }

    public static class DefaultOnImageEventListener implements OnImageEventListener {
        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onImageLoadError(Exception exception0) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onImageLoaded() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onPreviewLoadError(Exception exception0) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onPreviewReleased() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onReady() {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
        public void onTileLoadError(Exception exception0) {
        }
    }

    public static class DefaultOnStateChangedListener implements OnStateChangedListener {
        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
        public void onCenterChanged(PointF pointF0, int v) {
        }

        @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
        public void onScaleChanged(float f, int v) {
        }
    }

    public interface OnAnimationEventListener {
        void onComplete();

        void onInterruptedByNewAnim();

        void onInterruptedByUser();
    }

    public interface OnImageEventListener {
        void onImageLoadError(Exception arg1);

        void onImageLoaded();

        void onPreviewLoadError(Exception arg1);

        void onPreviewReleased();

        void onReady();

        void onTileLoadError(Exception arg1);
    }

    public interface OnStateChangedListener {
        void onCenterChanged(PointF arg1, int arg2);

        void onScaleChanged(float arg1, int arg2);
    }

    static class ScaleAndTranslate {
        private float scale;
        private final PointF vTranslate;

        private ScaleAndTranslate(float f, PointF pointF0) {
        }

        ScaleAndTranslate(float f, PointF pointF0, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        static float access$4700(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
        }

        static float access$4702(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0, float f) {
        }

        static PointF access$4800(ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
        }
    }

    static class Tile {
        private Bitmap bitmap;
        private Rect fileSRect;
        private boolean loading;
        private Rect sRect;
        private int sampleSize;
        private Rect vRect;
        private boolean visible;

        private Tile() {
        }

        Tile(com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 subsamplingScaleImageView$10) {
        }

        static boolean access$400(Tile subsamplingScaleImageView$Tile0) {
        }

        static boolean access$4000(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.loading;
        }

        static boolean access$4002(Tile subsamplingScaleImageView$Tile0, boolean z) {
        }

        static boolean access$402(Tile subsamplingScaleImageView$Tile0, boolean z) {
        }

        static Rect access$4100(Tile subsamplingScaleImageView$Tile0) {
        }

        static Rect access$4102(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
        }

        static Rect access$4200(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.vRect;
        }

        static Rect access$4202(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
        }

        static int access$4300(Tile subsamplingScaleImageView$Tile0) {
            return subsamplingScaleImageView$Tile0.sampleSize;
        }

        static int access$4302(Tile subsamplingScaleImageView$Tile0, int v) {
            subsamplingScaleImageView$Tile0.sampleSize = v;
            return v;
        }

        static Bitmap access$500(Tile subsamplingScaleImageView$Tile0) {
        }

        static Rect access$5000(Tile subsamplingScaleImageView$Tile0) {
        }

        static Rect access$5002(Tile subsamplingScaleImageView$Tile0, Rect rect0) {
            subsamplingScaleImageView$Tile0.fileSRect = rect0;
            return rect0;
        }

        static Bitmap access$502(Tile subsamplingScaleImageView$Tile0, Bitmap bitmap0) {
            subsamplingScaleImageView$Tile0.bitmap = bitmap0;
            return bitmap0;
        }
    }

    static class TileLoadTask extends AsyncTask {
        private final WeakReference decoderRef;
        private Exception exception;
        private final WeakReference tileRef;
        private final WeakReference viewRef;

        TileLoadTask(SubsamplingScaleImageView subsamplingScaleImageView0, ImageRegionDecoder imageRegionDecoder0, Tile subsamplingScaleImageView$Tile0) {
        }

        protected Bitmap doInBackground(Void[] arr_void) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        protected void onPostExecute(Bitmap bitmap0) {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    static class TilesInitTask extends AsyncTask {
        private final WeakReference contextRef;
        private ImageRegionDecoder decoder;
        private final WeakReference decoderFactoryRef;
        private Exception exception;
        private final Uri source;
        private final WeakReference viewRef;

        TilesInitTask(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0, DecoderFactory decoderFactory0, Uri uri0) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        protected int[] doInBackground(Void[] arr_void) {
            try {
                String s = this.source.toString();
                Context context0 = (Context)this.contextRef.get();
                DecoderFactory decoderFactory0 = (DecoderFactory)this.decoderFactoryRef.get();
                SubsamplingScaleImageView subsamplingScaleImageView0 = (SubsamplingScaleImageView)this.viewRef.get();
                if(context0 != null && decoderFactory0 != null && subsamplingScaleImageView0 != null) {
                    subsamplingScaleImageView0.debug("TilesInitTask.doInBackground", new Object[0]);
                    this.decoder = (ImageRegionDecoder)decoderFactory0.make();
                    Point point0 = this.decoder.init(context0, this.source);
                    int v = point0.x;
                    int v1 = point0.y;
                    int v2 = SubsamplingScaleImageView.access$5200(subsamplingScaleImageView0, context0, s);
                    if(SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0) == null) {
                        return new int[]{v, v1, v2};
                    }
                    SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).left = Math.max(0, SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).left);
                    SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).top = Math.max(0, SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).top);
                    SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).right = Math.min(v, SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).right);
                    SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).bottom = Math.min(v1, SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).bottom);
                    return new int[]{SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).width(), SubsamplingScaleImageView.access$5300(subsamplingScaleImageView0).height(), v2};
                }
            }
            catch(Exception exception0) {
                Log.e(SubsamplingScaleImageView.access$5400(), "Failed to initialise bitmap decoder", exception0);
                this.exception = exception0;
            }
            return null;
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }

        protected void onPostExecute(int[] arr_v) {
        }
    }

    public static final int EASE_IN_OUT_QUAD;
    public static final int EASE_OUT_QUAD;
    private static final int MESSAGE_LONG_CLICK;
    public static final int ORIENTATION_0;
    public static final int ORIENTATION_180;
    public static final int ORIENTATION_270;
    public static final int ORIENTATION_90;
    public static final int ORIENTATION_USE_EXIF;
    public static final int ORIGIN_ANIM;
    public static final int ORIGIN_DOUBLE_TAP_ZOOM;
    public static final int ORIGIN_FLING;
    public static final int ORIGIN_TOUCH;
    public static final int PAN_LIMIT_CENTER;
    public static final int PAN_LIMIT_INSIDE;
    public static final int PAN_LIMIT_OUTSIDE;
    public static final int SCALE_TYPE_CENTER_CROP;
    public static final int SCALE_TYPE_CENTER_INSIDE;
    public static final int SCALE_TYPE_CUSTOM;
    public static final int SCALE_TYPE_START;
    private static final String TAG;
    public static final int TILE_SIZE_AUTO;
    private static final List VALID_EASING_STYLES;
    private static final List VALID_ORIENTATIONS;
    private static final List VALID_PAN_LIMITS;
    private static final List VALID_SCALE_TYPES;
    private static final List VALID_ZOOM_STYLES;
    public static final int ZOOM_FOCUS_CENTER;
    public static final int ZOOM_FOCUS_CENTER_IMMEDIATE;
    public static final int ZOOM_FOCUS_FIXED;
    private Anim anim;
    private Bitmap bitmap;
    private DecoderFactory bitmapDecoderFactory;
    private boolean bitmapIsCached;
    private boolean bitmapIsPreview;
    private Paint bitmapPaint;
    private boolean debug;
    private Paint debugLinePaint;
    private Paint debugTextPaint;
    private ImageRegionDecoder decoder;
    private final ReadWriteLock decoderLock;
    private final float density;
    private GestureDetector detector;
    private int doubleTapZoomDuration;
    private float doubleTapZoomScale;
    private int doubleTapZoomStyle;
    private final float[] dstArray;
    private boolean eagerLoadingEnabled;
    private Executor executor;
    private int fullImageSampleSize;
    private final Handler handler;
    private boolean imageLoadedSent;
    private boolean isPanning;
    private boolean isQuickScaling;
    private boolean isZooming;
    private Matrix matrix;
    private float maxScale;
    private int maxTileHeight;
    private int maxTileWidth;
    private int maxTouchCount;
    private float minScale;
    private int minimumScaleType;
    private int minimumTileDpi;
    private OnImageEventListener onImageEventListener;
    private View.OnLongClickListener onLongClickListener;
    private OnStateChangedListener onStateChangedListener;
    private int orientation;
    private Rect pRegion;
    private boolean panEnabled;
    private int panLimit;
    private Float pendingScale;
    private static Bitmap.Config preferredBitmapConfig;
    private boolean quickScaleEnabled;
    private float quickScaleLastDistance;
    private boolean quickScaleMoved;
    private PointF quickScaleSCenter;
    private final float quickScaleThreshold;
    private PointF quickScaleVLastPoint;
    private PointF quickScaleVStart;
    private boolean readySent;
    private DecoderFactory regionDecoderFactory;
    private int sHeight;
    private int sOrientation;
    private PointF sPendingCenter;
    private RectF sRect;
    private Rect sRegion;
    private PointF sRequestedCenter;
    private int sWidth;
    private ScaleAndTranslate satTemp;
    private float scale;
    private float scaleStart;
    private GestureDetector singleDetector;
    private final float[] srcArray;
    private Paint tileBgPaint;
    private Map tileMap;
    private Uri uri;
    private PointF vCenterStart;
    private float vDistStart;
    private PointF vTranslate;
    private PointF vTranslateBefore;
    private PointF vTranslateStart;
    private boolean zoomEnabled;

    static {
    }

    public SubsamplingScaleImageView(Context context0) {
    }

    public SubsamplingScaleImageView(Context context0, AttributeSet attributeSet0) {

        class com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1 implements Handler.Callback {
            com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1(SubsamplingScaleImageView subsamplingScaleImageView0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    static View.OnLongClickListener access$000(SubsamplingScaleImageView subsamplingScaleImageView0) {
        return subsamplingScaleImageView0.onLongClickListener;
    }

    static float access$1000(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static int access$102(SubsamplingScaleImageView subsamplingScaleImageView0, int v) {
    }

    static boolean access$1400(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static void access$1500(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0) {
    }

    static boolean access$1600(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static PointF access$1802(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
    }

    static float access$1902(SubsamplingScaleImageView subsamplingScaleImageView0, float f) {
    }

    static void access$201(SubsamplingScaleImageView subsamplingScaleImageView0, View.OnLongClickListener view$OnLongClickListener0) {
    }

    static float access$2102(SubsamplingScaleImageView subsamplingScaleImageView0, float f) {
    }

    static PointF access$2200(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static PointF access$2202(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
    }

    static PointF access$2302(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
    }

    static PointF access$2402(SubsamplingScaleImageView subsamplingScaleImageView0, PointF pointF0) {
    }

    static boolean access$2502(SubsamplingScaleImageView subsamplingScaleImageView0, boolean z) {
    }

    static void access$301(SubsamplingScaleImageView subsamplingScaleImageView0, View.OnLongClickListener view$OnLongClickListener0) {
    }

    static int access$5200(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0, String s) {
    }

    static Rect access$5300(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static String access$5400() {
    }

    static void access$5500(SubsamplingScaleImageView subsamplingScaleImageView0, ImageRegionDecoder imageRegionDecoder0, int v, int v1, int v2) {
        subsamplingScaleImageView0.onTilesInited(imageRegionDecoder0, v, v1, v2);
    }

    static OnImageEventListener access$5600(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static ReadWriteLock access$5700(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static void access$5800(SubsamplingScaleImageView subsamplingScaleImageView0, Rect rect0, Rect rect1) {
    }

    static void access$5900(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static boolean access$600(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static void access$6000(SubsamplingScaleImageView subsamplingScaleImageView0, Bitmap bitmap0) {
    }

    static void access$6100(SubsamplingScaleImageView subsamplingScaleImageView0, Bitmap bitmap0, int v, boolean z) {
    }

    static List access$6300() {
    }

    static Anim access$6400(SubsamplingScaleImageView subsamplingScaleImageView0) {
        return subsamplingScaleImageView0.anim;
    }

    static Anim access$6402(SubsamplingScaleImageView subsamplingScaleImageView0, Anim subsamplingScaleImageView$Anim0) {
    }

    static float access$6500(SubsamplingScaleImageView subsamplingScaleImageView0, float f) {
        return subsamplingScaleImageView0.limitedScale(f);
    }

    static PointF access$6600(SubsamplingScaleImageView subsamplingScaleImageView0, float f, float f1, float f2, PointF pointF0) {
    }

    static void access$6800(SubsamplingScaleImageView subsamplingScaleImageView0, boolean z, ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
    }

    static boolean access$700(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static PointF access$800(SubsamplingScaleImageView subsamplingScaleImageView0) {
    }

    static boolean access$900(SubsamplingScaleImageView subsamplingScaleImageView0) {
        return subsamplingScaleImageView0.isZooming;
    }

    public AnimationBuilder animateCenter(PointF pointF0) {
        return this.isReady() ? new AnimationBuilder(this, pointF0, null) : null;
    }

    public AnimationBuilder animateScale(float f) {
    }

    public AnimationBuilder animateScaleAndCenter(float f, PointF pointF0) {
    }

    private int calculateInSampleSize(float f) {
    }

    private boolean checkImageLoaded() {
    }

    private boolean checkReady() {
    }

    private void createPaints() {
    }

    private void debug(String s, Object[] arr_object) {
    }

    private float distance(float f, float f1, float f2, float f3) {
    }

    private void doubleTapZoom(PointF pointF0, PointF pointF1) {
    }

    private float ease(int v, long v1, float f, float f1, long v2) {
    }

    private float easeInOutQuad(long v, float f, float f1, long v1) {
    }

    private float easeOutQuad(long v, float f, float f1, long v1) {
        float f2 = ((float)v) / ((float)v1);
        return -f1 * f2 * (f2 - 2.0f) + f;
    }

    private void execute(AsyncTask asyncTask0) {
    }

    private void fileSRect(Rect rect0, Rect rect1) {
    }

    private void fitToBounds(boolean z) {
    }

    private void fitToBounds(boolean z, ScaleAndTranslate subsamplingScaleImageView$ScaleAndTranslate0) {
    }

    public final int getAppliedOrientation() {
    }

    public final PointF getCenter() {
        return this.viewToSourceCoord(((float)(this.getWidth() / 2)), ((float)(this.getHeight() / 2)));
    }

    private int getExifOrientation(Context context0, String s) {
        int v;
        if(s.startsWith("content")) {
            Cursor cursor0 = null;
            try {
                try {
                    cursor0 = context0.getContentResolver().query(Uri.parse(s), new String[]{"orientation"}, null, null, null);
                    if(cursor0 != null && (cursor0.moveToFirst())) {
                        v = cursor0.getInt(0);
                        if(!SubsamplingScaleImageView.VALID_ORIENTATIONS.contains(Integer.valueOf(v)) || v == -1) {
                            Log.w(SubsamplingScaleImageView.TAG, "Unsupported orientation: " + v);
                            v = 0;
                        }
                    }
                    else {
                        goto label_19;
                    }
                    goto label_20;
                }
                catch(Exception unused_ex) {
                }
                Log.w(SubsamplingScaleImageView.TAG, "Could not get orientation of image from media store");
            }
            catch(Throwable throwable0) {
                goto label_14;
            }
            if(cursor0 != null) {
                cursor0.close();
                return 0;
            label_14:
                if(cursor0 != null) {
                    cursor0.close();
                }
                throw throwable0;
            label_19:
                v = 0;
            label_20:
                if(cursor0 != null) {
                    cursor0.close();
                }
                return v;
            }
        }
        else if((s.startsWith("file:///")) && !s.startsWith("file:///android_asset/")) {
            try {
                int v1 = new ExifInterface(s.substring(7)).getAttributeInt("Orientation", 1);
                switch(v1) {
                    case 0: 
                    case 1: {
                        return 0;
                    }
                    case 3: {
                        return 180;
                    }
                    case 6: {
                        return 90;
                    }
                    case 8: {
                        return 270;
                    }
                    default: {
                        Log.w(SubsamplingScaleImageView.TAG, "Unsupported EXIF orientation: " + v1);
                        return 0;
                    }
                }
            }
            catch(Exception unused_ex) {
                Log.w(SubsamplingScaleImageView.TAG, "Could not get EXIF orientation of image");
            }
        }
        return 0;
    }

    private Point getMaxBitmapDimensions(Canvas canvas0) {
    }

    public float getMaxScale() {
    }

    public final float getMinScale() {
        return this.minScale();
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final void getPanRemaining(RectF rectF0) {
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return SubsamplingScaleImageView.preferredBitmapConfig;
    }

    private int getRequiredRotation() {
    }

    public final int getSHeight() {
    }

    public final int getSWidth() {
        return this.sWidth;
    }

    public final float getScale() {
    }

    public final ImageViewState getState() {
        return this.vTranslate == null || this.sWidth <= 0 || this.sHeight <= 0 ? null : new ImageViewState(this.getScale(), this.getCenter(), this.getOrientation());
    }

    public boolean hasImage() {
    }

    private void initialiseBaseLayer(Point point0) {
        synchronized(this) {
            this.debug("initialiseBaseLayer maxTileDimensions=%dx%d", new Object[]{((int)point0.x), ((int)point0.y)});
            this.satTemp = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f), null);
            this.fitToBounds(true, this.satTemp);
            this.fullImageSampleSize = this.calculateInSampleSize(ScaleAndTranslate.access$4700(this.satTemp));
            if(this.fullImageSampleSize > 1) {
                this.fullImageSampleSize /= 2;
            }
            if(this.fullImageSampleSize == 1 && this.sRegion == null && this.sWidth() < point0.x && this.sHeight() < point0.y) {
                this.decoder.recycle();
                this.decoder = null;
                this.execute(new BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, this.uri, false));
            }
            else {
                this.initialiseTileMap(point0);
                for(Object object0: ((List)this.tileMap.get(Integer.valueOf(this.fullImageSampleSize)))) {
                    this.execute(new TileLoadTask(this, this.decoder, ((Tile)object0)));
                }
                this.refreshRequiredTiles(true);
            }
        }
    }

    private void initialiseTileMap(Point point0) {
    }

    private boolean isBaseLayerReady() {
    }

    public final boolean isImageLoaded() {
        return this.imageLoadedSent;
    }

    public final boolean isPanEnabled() {
    }

    public final boolean isQuickScaleEnabled() {
        return this.quickScaleEnabled;
    }

    public final boolean isReady() {
    }

    public final boolean isZoomEnabled() {
    }

    private PointF limitedSCenter(float f, float f1, float f2, PointF pointF0) {
    }

    private float limitedScale(float f) {
        float f1 = Math.max(this.minScale(), f);
        return Math.min(this.maxScale, f1);
    }

    private float minScale() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    private void onImageLoaded(Bitmap bitmap0, int v, boolean z) {
        synchronized(this) {
            this.debug("onImageLoaded", new Object[0]);
            if(this.sWidth > 0 && this.sHeight > 0 && (this.sWidth != bitmap0.getWidth() || this.sHeight != bitmap0.getHeight())) {
                this.reset(false);
            }
            if(this.bitmap != null && !this.bitmapIsCached) {
                this.bitmap.recycle();
            }
            if(this.bitmap != null && (this.bitmapIsCached) && this.onImageEventListener != null) {
                this.onImageEventListener.onPreviewReleased();
            }
            this.bitmapIsPreview = false;
            this.bitmapIsCached = z;
            this.bitmap = bitmap0;
            this.sWidth = bitmap0.getWidth();
            this.sHeight = bitmap0.getHeight();
            this.sOrientation = v;
            if((this.checkReady()) || (this.checkImageLoaded())) {
                this.invalidate();
                this.requestLayout();
            }
        }
    }

    protected void onImageLoaded() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    private void onPreviewLoaded(Bitmap bitmap0) {
    }

    protected void onReady() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    private void onTileLoaded() {
        synchronized(this) {
            this.debug("onTileLoaded", new Object[0]);
            this.checkReady();
            this.checkImageLoaded();
            if((this.isBaseLayerReady()) && this.bitmap != null) {
                if(!this.bitmapIsCached) {
                    this.bitmap.recycle();
                }
                this.bitmap = null;
                if(this.onImageEventListener != null && (this.bitmapIsCached)) {
                    this.onImageEventListener.onPreviewReleased();
                }
                this.bitmapIsPreview = false;
                this.bitmapIsCached = false;
            }
            this.invalidate();
        }
    }

    private void onTilesInited(ImageRegionDecoder imageRegionDecoder0, int v, int v1, int v2) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private boolean onTouchEventInternal(MotionEvent motionEvent0) {
    }

    private void preDraw() {
    }

    private int px(int v) {
    }

    public void recycle() {
        this.reset(true);
        this.bitmapPaint = null;
        this.debugTextPaint = null;
        this.debugLinePaint = null;
        this.tileBgPaint = null;
    }

    private void refreshRequiredTiles(boolean z) {
    }

    private void requestDisallowInterceptTouchEvent(boolean z) {
    }

    private void reset(boolean z) {
    }

    public final void resetScaleAndCenter() {
    }

    private void restoreState(ImageViewState imageViewState0) {
    }

    private int sHeight() {
    }

    private int sWidth() {
        switch(this.getRequiredRotation()) {
            case 90: 
            case 270: {
                return this.sHeight;
            }
            default: {
                return this.sWidth;
            }
        }
    }

    private void sendStateChanged(float f, PointF pointF0, int v) {
    }

    public final void setBitmapDecoderClass(Class class0) {
        if(class0 != null) {
            this.bitmapDecoderFactory = new CompatDecoderFactory(class0);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(DecoderFactory decoderFactory0) {
        if(decoderFactory0 != null) {
            this.bitmapDecoderFactory = decoderFactory0;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setDebug(boolean z) {
    }

    public final void setDoubleTapZoomDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.setDoubleTapZoomScale((displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f / ((float)v));
    }

    public final void setDoubleTapZoomDuration(int v) {
    }

    public final void setDoubleTapZoomScale(float f) {
    }

    public final void setDoubleTapZoomStyle(int v) {
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.eagerLoadingEnabled = z;
    }

    public void setExecutor(Executor executor0) {
    }

    private void setGestureDetector(Context context0) {

        class com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.2 extends GestureDetector.SimpleOnGestureListener {
            final Context val$context;

            com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.2(SubsamplingScaleImageView subsamplingScaleImageView0, Context context0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTap(MotionEvent motionEvent0) {
                if((SubsamplingScaleImageView.access$1400(SubsamplingScaleImageView.this)) && (SubsamplingScaleImageView.access$700(SubsamplingScaleImageView.this)) && SubsamplingScaleImageView.access$800(SubsamplingScaleImageView.this) != null) {
                    SubsamplingScaleImageView.access$1500(SubsamplingScaleImageView.this, this.val$context);
                    if(SubsamplingScaleImageView.access$1600(SubsamplingScaleImageView.this)) {
                        PointF pointF0 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                        SubsamplingScaleImageView.this.vCenterStart = pointF0;
                        PointF pointF1 = new PointF(SubsamplingScaleImageView.access$800(SubsamplingScaleImageView.this).x, SubsamplingScaleImageView.access$800(SubsamplingScaleImageView.this).y);
                        SubsamplingScaleImageView.access$1802(SubsamplingScaleImageView.this, pointF1);
                        SubsamplingScaleImageView.access$1902(SubsamplingScaleImageView.this, SubsamplingScaleImageView.access$1000(SubsamplingScaleImageView.this));
                        SubsamplingScaleImageView.this.isQuickScaling = true;
                        SubsamplingScaleImageView.this.isZooming = true;
                        SubsamplingScaleImageView.access$2102(SubsamplingScaleImageView.this, -1.0f);
                        SubsamplingScaleImageView.access$2202(SubsamplingScaleImageView.this, SubsamplingScaleImageView.this.viewToSourceCoord(SubsamplingScaleImageView.this.vCenterStart));
                        PointF pointF2 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                        SubsamplingScaleImageView.access$2302(SubsamplingScaleImageView.this, pointF2);
                        PointF pointF3 = new PointF(SubsamplingScaleImageView.access$2200(SubsamplingScaleImageView.this).x, SubsamplingScaleImageView.access$2200(SubsamplingScaleImageView.this).y);
                        SubsamplingScaleImageView.access$2402(SubsamplingScaleImageView.this, pointF3);
                        SubsamplingScaleImageView.access$2502(SubsamplingScaleImageView.this, false);
                        return false;
                    }
                    PointF pointF4 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                    PointF pointF5 = SubsamplingScaleImageView.this.viewToSourceCoord(pointF4);
                    PointF pointF6 = new PointF(motionEvent0.getX(), motionEvent0.getY());
                    SubsamplingScaleImageView.this.doubleTapZoom(pointF5, pointF6);
                    return true;
                }
                return super.onDoubleTapEvent(motionEvent0);
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
            }
        }


        class com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.3 extends GestureDetector.SimpleOnGestureListener {
            com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.3(SubsamplingScaleImageView subsamplingScaleImageView0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
            }
        }

    }

    public final void setImage(ImageSource imageSource0) {
    }

    public final void setImage(ImageSource imageSource0, ImageSource imageSource1) {
    }

    public final void setImage(ImageSource imageSource0, ImageSource imageSource1, ImageViewState imageViewState0) {
    }

    public final void setImage(ImageSource imageSource0, ImageViewState imageViewState0) {
    }

    private void setMatrixArray(float[] arr_f, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    public final void setMaxScale(float f) {
    }

    public void setMaxTileSize(int v) {
    }

    public void setMaxTileSize(int v, int v1) {
    }

    public final void setMaximumDpi(int v) {
    }

    public final void setMinScale(float f) {
        this.minScale = f;
    }

    public final void setMinimumDpi(int v) {
    }

    public final void setMinimumScaleType(int v) {
    }

    public void setMinimumTileDpi(int v) {
    }

    public void setOnImageEventListener(OnImageEventListener subsamplingScaleImageView$OnImageEventListener0) {
    }

    @Override  // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
    }

    public void setOnStateChangedListener(OnStateChangedListener subsamplingScaleImageView$OnStateChangedListener0) {
    }

    public final void setOrientation(int v) {
    }

    public final void setPanEnabled(boolean z) {
    }

    public final void setPanLimit(int v) {
        if(SubsamplingScaleImageView.VALID_PAN_LIMITS.contains(Integer.valueOf(v))) {
            this.panLimit = v;
            if(this.isReady()) {
                this.fitToBounds(true);
                this.invalidate();
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + v);
    }

    public static void setPreferredBitmapConfig(Bitmap.Config bitmap$Config0) {
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.quickScaleEnabled = z;
    }

    public final void setRegionDecoderClass(Class class0) {
    }

    public final void setRegionDecoderFactory(DecoderFactory decoderFactory0) {
    }

    public final void setScaleAndCenter(float f, PointF pointF0) {
    }

    public final void setTileBackgroundColor(int v) {
    }

    public final void setZoomEnabled(boolean z) {
    }

    public final PointF sourceToViewCoord(float f, float f1) {
    }

    public final PointF sourceToViewCoord(float f, float f1, PointF pointF0) {
    }

    public final PointF sourceToViewCoord(PointF pointF0) {
    }

    public final PointF sourceToViewCoord(PointF pointF0, PointF pointF1) {
    }

    private void sourceToViewRect(Rect rect0, Rect rect1) {
    }

    private float sourceToViewX(float f) {
    }

    private float sourceToViewY(float f) {
    }

    private boolean tileVisible(Tile subsamplingScaleImageView$Tile0) {
    }

    private PointF vTranslateForSCenter(float f, float f1, float f2) {
    }

    public void viewToFileRect(Rect rect0, Rect rect1) {
    }

    public final PointF viewToSourceCoord(float f, float f1) {
    }

    public final PointF viewToSourceCoord(float f, float f1, PointF pointF0) {
    }

    public final PointF viewToSourceCoord(PointF pointF0) {
        return this.viewToSourceCoord(pointF0.x, pointF0.y, new PointF());
    }

    public final PointF viewToSourceCoord(PointF pointF0, PointF pointF1) {
    }

    private float viewToSourceX(float f) {
    }

    private float viewToSourceY(float f) {
    }

    public void visibleFileRect(Rect rect0) {
    }
}

