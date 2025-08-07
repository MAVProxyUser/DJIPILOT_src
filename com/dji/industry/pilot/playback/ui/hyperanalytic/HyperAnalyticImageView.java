package com.dji.industry.pilot.playback.ui.hyperanalytic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.ui.widget.BigImageView;
import dji.sdk.media.SuperResInfoBean;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class HyperAnalyticImageView extends BigImageView {
    public static class CaptureItemArea {
        public boolean ghJ;
        public boolean ghK;
        public int index;
        public RectF rectF;

        @Override
        public String toString() {
        }
    }

    public interface OnClickCaptureItemAreaListener {
        void onClickCaptureItemArea(CaptureItemArea arg1);
    }

    public interface OnPreviewImageLoadListener {
        void kL(String arg1);

        void onSuccess();
    }

    private Paint cnG;
    private RectF eZN;
    private Path fr;
    private boolean ggZ;
    private List ghA;
    private OnClickCaptureItemAreaListener ghB;
    private OnPreviewImageLoadListener ghC;
    private OnStateChangedListener ghD;
    private float ghE;
    private float ghF;
    private boolean ghG;
    private boolean ghH;
    private HyperAnalyticGroupMedia ghq;
    private Disposable ghr;
    private Disposable ghs;
    private PorterDuffXfermode ght;
    private int ghu;
    private RectF ghv;
    private RectF ghw;
    private Rect ghx;
    private Bitmap ghy;
    private int ghz;
    private CompositeDisposable mCompositeDisposable;
    private List mMissedMediaList;
    private Paint mPaint;

    public HyperAnalyticImageView(Context context0) {
    }

    public HyperAnalyticImageView(Context context0, AttributeSet attributeSet0) {

        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticImageView.1 implements OnStateChangedListener {
            final HyperAnalyticImageView ghI;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticImageView.1(HyperAnalyticImageView hyperAnalyticImageView0) {
            }

            @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
            public void onCenterChanged(PointF pointF0, int v) {
            }

            @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
            public void onScaleChanged(float f, int v) {
                this.ghI.postInvalidate();
                if(HyperAnalyticImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghI) != null) {
                    HyperAnalyticImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghI).onScaleChanged(f, v);
                }
            }
        }

    }

    private CaptureItemArea Illllllllllllllllllllllllll(float f, float f1) {
        for(Object object0: this.ghA) {
            CaptureItemArea hyperAnalyticImageView$CaptureItemArea0 = (CaptureItemArea)object0;
            if(!hyperAnalyticImageView$CaptureItemArea0.rectF.contains(f, f1)) {
                continue;
            }
            return hyperAnalyticImageView$CaptureItemArea0;
        }
        return null;
    }

    private void Kkkkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuperResInfoBean superResInfoBean0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghv.height() / ((float)superResInfoBean0.dOX().dPe().getRow()), this.ghv.width() / ((float)superResInfoBean0.dOX().dPe().getColumn()), 0, 0, 0, superResInfoBean0);
    }

    static OnStateChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticImageView hyperAnalyticImageView0) {
        return hyperAnalyticImageView0.ghD;
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, SuperResInfoBean superResInfoBean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1, int v2, SuperResInfoBean superResInfoBean0) {
    }

    private void bBk() {
    }

    public boolean bBl() {
    }

    public boolean bBm() {
    }

    private void bBn() {
    }

    private void cd(List list0) throws Exception {
    }

    public List getCaptureItemAreaList() {
    }

    private void j(Throwable throwable0) throws Exception {
    }

    public static ObservableSource lambda$OtBb8iC1aDwMc_O87SWgaa8mbw0(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, SuperResInfoBean superResInfoBean0) {
    }

    public static void lambda$QC2dGmw37AoTb5o6TDAqbJXQP8Q(HyperAnalyticImageView hyperAnalyticImageView0, List list0) {
    }

    public static void lambda$eQPnutxT7Cx00qGVCL3p55Ti9bY(HyperAnalyticImageView hyperAnalyticImageView0, Bitmap bitmap0) {
    }

    public static void lambda$zbVgC6np0o2G-_-BiijCHS_WfFc(HyperAnalyticImageView hyperAnalyticImageView0, Throwable throwable0) {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView
    public void onDraw(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.widget.BigImageView
    public void onImageLoaded() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean performClick() {
        CaptureItemArea hyperAnalyticImageView$CaptureItemArea0 = this.Illllllllllllllllllllllllll(this.ghE, this.ghF);
        if(hyperAnalyticImageView$CaptureItemArea0 != null) {
            OnClickCaptureItemAreaListener hyperAnalyticImageView$OnClickCaptureItemAreaListener0 = this.ghB;
            if(hyperAnalyticImageView$OnClickCaptureItemAreaListener0 != null) {
                hyperAnalyticImageView$OnClickCaptureItemAreaListener0.onClickCaptureItemArea(hyperAnalyticImageView$CaptureItemArea0);
                return true;
            }
        }
        return super.performClick();
    }

    public void setMaskEnabled(boolean z) {
    }

    public void setMedia(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0) {
    }

    public void setOnClickCaptureItemAreaListener(OnClickCaptureItemAreaListener hyperAnalyticImageView$OnClickCaptureItemAreaListener0) {
    }

    public void setOnPreviewImageLoadListener(OnPreviewImageLoadListener hyperAnalyticImageView$OnPreviewImageLoadListener0) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView
    public void setOnStateChangedListener(OnStateChangedListener subsamplingScaleImageView$OnStateChangedListener0) {
    }

    public void setPreviewMode(boolean z) {
    }

    private boolean vt(int v) {
    }

    private boolean vu(int v) {
    }
}

